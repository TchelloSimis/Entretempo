# Encenação no Lago

O visitante precisa contar a história mesmo para quem nunca viu o catálogo. Na escala da previsão, leia primeiro a silhueta e a direção do olhar, depois o objeto em jogo. A paisagem continua sendo o Ibirapuera. Não acrescente texto, HUD, trilha, partículas genéricas nem outros focos concorrentes. Retícula fixa na peça, áreas de cor inteiras para o gesto; sem fade. Confira no lago, não só em fundo liso.

## Identidade e relógio

A chave `grupo.índice` identifica o histórico local. Preserve ordem, número de episódios, personagens, condições, datas e segredos. `Stage.begin` prepara a grade 240 × 234 daquela pose. `Book.play` é puro para uma dada cena, tempo, caminho e espelhamento. O espelho pertence ao palco, `focus` acompanha o corpo. O par sem toque é 0 e 1 (A, B); os pares com intervenção são 2 e 3 (A+, B+). A lista `branches` segue a ordem do código. Em `t < .45` a imagem e o alvo precisam ser os mesmos entre 0/2 e 1/3. A intervenção muda o que acontece, não só o tom ou um enfeite. A e B não precisam começar iguais. Ninguém avança um capítulo por ter visto o começo.

## Critérios de leitura

- Verifique as quatro versões, em particular os dois lados das mudanças de fase. Antecipe o gesto e faça uma pausa onde a piada precisa ser lida. Varie o ritmo conforme o personagem, sem transformar todo percurso numa sequência de arranques e freadas.
- Contato tem posição e instante: o bico, a mão, a pata ou o veículo chega ao objeto antes que ele reaja. Separe o que entra, o que recebe a ação e o que sai. Confira os apoios, a direção da marcha, a gravidade e a linha d’água. Magia também tem causa.
- Encene entrada e saída pela borda ou por oclusão, preserve a região da previsão, desenhe peso com sombra ou reflexo coerente. Não suma com o personagem no meio do quadro para cumprir o prazo. A camada do episódio é vazia nos dois extremos. Use as chaves de cor de `Stage`; nada de bitmaps, relógios ou aleatoriedade por quadro.
- Se uma ideia se repete em outro livro, mude a mecânica e a consequência antes de editar o título. Faça o texto coincidir com a ação visível. Preserve a identidade de cada descoberta.

## Divisão do trabalho

Cada livro responde pelo roteiro, arte e movimento dos seus episódios: `Plumage` (aves), `Lagoon` e `LagoonArt` (água), `Promenade` (pista), `Canopy` (margem), `Breeze` (invenções), `Folklore` e `FolkloreArt` (lendas), `Garden` (Bento e datas). `Cast` dirige o patinho e os encontros clássicos. A integração cuida de `Stage`, `Director`, iluminação, paisagem, apresentação Android, testes em conjunto e empacotamento. Não mude a interface dos livros nem a ordem em `Books.kt`.

## Verificação

`bash check-scene.sh` e `bash check-weather.sh` na raiz. Compare as versões com a mesma hora, semente e enquadramento. Reproduza também no consumidor com toque, arrasto, pausa, retorno e um trecho sem intervenção. O atlas detecta regressões mecânicas; a diferença entre duas assinaturas de imagem não prova que a piada funcionou.
