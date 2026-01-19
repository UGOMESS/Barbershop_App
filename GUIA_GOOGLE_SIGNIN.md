# Guia de Configuração - Google Sign-In

## 🚀 Visão Geral

O aplicativo agora possui suporte para **Login e Cadastro via Google**. Isso permite que os usuários acessem o app rapidamente usando suas contas do Google existentes.

## 🛠️ Configuração Necessária

Para que o Login via Google funcione corretamente no seu ambiente de desenvolvimento e em produção, você precisa seguir estes passos no **Google Cloud Console**:

### 1. Criar um Projeto no Google Cloud
1. Acesse o [Google Cloud Console](https://console.cloud.google.com/).
2. Crie um novo projeto ou selecione um existente.

### 2. Configurar a Tela de Consentimento OAuth
1. Vá em **APIs e Serviços > Tela de consentimento OAuth**.
2. Escolha o tipo de usuário (Externo) e clique em **Criar**.
3. Preencha as informações básicas do app (Nome, email de suporte, etc.).
4. Adicione o escopo `.../auth/userinfo.email` e `.../auth/userinfo.profile`.

### 3. Criar Credenciais de Cliente Android
1. Vá em **APIs e Serviços > Credenciais**.
2. Clique em **Criar Credenciais > ID do cliente OAuth**.
3. Selecione o tipo de aplicativo **Android**.
4. Preencha os campos:
   - **Nome:** Android Client
   - **Nome do pacote:** `com.example.agendamentobeleza`
   - **Impressão digital SHA-1:** (Veja como obter abaixo)

### 4. Como obter a impressão digital SHA-1
No terminal do seu computador, dentro da pasta do projeto, execute:

**Windows:**
```bash
keytool -list -v -keystore %USERPROFILE%\.android\debug.keystore -alias androiddebugkey -storepass android -keypass android
```

**macOS/Linux:**
```bash
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

Copie o código **SHA1** e cole no Google Cloud Console.

## 💻 Implementação no Código

O código já está preparado com as seguintes funcionalidades:

### Dependências (build.gradle)
```gradle
implementation 'com.google.android.gms:play-services-auth:20.7.0'
```

### Lógica de Login (MainActivity.kt)
- **Configuração:** `GoogleSignInOptions` configurado para solicitar email e perfil.
- **Botão de Login:** Localizado na aba **Menu**.
- **Persistência:** O app verifica se o usuário já está logado ao abrir.
- **Logout:** Opção de sair disponível no menu após o login.

## 📱 Como Testar no App

1. Abra o aplicativo.
2. Vá para a aba **Menu** (último ícone na barra inferior).
3. Clique no botão **"Entrar com Google"**.
4. Selecione sua conta do Google.
5. Após o login, seu nome e email aparecerão no topo do menu.

## ⚠️ Notas Importantes

- **Firebase:** Se você decidir usar o Firebase no futuro, poderá integrar este login do Google com o **Firebase Authentication** facilmente.
- **Google-Services.json:** Para funcionalidades avançadas do Google/Firebase, você precisará baixar o arquivo `google-services.json` e colocá-lo na pasta `app/`.
- **Release:** Quando for publicar o app, você precisará adicionar também o SHA-1 da sua chave de produção (release key) no Google Cloud Console.

---

**Login via Google integrado com sucesso! 🛡️✨**
