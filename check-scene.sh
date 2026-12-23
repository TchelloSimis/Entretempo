set -eu
cd "$(dirname "$0")"
lab=$(mktemp -d "${TMPDIR:?}/lago.XXXXXXXX")
bash kcompile src/Scene.kt src/Cast.kt src/Lake.kt tests/Integrated.kt tests/CastTest.kt tests/LakeTest.kt -d "$lab/scene.jar"
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.CastTestKt
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.LakeTestKt
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.IntegratedKt "$@"