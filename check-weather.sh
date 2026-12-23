set -eu
cd "$(dirname "$0")"
export EXTRA_CP="${ENTRE_KT:-$HOME/.cache/entretempo/kotlin-2.1.21}/json.jar"
lab=$(mktemp -d "${TMPDIR:-/tmp}/meteo.XXXXXXXX")
bash kcompile src/Weather.kt tests/WeatherTest.kt -d "$lab/data.jar"
bash krun "$lab/data.jar" com.tchellosimis.entretempo.WeatherTestKt "$@"
