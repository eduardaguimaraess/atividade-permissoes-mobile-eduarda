# WeatherNow — Versão com Permissão Android

## Descrição
Aplicativo Android que permite consultar o clima de uma cidade utilizando uma API pública. Nesta nova versão, o aplicativo foi evoluído para incluir o uso da localização do usuário, permitindo que o clima seja consultado automaticamente com base na região atual.

## Relação com a atividade anterior
Na atividade anterior, o aplicativo permitia ao usuário digitar manualmente o nome de uma cidade para consultar o clima utilizando uma API pública.  
Nesta versão, foi adicionada a funcionalidade de utilizar a localização do usuário, solicitando permissão Android e integrando essa funcionalidade ao fluxo do aplicativo.

## API utilizada
- Nome da API: wttr.in
- Endpoint utilizado: https://wttr.in/{cidade}?format=j1
- Dados exibidos no app:
  - Temperatura atual
  - Sensação térmica
  - Temperatura máxima e mínima
  - Umidade
  - Velocidade do vento
  - Descrição do clima

## Permissão Android utilizada
- Permissão escolhida: ACCESS_FINE_LOCATION
- Onde ela foi declarada no Manifest:
```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
````

## Fluxo da permissão
1. A permissão já foi concedida.
- O aplicativo verifica a permissão, identifica que já foi concedida e executa diretamente a função de obtenção de localização, realizando a consulta do clima automaticamente.

2. O usuário concede a permissão.
- O aplicativo solicita a permissão, o usuário aceita e o app exibe uma mensagem de confirmação. Em seguida, a função de localização é executada e o clima é consultado automaticamente.

3. O usuário nega a permissão.
- O aplicativo exibe uma mensagem informando que a permissão foi negada e continua funcionando normalmente, permitindo que o usuário utilize a consulta manual por cidade.

## Funcionalidades
- Consumo de API pública
- Validação de entrada
- Funcionalidade com permissão Android
- Tratamento de permissão concedida
- Tratamento de permissão negada
- Exibição de feedback ao usuário

## Tecnologias utilizadas
- Kotlin
- Android Studio
- XML
- Biblioteca de requisição/API utilizada: Volley
- Permissão Android escolhida: ACCESS_FINE_LOCATION

## Como executar o projeto
1. Clonar este repositório.
2. Abrir o projeto no Android Studio.
3. Aguardar a sincronização do Gradle.
4. Executar em emulador ou dispositivo físico.
5. Testar a funcionalidade de API.
6. Testar a funcionalidade que solicita permissão.

## Prints do aplicativo
<img width="1920" height="978" alt="image" src="https://github.com/user-attachments/assets/67b9bc7f-6646-4fcb-af44-33027caf3bcf" />
<img width="1920" height="994" alt="image" src="https://github.com/user-attachments/assets/cc8ab8af-0f44-4b3d-bf72-1b90f1fc0c29" />
<img width="1920" height="1021" alt="image" src="https://github.com/user-attachments/assets/655f87c6-694e-4782-a984-8cc6539d0c12" />
<img width="1920" height="1026" alt="image" src="https://github.com/user-attachments/assets/10ae24da-4ce9-48c6-952e-9077d9e79241" />

## Autor 
Eduarda Guimarães Monteiro
