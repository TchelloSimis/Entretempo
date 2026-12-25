set -eu
cd "$(dirname "$0")"
lab=$(mktemp -d "${TMPDIR:?}/lago.XXXXXXXX")
bash kcompile src/Scene.kt src/Cast.kt src/Flight.kt src/Lake.kt src/Fable.kt src/Director.kt src/Books.kt src/Garden.kt \
    src/Plumage*.kt src/Lagoon*.kt src/Promenade*.kt src/Canopy*.kt src/Breeze*.kt src/Folklore*.kt \
    tests/MotionTest.kt tests/StagingTest.kt tests/Blocking.kt tests/StoriesTest.kt tests/Integrated.kt tests/CastTest.kt tests/LakeTest.kt -d "$lab/scene.jar"
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.MotionTestKt
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.CastTestKt
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.LakeTestKt
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.IntegratedKt "$@"
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.StoriesTestKt
bash krun "$lab/scene.jar" com.tchellosimis.entretempo.StagingTestKt
printf 'Scene JAR: %s/scene.jar\n' "$lab"
