import numpy as np, math
from collections import deque
from functools import lru_cache
from itertools import product
# The motion is divided into vertical extraction, collision-free travel, vertical assembly.
# A persistent capsule is never broken merely to animate another part.
RADIUS=.38
CLEARANCE=2*RADIUS+.025
DIRECTIONS=[(0,-1),(0,1),(-1,0),(1,0),(-1,-1),(1,-1),(-1,1),(1,1)]
def key(s):return tuple(float(v) for v in s)
def circle(cell):x,y=cell;return np.array([x,y,y,1.])
def cells(seg):return {(int(seg[0]),y) for y in range(int(seg[1]),int(seg[2])+1)}
def dist(a,b):return math.hypot(a[0]-b[0],a[1]-b[1])
def point_seg(p,s):return math.hypot(p[0]-s[0],p[1]-np.clip(p[1],s[1],s[2]))
def center(s):return (s[0],(s[1]+s[2])/2)
def inside(p,s):return np.array([s[0],np.clip(p[1],s[1],s[2]),np.clip(p[1],s[1],s[2]),1.])
def parking(real,whole,stable,count,desired):
 parked=[];anchors=[];taken=set().union(*(cells(s) for s in stable)) if len(stable) else set()
 for s in real:
  x,y=center(s);c=(int(x),int(math.floor(y+.5)));assert c not in taken;parked.append(c);anchors.append(np.array(s));taken.add(c)
 while len(parked)<count:
  options=[]
  # Select a free position in a donor's own column. Thus no dot can emerge sideways.
  for s in whole:
   x=int(s[0]);
   for y in range(7):
    p=(x,y)
    if p in taken:continue
    a=inside(p,s);nearest=min((dist(p,center(t)) for t in desired),default=0)
    penalty=0.12*abs(y-a[1])+nearest+0.03*abs(y-3)
    options.append((penalty,p,a))
  if not options:raise RuntimeError('No vertically available donor')
  _,p,a=min(options,key=lambda o:o[0]);parked.append(p);anchors.append(a);taken.add(p)
 return np.array(anchors),parked

def moving_distance(a,b,p,q):
 # Minimum distance of two points moving at the same progress over straight tracks.
 a=np.array(a,float);b=np.array(b,float);p=np.array(p,float);q=np.array(q,float);r=a-p;v=b-a-q+p;n=np.dot(v,v);t=float(np.clip(-np.dot(r,v)/n,0,1)) if n>1e-10 else 0.;return float(np.linalg.norm(r+t*v))
def distance_point_track(p,a,b):
 ax,ay=a;bx,by=b;vx=bx-ax;vy=by-ay;vv=vx*vx+vy*vy
 t=min(1.,max(0.,((p[0]-ax)*vx+(p[1]-ay)*vy)/vv)) if vv else 0.
 return math.hypot(p[0]-ax-t*vx,p[1]-ay-t*vy)

def static_clear(a,b,stable):
 for s in stable:
  x,y0,y1,_=s
  # Exact minimum distance between the moving track and vertical capsule axis.
  if a[0]!=b[0]:
   t=(x-a[0])/(b[0]-a[0]);y=a[1]+(b[1]-a[1])*t
   if 0<=t<=1 and y0<=y<=y1:return False
  elif a[0]==x and min(a[1],b[1])<=y1 and max(a[1],b[1])>=y0:return False
  separation=min(point_seg(a,s),point_seg(b,s),distance_point_track((x,y0),a,b),distance_point_track((x,y1),a,b))
  if separation<CLEARANCE:return False
 return True

def route(start,goal,occupied,stable,margin):
 lo=-margin;hi=4+margin;top=-margin;bottom=6+margin
 q=deque([start]);prev={start:None}
 while q:
  p=q.popleft()
  if p==goal:
   path=[]
   while p is not None:path.append(p);p=prev[p]
   return path[::-1]
  options=sorted(DIRECTIONS,key=lambda d:dist((p[0]+d[0],p[1]+d[1]),goal))
  for dx,dy in options:
   n=(p[0]+dx,p[1]+dy)
   if not(lo<=n[0]<=hi and top<=n[1]<=bottom) or n in prev or n in occupied:continue
   if any(moving_distance(p,n,o,o)<CLEARANCE for o in occupied):continue
   if not static_clear(p,n,stable):continue
   prev[n]=p;q.append(n)
 return None

def paths_for(start,end,stable):
 now=set(start);target=set(end);fixed=now&target;remaining=now-target;missing=target-now;paths=[]
 while missing:
  best=None
  for a in sorted(remaining):
   for b in sorted(missing):
    if best and dist(a,b)>best[0]:continue
    p=route(a,b,now-{a},stable,0)
    if p is None:continue
    cost=sum(dist(x,y) for x,y in zip(p,p[1:]))
    if best is None or cost<best[0]:best=(cost,a,b,p)
  if best is None:
   for a in sorted(remaining):
    for b in sorted(missing):
     p=route(a,b,now-{a},stable,1)
     if p is not None:
      cost=sum(dist(x,y) for x,y in zip(p,p[1:]))+2
      if best is None or cost<best[0]:best=(cost,a,b,p)
  if best is None:raise RuntimeError('No collision-free route')
  _,a,b,p=best;paths.append(p);now.remove(a);now.add(b);remaining.remove(a);missing.remove(b)
 # Conflicting paths follow dependencies; disjoint paths move simultaneously.
 fixed=sorted(fixed);positions=[p[0] for p in paths];indices=[0 for p in paths];ticks=[np.array(positions+fixed,float)]
 for _ in range(100):
  if all(indices[i]==len(paths[i])-1 for i in range(len(paths))):break
  proposed=list(positions);active=[]
  for i,p in enumerate(paths):
   if indices[i]+1>=len(p):continue
   a=positions[i];b=p[indices[i]+1]
   if any(moving_distance(a,b,o,o)<CLEARANCE for o in fixed):continue
   if any(i!=j and moving_distance(a,b,positions[j],proposed[j])<CLEARANCE for j in range(len(paths))):continue
   if not static_clear(a,b,stable):continue
   proposed[i]=b;active.append(i)
  if not active:raise RuntimeError('Routing deadlock')
  for i in active:indices[i]+=1
  positions=proposed;ticks.append(np.array(positions+fixed,float))
 else:raise RuntimeError('Too many steps')
 if not paths:return [np.array(fixed,float).reshape((-1,2))]
 assert set(map(tuple,ticks[0]))==set(start) and set(map(tuple,ticks[-1]))==set(end)
 return ticks

def align(anchors,park,coords):
 lookup={p:a for p,a in zip(park,anchors)};return np.array([lookup[tuple(c.astype(int))] for c in coords]).reshape((-1,4))

def plan(a,b):
 ka=set(map(key,a));kb=set(map(key,b));common=ka&kb;stable=np.array(sorted(common),float).reshape((-1,4));realA=[s for s in a if key(s) not in common];realB=[s for s in b if key(s) not in common];count=max(len(realA),len(realB))
 if not count:return stable,np.empty((0,4)),np.empty((0,4)),[np.empty((0,2))]
 old,pa=parking(realA,a,stable,count,realB);new,pb=parking(realB,b,stable,count,realA);ticks=paths_for(pa,pb,stable)
 return stable,align(old,pa,ticks[0]),align(new,pb,ticks[-1]),ticks

def blend(t):return t*t*(3-2*t)
def shape_at(plan,t):
 fixed,old,new,ticks=plan
 if not len(old):return fixed
 t=np.clip(t,0,1)
 # vertical-only extraction in place, moving only isolated circles on separate tracks, then axial growth.
 if t<.24:
  f=blend(t/.24);moving=old*(1-f)+np.array([circle(p) for p in ticks[0]])*f
 elif t<.76:
  f=(t-.24)/.52;pos=f*(len(ticks)-1);i=min(len(ticks)-1,int(pos));j=min(len(ticks)-1,i+1);f=blend(pos-i);moving=np.array([circle(p) for p in ticks[i]*(1-f)+ticks[j]*f])
 else:
  f=blend((t-.76)/.24);moving=np.array([circle(p) for p in ticks[-1]])*(1-f)+new*f
 return np.vstack([fixed,moving])
