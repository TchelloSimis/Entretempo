#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
export JAVA_HOME="${JAVA_HOME:-$HOME/.local/opt/jdk-17}"
export PATH="$JAVA_HOME/bin:$PATH"
SDK=${ANDROID_HOME:-$HOME/Android/Sdk};bt="$SDK/build-tools/36.0.0";api="$SDK/platforms/android-36/android.jar"
lib=${ENTRE_KT:-$HOME/.cache/entretempo/kotlin-2.1.21}
work=$(mktemp -d "${TMPDIR:?}/entretempo-native.XXXXXXXX")
mkdir -p "$work/dex"
for f in Scene Cast Flight Lake Weather Land Color Lago Charts;do test -s "src/$f.kt";done
"$bt/aapt2" compile --dir res -o "$work/res.zip"
"$bt/aapt2" link -o "$work/base.apk" --manifest AndroidManifest.xml -I "$api" -A assets "$work/res.zip"
EXTRA_CP="$api" bash kcompile src/*.kt -d "$work/app.jar"
"$bt/d8" --release --min-api 31 --lib "$api" --output "$work/dex" "$work/app.jar" "$lib/kotlin-stdlib.jar" "$lib/annotations.jar"
(cd "$work/dex"; zip -q -0 "$work/base.apk" classes*.dex)
"$bt/zipalign" -f 4 "$work/base.apk" "$work/aligned.apk"
key="${ENTRE_KEY:?Set ENTRE_KEY to your private signing directory. See BUILD.md.}";umask 077
test -r "$key/test.p12" && test -r "$key/pin" || { printf 'Missing private local signing material. See BUILD.md.\n';exit 1; }
out=../Entretempo-22.apk
"$bt/apksigner" sign --ks "$key/test.p12" --ks-pass file:"$key/pin" --ks-key-alias preview --v4-signing-enabled false --out "$work/signed.apk" "$work/aligned.apk"
"$bt/zipalign" -c 4 "$work/signed.apk"
"$bt/apksigner" verify --verbose --print-certs "$work/signed.apk"
"$bt/aapt" dump badging "$work/signed.apk" | python3 -c 'import sys;print("".join(x for x in sys.stdin if x.startswith(("package:","sdkVersion:","targetSdkVersion:","uses-permission:","launchable-activity:"))))'
python3 verify.py "$work/signed.apk"
cp "$work/signed.apk" "$out"
sha256sum "$out"; printf 'Build dir %s\n' "$work"
