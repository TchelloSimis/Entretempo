# Compilar o Entretempo

O projeto usa o compilador Kotlin 2.1.21, AAPT2 e D8 diretamente, sem Gradle. Execute os comandos na raiz do repositório, em Linux com Bash, JDK 17, Python 3.10+, `zip`, OpenSSL e Android SDK com `platforms;android-36` e `build-tools;36.0.0`.

## Preparação e testes

Ajuste `JAVA_HOME` e `ANDROID_HOME` para sua instalação. Use a mesma sessão para os comandos abaixo.

```bash
export JAVA_HOME="${JAVA_HOME:-$(dirname "$(dirname "$(readlink -f "$(command -v javac)")")")}"
export PATH="$JAVA_HOME/bin:$PATH"
export ANDROID_HOME="${ANDROID_HOME:-$HOME/Android/Sdk}"
umask 077
export TMPDIR="$(mktemp -d)"
python3 bootstrap.py
bash check-weather.sh
bash check-scene.sh
```

`bootstrap.py` baixa e confere as dependências da Maven Central. Por padrão elas ficam em `~/.cache/entretempo/kotlin-2.1.21`. A biblioteca `org.json` da JVM é exclusiva dos testes. O app usa a implementação do Android.

Os testes rodam com os dados incluídos. `check-weather.sh` também testa o verificador de versões com respostas locais, incluindo erros de rede, validade do cache e limites do GitHub. Para testar também a consulta ao Open-Meteo, execute `bash check-weather.sh live`. A suíte visual compara as cores e poses com referências fixas, sem precisar de um navegador. O teste de histórias verifica os quadros de cada desfecho, a abertura antes da intervenção, a área protegida do cabeçalho, os gestos secretos e a retomada em outra visita. `MotionTest` exercita oclusão, relógio e os contatos do voo. `StagingTest` compara as aberturas espelhadas, verifica os alvos depois da oclusão e executa os quatro percursos de cada episódio até salvar e reler o desfecho. Isso não substitui a revisão artística ou o teste da interface em um aparelho.

Para rever a encenação, use o caminho `Scene JAR` impresso no fim de `check-scene.sh`:

```bash
bash krun "$JAR" com.tchellosimis.entretempo.BlockingKt scan all 30 > "$TMPDIR/poses.tsv"
bash krun "$JAR" com.tchellosimis.entretempo.BlockingKt sheet all all "$TMPDIR/pranchas"
```

O inspetor mede a distância entre silhuetas; `still` e `blank` registram os maiores intervalos de imagem repetida e de camada vazia entre 18% e 84% da cena, em passos da amostragem escolhida. Uma pausa ou um mergulho pode ser intencional. As pranchas mostram o cenário e a visita sem o pato, de cima para baixo: A, A+, B, B+. Veja os [critérios de encenação](docs/encenacao.md).

## Assinatura local

Gere sua própria chave **uma única vez**, fora do repositório. Guarde o diretório em local seguro para futuras atualizações da sua variante. A chave usada nos APKs publicados não faz parte do projeto.

```bash
export ENTRE_KEY="$(mktemp -d "$HOME/entretempo-key.XXXXXXXX")"
openssl rand -hex 24 > "$ENTRE_KEY/pin"
keytool -genkeypair -alias preview -storetype PKCS12 \
  -keystore "$ENTRE_KEY/test.p12" -storepass:file "$ENTRE_KEY/pin" \
  -dname 'CN=Entretempo Local' -keyalg RSA -keysize 3072 -validity 3650
```

Em sessões posteriores, defina `ENTRE_KEY` com o caminho existente em vez de gerar outra chave. O Android não permite atualizar uma instalação com um APK assinado por outra chave.

```bash
bash build.sh
python3 verify.py ../Entretempo-23.apk
```

A saída é `../Entretempo-23.apk`. O script verifica alinhamento, assinatura, classes e recursos. O pacote é `com.tchellosimis.entretempo`, com API mínima 31 e alvo 36. Na publicação do GitHub, o arquivo recebe o nome `Entretempo.apk`.
