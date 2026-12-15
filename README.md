# HzUnlock Pro — Beta 1

Primeira base do aplicativo Android.

## O que esta versão faz
- Lista as telas que o Android disponibiliza para o aplicativo.
- Mostra nome, ID, estado e modo atual.
- Lista resoluções e taxas de atualização que o Android reporta como suportadas.
- Permite atualizar a leitura manualmente.

## O que ainda NÃO faz
- Não altera modos de exibição.
- Não executa comandos Root/KernelSU/Magisk.
- Não confirma a frequência física recebida pelo monitor.
- Não promete desbloquear 120 Hz no espelhamento USB-C/HDMI.

Isso é intencional: primeiro precisamos descobrir o que o S25 e a One UI expõem durante o espelhamento. Forçar um modo não anunciado pode causar tela preta ou instabilidade.

## Como abrir
1. Extraia o ZIP.
2. Abra a pasta `HzUnlockPro_Beta1` no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Conecte o Galaxy S25 com a depuração USB autorizada.
5. Execute o app.
6. Faça uma leitura sem o monitor e outra com o hub/monitor conectado; guarde os resultados ou envie capturas de tela.

Requisitos de compilação: Android Studio recente, JDK 17 e Android SDK 35.
