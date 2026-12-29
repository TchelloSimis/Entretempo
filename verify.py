import sys,zipfile,hashlib,pathlib
z=zipfile.ZipFile(sys.argv[1]);assert z.testzip()==None and len(z.namelist())==len(set(z.namelist()))
assert not any(n.endswith(('.js','.html','.wasm','.so','.java','.css','.jar')) for n in z.namelist())
assets=[n for n in z.namelist() if n.startswith('assets/')];assert sorted(assets)==['assets/Galmuri7.ttf','assets/OFL-Galmuri.txt','assets/OFL-Tiny5.txt','assets/Tiny5.ttf','assets/capture.json','assets/seed.json']
for name in assets:assert z.read(name)==pathlib.Path(name).read_bytes()
code=b''.join(z.read(n) for n in z.namelist() if n.endswith('.dex'))
for x in (b'android/webkit/WebView',b'evaluateJavascript',b'JavascriptInterface',b'org/mozilla/javascript',b'com/eclipsesource/v8'):
    assert x not in code,x
for name in ('Lake','Cast','Flight','Lago','Updates','ReleaseFeed','ReleaseChecks','Spark','Weather','Stamp','Hours','Wheels','LakeView','Paints','Director','Stage','Garden','Plumage','Lagoon','Promenade','Canopy','Breeze','Folklore'):
    assert ('Lcom/tchellosimis/entretempo/'+name+';').encode() in code,name
print('Verified: native app classes, no web payload or WebView; assets',assets)
