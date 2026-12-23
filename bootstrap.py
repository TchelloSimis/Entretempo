from pathlib import Path
from urllib.request import urlopen
import concurrent.futures,hashlib,os
base=Path(os.environ.get('ENTRE_KT',Path.home()/'.cache/entretempo/kotlin-2.1.21'));base.mkdir(parents=True,exist_ok=True)
deps=[('org.jetbrains.kotlin', 'kotlin-stdlib', '2.1.21'), ('org.jetbrains.kotlin', 'kotlin-script-runtime', '2.1.21'), ('org.jetbrains.kotlin', 'kotlin-reflect', '1.6.10'), ('org.jetbrains.kotlin', 'kotlin-daemon-embeddable', '2.1.21'), ('org.jetbrains.intellij.deps', 'trove4j', '1.0.20200330'), ('org.jetbrains.kotlinx', 'kotlinx-coroutines-core-jvm', '1.8.0'), ('org.jetbrains.kotlin', 'kotlin-compiler-embeddable', '2.1.21'), ('org.jetbrains', 'annotations', '13.0'), ('org.json', 'json', '20250107')]
def fetch(dep):
 g,n,v=dep;url=f"https://repo.maven.apache.org/maven2/{g.replace('.','/')}/{n}/{v}/{n}-{v}.jar";target=base/(n+'.jar')
 data=target.read_bytes() if target.exists() else urlopen(url,timeout=60).read()
 assert hashlib.sha1(data).hexdigest()==urlopen(url+'.sha1',timeout=15).read().decode().split()[0]
 if not target.exists():target.write_bytes(data)
 print(n,hashlib.sha256(data).hexdigest())
with concurrent.futures.ThreadPoolExecutor(5) as pool:list(pool.map(fetch,deps))
