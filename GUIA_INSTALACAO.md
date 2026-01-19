# Guia de Instalação e Uso - Barbershop App

## Visão Geral

Este aplicativo Android foi desenvolvido para agendamento de serviços de beleza (barbearias, salões, espaços de estética) com funcionalidades similares ao **Uber** e **Espaçolaser**, incluindo:

- **Mapa interativo gratuito** usando OpenStreetMap (sem custos de API)
- **Localização em tempo real** do usuário
- **Cálculo de distância e tempo estimado** até estabelecimentos
- **Navegação integrada** com Google Maps e Waze
- **Sistema de avaliações** com estrelas
- **Interface moderna** com Material Design 3

## Tecnologias Utilizadas

- **Kotlin** - Linguagem de programação
- **Jetpack Compose** - Framework de UI moderna
- **OpenStreetMap (OSMDroid)** - Mapas gratuitos (alternativa ao Google Maps)
- **Google Play Services Location** - Para obter localização do usuário
- **Material Design 3** - Design system moderno

## Pré-requisitos

- **Android Studio** (versão Arctic Fox ou superior)
- **JDK 17** ou superior
- **Dispositivo Android** ou emulador com:
  - Android 7.0 (API 24) ou superior
  - Google Play Services instalado (para localização)
  - Conexão com internet

## Passo a Passo de Instalação

### 1. Abrir o Projeto

1. Abra o **Android Studio**
2. Clique em **File > Open**
3. Navegue até a pasta `AgendamentoBeleza` e selecione-a
4. Aguarde o Android Studio sincronizar o projeto

### 2. Sincronizar Dependências

1. Quando o projeto abrir, clique em **Sync Now** na barra superior
2. Aguarde o Gradle baixar todas as dependências
3. Se houver erros, verifique sua conexão com internet

### 3. Configurar Emulador ou Dispositivo

#### Opção A: Usar Emulador
1. Clique em **Tools > Device Manager**
2. Crie um novo dispositivo virtual (AVD)
3. Escolha um dispositivo com **Google Play** (importante para localização)
4. Selecione Android 11 ou superior
5. Clique em **Finish**

#### Opção B: Usar Dispositivo Físico
1. Ative o **Modo Desenvolvedor** no seu Android:
   - Vá em Configurações > Sobre o telefone
   - Toque 7 vezes em "Número da versão"
2. Ative **Depuração USB** em Configurações > Opções do desenvolvedor
3. Conecte o dispositivo via USB
4. Autorize a depuração no dispositivo

### 4. Executar o Aplicativo

1. Selecione o dispositivo/emulador no menu superior
2. Clique no botão **Run** (ícone de play verde) ou pressione **Shift + F10**
3. Aguarde a compilação e instalação
4. O app será aberto automaticamente

## Funcionalidades Principais

### 1. Mapa Gratuito com OpenStreetMap

O aplicativo usa **OpenStreetMap** através da biblioteca OSMDroid, que é **100% gratuita** e não requer chaves de API. Isso elimina custos com Google Maps API.

**Vantagens:**
- ✅ Sem custos de API
- ✅ Sem limites de requisições
- ✅ Mapas offline (após cache)
- ✅ Funciona em qualquer dispositivo

### 2. Localização em Tempo Real

O app solicita permissões de localização e mostra:
- Sua posição atual no mapa
- Distância até cada estabelecimento
- Tempo estimado de chegada

### 3. Navegação Integrada

Ao selecionar um estabelecimento, você pode:
- **Abrir no Google Maps** - Navegação turn-by-turn
- **Abrir no Waze** - Navegação com alertas de trânsito
- **Compartilhar localização** - Via WhatsApp, SMS, etc.

### 4. Sistema de Avaliações

Cada estabelecimento possui:
- Rating com estrelas (0-5)
- Número de avaliações
- Ordenação por melhor avaliado

### 5. Busca por Proximidade

A lista de estabelecimentos é automaticamente ordenada por:
1. Distância da sua localização
2. Avaliação (rating)

### 6. Interface Estilo Uber

- **Bottom sheets** para detalhes
- **Cards modernos** com informações claras
- **Ícones intuitivos** para cada ação
- **Animações suaves** entre telas

## Estrutura do Código

```
app/src/main/java/com/example/agendamentobeleza/
├── MainActivity.kt          # Tela principal com navegação
├── MapsActivity.kt          # Tela de mapa dedicada (opcional)
├── Utils.kt                 # Utilitários (distância, navegação, etc.)
└── AndroidManifest.xml      # Configurações e permissões
```

### Arquivos Importantes

| Arquivo | Descrição |
|---------|-----------|
| `MainActivity.kt` | Contém todas as telas do app (login, home, lista, detalhes, pagamento) |
| `MapsActivity.kt` | Tela de mapa fullscreen com marcadores |
| `Utils.kt` | Funções auxiliares para cálculos e integrações |
| `build.gradle` | Dependências e configurações do projeto |
| `AndroidManifest.xml` | Permissões e configurações do app |

## Permissões Necessárias

O aplicativo solicita as seguintes permissões:

| Permissão | Uso | Obrigatória? |
|-----------|-----|--------------|
| `ACCESS_FINE_LOCATION` | Localização precisa com GPS | Sim |
| `ACCESS_COARSE_LOCATION` | Localização aproximada por rede | Sim |
| `INTERNET` | Carregar tiles do mapa | Sim |
| `ACCESS_NETWORK_STATE` | Verificar conexão | Sim |
| `WRITE_EXTERNAL_STORAGE` | Cache de mapas (Android 9-) | Não |

## Personalização

### Adicionar Novos Estabelecimentos

Edite o arquivo `Utils.kt` na função `SampleData.getEstablishments()`:

```kotlin
EstablishmentData(
    id = "5",
    name = "Seu Estabelecimento",
    address = "Seu endereço completo",
    phone = "+5511999999999",
    latitude = -23.5505,  // Coordenada real
    longitude = -46.6333, // Coordenada real
    rating = 4.5f,
    reviewCount = 100,
    priceRange = "$$",
    services = listOf(
        Service("Nome do Serviço", 50.0, 30)
    ),
    openHour = 8,
    closeHour = 20
)
```

### Obter Coordenadas (Latitude/Longitude)

1. Acesse [Google Maps](https://www.google.com/maps)
2. Clique com botão direito no local desejado
3. Selecione "O que há aqui?"
4. As coordenadas aparecerão na parte inferior

### Alterar Cores e Tema

O app usa Material Design 3 com cores automáticas. Para personalizar:

1. Edite `app/src/main/res/values/themes.xml`
2. Ou use o [Material Theme Builder](https://m3.material.io/theme-builder)

## Solução de Problemas

### Erro: "Google Play Services não disponível"

**Solução:** Use um emulador com Google Play ou instale Google Play Services no dispositivo.

### Mapa não carrega

**Solução:** 
1. Verifique conexão com internet
2. Aguarde alguns segundos para carregar tiles
3. Tente fazer zoom in/out

### Localização não funciona

**Solução:**
1. Verifique se as permissões foram concedidas
2. Ative GPS/Localização no dispositivo
3. No emulador, defina localização em Extended Controls

### Erro de compilação

**Solução:**
1. Clique em **File > Invalidate Caches / Restart**
2. Execute **Build > Clean Project**
3. Execute **Build > Rebuild Project**

## Próximos Passos (Melhorias Futuras)

Para tornar o app ainda mais completo, considere adicionar:

1. **Backend Real**
   - Firebase Firestore para banco de dados
   - Firebase Authentication para login real
   - Sincronização em tempo real

2. **Notificações Push**
   - Lembretes de agendamento
   - Confirmações automáticas
   - Promoções

3. **Pagamento Integrado**
   - Mercado Pago
   - PagSeguro
   - Stripe

4. **Chat em Tempo Real**
   - Conversar com estabelecimento
   - Suporte ao cliente

5. **Sistema de Fidelidade**
   - Pontos por agendamento
   - Cupons de desconto
   - Programa de indicação

## Suporte

Para dúvidas ou problemas:

1. Verifique este guia primeiro
2. Consulte a documentação oficial:
   - [Android Developers](https://developer.android.com)
   - [Jetpack Compose](https://developer.android.com/jetpack/compose)
   - [OSMDroid](https://github.com/osmdroid/osmdroid)

## Licença

Este projeto é open source e pode ser usado livremente para fins educacionais e comerciais.

---

**Desenvolvido com ❤️ usando Kotlin e Jetpack Compose**
