# PostViewer

Projeto desenvolvido por Arthur Mascaro, matrícula SC3044599, para a disciplina de Programação para Dispositivos Móveis.

## Sobre o aplicativo

O PostViewer é um aplicativo Android que consome a API pública JSONPlaceholder. A tela inicial apresenta os posts disponíveis e permite abrir os detalhes de cada um. Na tela de detalhes são exibidos os comentários recebidos da API e também é possível adicionar comentários locais, que ficam salvos no dispositivo.

Os posts são carregados pelo endereço `https://jsonplaceholder.typicode.com/posts`. Os comentários são carregados de acordo com o post selecionado pelo endereço `https://jsonplaceholder.typicode.com/posts/{id}/comments`.

## Como executar

Para executar o projeto, abra a pasta no Android Studio, aguarde a sincronização do Gradle e selecione um emulador ou dispositivo com Android 8.0 ou superior. Em seguida, execute o módulo `app`.

O computador precisa ter uma versão recente do Android Studio, o SDK do Android configurado e acesso à internet para carregar os dados da API.

## Tecnologias

O aplicativo foi desenvolvido em Kotlin com Jetpack Compose para a interface. A navegação entre as telas utiliza Navigation Compose. O Retrofit e o Gson são responsáveis pelas requisições e pela conversão das respostas da API. O Room é utilizado para salvar os comentários locais. O estado das telas é controlado por ViewModel e StateFlow.

## Organização do projeto

O projeto foi separado entre interface, acesso remoto, persistência local e repositórios. As telas recebem estados prontos dos ViewModels e não acessam diretamente a API ou o banco de dados.

Os comentários remotos e locais são convertidos para o mesmo modelo e apresentados em uma única lista. A propriedade `isLocal` identifica a origem de cada comentário. Os comentários locais são associados ao identificador do post e permanecem salvos após o aplicativo ser fechado.

As telas também possuem estados de carregamento, conteúdo vazio e falha de comunicação para informar ao usuário o que está acontecendo durante o uso do aplicativo.
