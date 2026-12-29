<img src="docs/icone.png" alt="Sol em pixel art refletido no lago" width="72" align="right">

# Entretempo

A previsão de onde você está, ilustrada pelo lago do Ibirapuera. Arraste a régua de horas: o sol atravessa o céu, os reflexos mudam com a luz e a previsão acompanha o horário escolhido.

**[Baixar o APK para Android 12 ou superior](https://github.com/TchelloSimis/Entretempo/releases/latest/download/Entretempo.apk)** · [Versões e notas](https://github.com/TchelloSimis/Entretempo/releases)

<p>
  <img src="docs/tarde.png" width="32%" alt="Lago às 16h com temperatura de 34 graus e aviso sobre proteção solar">
  <img src="docs/noite.png" width="32%" alt="Reflexo da lua às 21h e probabilidade de chuva por hora">
  <img src="docs/semana.png" width="32%" alt="Curvas de índice UV, horas de proteção e pico de cada dia da semana">
</p>

*Prévias da interface Android renderizadas com Robolectric e uma previsão de exemplo.*

## Como explorar

- Na primeira abertura, escolha **Usar minha localização** ou **Usar São Paulo**. Para mudar depois, toque na cidade ou em **Ajustes → Local da previsão**.
- Role ou toque em **Sete dias** para ir à semana. Toque no título outra vez para voltar ou abra um dos dias para conferir as horas.
- Toque em **Temperatura**, **Chuva** ou **Índice UV** para comparar as próximas horas e os sete dias. Toque em um dia para abri-lo e em **Agora** para voltar ao presente.
- Abra o resumo abaixo dos gráficos para ver os valores hora a hora. Na semana, a chance de chuva é a maior probabilidade horária do dia. O destaque de proteção solar começa em UV 3.
- Toque na água e observe os visitantes do lago. Em **Ajustes**, ao lado de *Sete dias*, você pode pausar as animações, escolher a vegetação, mudar entre °C e °F ou usar as cores do Android.

## Na margem

O caminho do outro lado do lago é um atalho: toque nele entre as árvores para chamar alguém. No começo da cena, toque na pessoa ou no bicho que está chegando. Pode só observar ou intervir. O começo é igual, mas o gesto pode mudar o rumo da história. Espere o visitante sair de trás das folhas para tocar nele. Arrastar na horizontal continua mudando a hora.

Há também segredos. Em **Ajustes → No lago**, procure uma sequência de quatro toques. Repita o ritmo perto da borda inferior da água, dividindo a largura em três partes. Quando a água responder com três gotinhas douradas, espere o visitante atual sair. A pista muda depois de cada segredo concluído. Em **Movimento → Pausado** a cena fica parada e as pistas ficam ocultas.

O lago guarda neste aparelho quais histórias e desfechos você já viu, para espaçar repetições e continuar a história de Bento em outras visitas. Esse histórico não inclui datas, horários ou localização e não é enviado a nenhum serviço.

## Atualizações

Em **Ajustes → Atualizações**, toque em **Buscar agora** para comparar a versão instalada com a última versão estável publicada no GitHub. Se houver uma mais nova, um ponto aparece no botão de ajustes. Abra o link da versão para ler as notas e baixar o APK. O Entretempo não baixa nem instala atualizações sozinho.

A **Busca automática** vem ligada. O app pode consultar o GitHub ao entrar em primeiro plano ou abrir os ajustes. Depois de uma consulta bem-sucedida, espera pelo menos 15 minutos para repetir a busca automática. A opção de desligar fica salva e não impede consultas manuais.

## Dados e privacidade

Na busca de atualizações, o app consulta a API pública do GitHub por HTTPS, sem conta ou token. O GitHub vê o IP da conexão. O app não envia a ele a sua localização, a previsão, o histórico do lago nem a versão instalada. A comparação ocorre no aparelho. O último resultado bem-sucedido vale por até 24 horas; um erro de conexão não confirma que o app está em dia.

A localização é opcional. No modo local, o Android obtém uma posição com o app aberto, por GPS ou por outros provedores disponíveis. A permissão aproximada basta. Não há serviço de rastreamento em segundo plano. Para trocar o modo ou tentar de novo, toque no nome do local.

O app envia ao [Open-Meteo](https://open-meteo.com/) por HTTPS a latitude e a longitude arredondadas a duas casas decimais. O serviço também vê o IP da conexão. O geocodificador do Android pode consultar um serviço externo para obter o nome da cidade com o mesmo ponto arredondado. Se ele não encontrar um nome, o título mostra **Local atual**. Os horários da previsão seguem o fuso do lugar consultado, não o do telefone. Não é preciso criar conta.

A escolha do modo é salva. A previsão de localização fica apenas na memória. No modo São Paulo, a consulta usa o ponto fixo do parque, sem obter a localização do aparelho. Só a previsão fixa é salva em disco. Sem conexão, confira a cidade e o horário: o app pode manter o último resultado em tela ou exibir uma cópia de São Paulo, inclusive a amostra incluída na instalação. Os valores são previsões, não medições em tempo real.

## Desenvolvimento

Aplicativo nativo em Kotlin, com Android Views e Canvas. O cenário e os personagens são desenhados em uma grade de 240 × 234 pixels. Não usa WebView.

[Compilar e testar](BUILD.md) · [Código Kotlin](src/) · [Testes](tests/)

## Créditos

- Dados meteorológicos: [Open-Meteo](https://open-meteo.com/), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). O app agrupa amostras horárias em dias, calcula extremos e destaca intervalos de chuva e proteção solar. [Origem da amostra](assets/capture.json).
- Tipografia: [Tiny5](https://github.com/google/fonts/tree/main/ofl/tiny5), de The Tiny5 Project Authors, e [Galmuri7](https://github.com/quiple/galmuri), de Lee Minseo. Fontes originais sob SIL OFL 1.1: [Tiny5](assets/OFL-Tiny5.txt) e [Galmuri7](assets/OFL-Galmuri.txt).
- Kotlin 2.1.21 e JetBrains Annotations 13.0: [avisos e licenças](docs/terceiros.md).
- Inspiração para a interação entre paisagem e previsão: [Aadi Chowdhury](https://x.com/AadiChowdhury7/status/2135593746108387464).
