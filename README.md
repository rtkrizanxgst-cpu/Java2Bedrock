# Java2Bedrock — protótipo Android

Interface inicial em Kotlin + Jetpack Compose, com tema gamer preto/vermelho.

## O que já está implementado
- Tela inicial Android.
- Solicitação da permissão de notificações no Android 13 ou superior.
- Seletor de arquivos para escolher um mod Java.
- Botão inicialmente cinza; fica vermelho/ativo após selecionar um arquivo.
- Aviso transparente de que a conversão real ainda não foi implementada.

## O que ainda falta
Este protótipo **não converte nem instala mods**. Mods Java normalmente dependem de APIs, bibliotecas e código incompatíveis com Bedrock. O port do Alien Evolution precisa ser refeito como add-on Bedrock (Behavior Pack + Resource Pack), incluindo entidades, modelos, texturas, animações, habilidades e balanceamento.

## Como gerar o APK
1. Instale o Android Studio em um computador.
2. Abra a pasta deste projeto no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Selecione **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. O APK de teste será gerado em `app/build/outputs/apk/debug/app-debug.apk`.

Requisitos: Android Studio recente e JDK 17.

## Gerar APK usando apenas o celular (GitHub Actions)
1. No navegador do celular, entre em https://github.com e crie uma conta ou entre na sua.
2. Crie um repositório novo e envie todos os arquivos desta pasta (incluindo a pasta oculta `.github/workflows`).
3. Abra a aba **Actions**, selecione **Build Android APK** e toque em **Run workflow** (ou aguarde o build automático após enviar para `main`).
4. Quando terminar, abra a execução concluída e baixe o artefato **Java2Bedrock-debug-apk**.
5. Extraia o ZIP do artefato e instale `app-debug.apk`. Talvez seja necessário permitir instalação de apps dessa origem nas configurações do Android.

O build na nuvem gera um APK de depuração para testes, não um APK publicado/assinado para distribuição.
