# Entretempo

Previsão do tempo para São Paulo no lago do Ibirapuera. Arraste a régua de horas: o sol atravessa o céu, os reflexos mudam com a luz e a previsão acompanha o horário escolhido.

**[Baixar o APK para Android 12 ou superior](https://github.com/TchelloSimis/Entretempo/releases/latest/download/Entretempo.apk)** · [Versões e notas](https://github.com/TchelloSimis/Entretempo/releases)

<p>
  <img src="docs/tarde.png" width="32%" alt="Lago às 16h com temperatura de 34 graus e aviso sobre proteção solar">
  <img src="docs/noite.png" width="32%" alt="Reflexo da lua às 21h e probabilidade de chuva por hora">
  <img src="docs/semana.png" width="32%" alt="Curvas de índice UV, horas de proteção e pico de cada dia da semana">
</p>

*Prévias da interface Android renderizadas com Robolectric e uma previsão de exemplo.*

## Como explorar

- Toque em **Temperatura**, **Chuva** ou **Índice UV** para comparar as próximas horas e os sete dias. Toque em um dia para abri-lo e em **Agora** para voltar ao presente.
- Abra o resumo abaixo dos gráficos para ver os valores hora a hora. Na semana, a chance de chuva é a maior probabilidade horária do dia. O destaque de proteção solar começa em UV 3.
- Toque na água e observe os visitantes do lago. Em **Ajustes**, ao lado de *Sete dias*, você pode pausar as animações, escolher a vegetação, mudar entre °C e °F ou usar as cores do Android.

## Dados e privacidade

O app consulta o [Open-Meteo](https://open-meteo.com/) por HTTPS para um ponto fixo do parque, no horário de São Paulo. Não solicita a localização do aparelho nem exige uma conta. A única permissão é `INTERNET`. O serviço de previsão recebe a consulta e o endereço IP da conexão. Preferências e a última previsão válida ficam no aparelho.

Sem conexão, o app pode exibir a previsão salva ou a amostra incluída na instalação. Confira o horário da atualização e o aviso de dados antigos. A previsão não é uma medição em tempo real.

## Desenvolvimento

Aplicativo nativo em Kotlin, com Android Views e Canvas. O cenário e os personagens são desenhados em uma grade de 240 × 234 pixels. Não usa WebView.

[Compilar e testar](BUILD.md) · [Código Kotlin](src/) · [Testes](tests/)

## Créditos

- Dados meteorológicos: [Open-Meteo](https://open-meteo.com/), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). O app agrupa amostras horárias em dias, calcula extremos e destaca intervalos de chuva e proteção solar. [Origem da amostra](assets/capture.json).
- Tipografia: [Tiny5](https://github.com/google/fonts/tree/main/ofl/tiny5), de The Tiny5 Project Authors, e [Galmuri7](https://github.com/quiple/galmuri), de Lee Minseo. Fontes originais sob SIL OFL 1.1: [Tiny5](assets/OFL-Tiny5.txt) e [Galmuri7](assets/OFL-Galmuri.txt).
- Kotlin 2.1.21 e JetBrains Annotations 13.0: [avisos e licenças](docs/terceiros.md).
- Inspiração para a interação entre paisagem e previsão: [Aadi Chowdhury](https://x.com/AadiChowdhury7/status/2135593746108387464).
