# 💈 Barbershop App - Aplicativo de Agendamento de Beleza

> Aplicativo Android moderno para agendamento de serviços de beleza com funcionalidades similares ao **Uber** e **Espaçolaser**

## 🎯 Visão Geral

Aplicativo completo para agendamento de serviços em barbearias, salões de beleza e espaços de estética, com mapa interativo gratuito, localização em tempo real e navegação integrada.

## ✨ Funcionalidades Principais

### 🗺️ Mapa Gratuito
- **OpenStreetMap** integrado (100% gratuito, sem custos de API)
- Visualização de estabelecimentos próximos
- Marcadores interativos
- Zoom e navegação fluida
- Cache offline de mapas

### 📍 Localização e Navegação
- Localização em tempo real do usuário
- Cálculo automático de distância até estabelecimentos
- Tempo estimado de chegada (ETA)
- Integração com **Google Maps** e **Waze**
- Compartilhamento de localização

### ⭐ Sistema de Avaliações
- Rating de 0 a 5 estrelas
- Contagem de avaliações
- Ordenação por melhor avaliado
- Ordenação por proximidade

### 🎨 Interface Moderna
- **Material Design 3**
- Ícones intuitivos
- Animações suaves
- Design responsivo
- Tema claro/escuro automático

### 📱 Funcionalidades do App
- Login de cliente e proprietário
- Modo visitante (sem cadastro)
- Lista de estabelecimentos por categoria
- Detalhes completos de serviços
- Agendamento de horários
- Pagamento via Pix
- Confirmação de agendamento

## 🚀 Tecnologias

| Tecnologia | Versão | Uso |
|------------|--------|-----|
| **Kotlin** | 1.9+ | Linguagem principal |
| **Jetpack Compose** | 2023.08.00 | Framework de UI |
| **OpenStreetMap** | 6.1.17 | Mapas gratuitos |
| **Google Play Services** | 21.0.1 | Localização GPS |
| **Material Design 3** | Latest | Design system |
| **Navigation Component** | 2.7.4 | Navegação entre telas |

## 📋 Requisitos

- **Android Studio** Arctic Fox ou superior
- **JDK 17** ou superior
- **Android 7.0** (API 24) ou superior
- **Google Play Services** (para localização)
- Conexão com internet

## 🔧 Instalação

### 1. Clone ou Extraia o Projeto
```bash
# Se estiver em um repositório Git
git clone [url-do-repositorio]

# Ou simplesmente extraia o arquivo ZIP
```

### 2. Abra no Android Studio
1. Abra o Android Studio
2. Clique em **File > Open**
3. Selecione a pasta `AgendamentoBeleza`
4. Aguarde a sincronização do Gradle

### 3. Sincronize Dependências
1. Clique em **Sync Now** quando solicitado
2. Aguarde o download das dependências
3. Verifique se não há erros

### 4. Execute o Aplicativo
1. Conecte um dispositivo Android ou inicie um emulador
2. Clique no botão **Run** (▶️) ou pressione **Shift + F10**
3. Aguarde a instalação
4. O app será aberto automaticamente

## 📱 Como Usar

### Primeira Execução
1. O app solicitará permissões de localização - **conceda** para melhor experiência
2. Faça login ou acesse como visitante
3. Escolha o perfil (Masculino/Feminino)
4. Explore estabelecimentos próximos

### Navegação
- **Home**: Mini-mapa e seleção de perfil
- **Lista**: Estabelecimentos ordenados por distância
- **Detalhes**: Serviços, preços e horários
- **Mapa Completo**: Visualização ampliada com todos os estabelecimentos

### Recursos Especiais
- **Navegar**: Abre Google Maps ou Waze para direções
- **Ligar**: Faz ligação direta para o estabelecimento
- **Compartilhar**: Envia localização via WhatsApp/SMS

## 🗂️ Estrutura do Projeto

```
AgendamentoBeleza/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/agendamentobeleza/
│   │       │   ├── MainActivity.kt        # Tela principal e navegação
│   │       │   ├── MapsActivity.kt        # Tela de mapa dedicada
│   │       │   └── Utils.kt               # Utilitários e helpers
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_maps.xml  # Layout do mapa
│   │       │   └── values/
│   │       │       ├── strings.xml        # Textos do app
│   │       │       └── themes.xml         # Temas e cores
│   │       └── AndroidManifest.xml        # Configurações e permissões
│   └── build.gradle                       # Dependências do app
├── build.gradle                           # Configurações do projeto
├── README.md                              # Este arquivo
├── GUIA_INSTALACAO.md                     # Guia detalhado
├── ANALISE_ERROS.md                       # Análise de erros corrigidos
└── VALIDACAO_TESTES.md                    # Testes e validações
```

## 🔑 Permissões

O aplicativo solicita as seguintes permissões:

| Permissão | Uso | Obrigatória? |
|-----------|-----|--------------|
| `ACCESS_FINE_LOCATION` | Localização precisa (GPS) | ✅ Recomendada |
| `ACCESS_COARSE_LOCATION` | Localização aproximada | ✅ Recomendada |
| `INTERNET` | Carregar mapas e dados | ✅ Sim |
| `ACCESS_NETWORK_STATE` | Verificar conexão | ✅ Sim |
| `WRITE_EXTERNAL_STORAGE` | Cache de mapas (Android ≤9) | ⚠️ Opcional |

## 🎨 Personalização

### Adicionar Estabelecimentos

Edite `app/src/main/java/com/example/agendamentobeleza/Utils.kt`:

```kotlin
EstablishmentData(
    id = "5",
    name = "Meu Estabelecimento",
    address = "Rua Exemplo, 123",
    phone = "+5511999999999",
    latitude = -23.5505,
    longitude = -46.6333,
    rating = 4.5f,
    reviewCount = 100,
    priceRange = "$$",
    services = listOf(
        Service("Corte", 50.0, 30),
        Service("Barba", 40.0, 20)
    ),
    openHour = 9,
    closeHour = 18
)
```

### Obter Coordenadas

1. Acesse [Google Maps](https://maps.google.com)
2. Clique com botão direito no local
3. Selecione "O que há aqui?"
4. Copie as coordenadas (latitude, longitude)

### Alterar Cores

Edite `app/src/main/res/values/themes.xml` ou use o [Material Theme Builder](https://m3.material.io/theme-builder).

## 🐛 Solução de Problemas

### Mapa não carrega
- ✅ Verifique conexão com internet
- ✅ Aguarde alguns segundos
- ✅ Tente fazer zoom in/out

### Localização não funciona
- ✅ Conceda permissões de localização
- ✅ Ative GPS no dispositivo
- ✅ No emulador: Extended Controls > Location

### Erro de compilação
1. **File > Invalidate Caches / Restart**
2. **Build > Clean Project**
3. **Build > Rebuild Project**

### Google Play Services não disponível
- Use emulador com Google Play
- Ou instale Google Play Services no dispositivo

## 📚 Documentação Adicional

- [GUIA_INSTALACAO.md](GUIA_INSTALACAO.md) - Guia completo de instalação
- [ANALISE_ERROS.md](ANALISE_ERROS.md) - Erros corrigidos
- [VALIDACAO_TESTES.md](VALIDACAO_TESTES.md) - Testes e validações

## 🔄 Próximas Melhorias

### Backend e Banco de Dados
- [ ] Firebase Firestore para dados em tempo real
- [ ] Firebase Authentication para login seguro
- [ ] Sincronização automática

### Pagamentos
- [ ] Integração com Mercado Pago
- [ ] Integração com PagSeguro
- [ ] Pagamento via cartão

### Comunicação
- [ ] Chat em tempo real
- [ ] Notificações push
- [ ] Confirmação por email/SMS

### Recursos Avançados
- [ ] Rastreamento em tempo real
- [ ] Sistema de fidelidade
- [ ] Cupons de desconto
- [ ] Histórico de agendamentos
- [ ] Avaliações e comentários

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um Pull Request

## 📄 Licença

Este projeto é open source e está disponível sob a [Licença MIT](LICENSE).

## 👨‍💻 Autor

Desenvolvido com ❤️ usando **Kotlin** e **Jetpack Compose**

## 📞 Suporte

Para dúvidas ou problemas:
- Consulte a [documentação](GUIA_INSTALACAO.md)
- Abra uma [issue](../../issues)
- Consulte a [documentação oficial do Android](https://developer.android.com)

---

**⭐ Se este projeto foi útil, considere dar uma estrela no repositório!**
