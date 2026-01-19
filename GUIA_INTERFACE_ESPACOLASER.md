# Guia da Nova Interface Espaçolaser

## 🎨 Visão Geral

O aplicativo foi completamente redesenhado para replicar a interface do **Espaçolaser**, com navegação inferior, sistema de pontos, banners promocionais e menu com opções de login/cadastro.

## 📱 Estrutura da Interface

### Bottom Navigation Bar (Navegação Inferior)

A navegação principal do aplicativo agora está localizada na parte inferior da tela, com 5 abas:

| Aba | Ícone | Descrição |
|-----|-------|-----------|
| **Home** | 🏠 Casa | Tela principal com banners, serviços e pontos |
| **Indique** | 👥 Pessoas | Sistema de indicação e código de referência |
| **Agenda** | 📅 Calendário | Lista de agendamentos futuros e histórico |
| **Lojas** | 📍 Localização | Mapa e lista de estabelecimentos próximos |
| **Menu** | ☰ Menu | Configurações, perfil e login/cadastro |

## 🏠 Tela Home

### Componentes Principais

#### 1. Top Bar (Barra Superior)
- **Notificações** (sino) - esquerda
- **Logo "espaçolaser"** - centro (azul)
- **Busca** - direita
- **Carrinho** - direita

#### 2. Card de Informações
Dividido em duas seções:

**Próximo Agendamento:**
- Ícone de calendário
- Texto "Próximo agendamento"
- Data e hora (ex: 08/01/2026 10:15)

**Sistema de Pontos:**
- Texto "Você tem"
- Número de pontos (grande, azul)
- Texto "Pontos"

#### 3. Carrossel de Banners Promocionais
- Banner principal com fundo azul escuro (#000033)
- Texto em dourado (#D4AF37)
- Exemplo: "80% OFF em até 12x"
- Indicadores de página (bolinhas) abaixo

#### 4. Toggle Feminino/Masculino
- Botões arredondados conectados
- Azul quando selecionado
- Branco quando não selecionado

#### 5. Grid de Serviços
- Layout em grade 2 colunas
- Cards brancos com sombra
- Ícone do serviço
- Nome do serviço

### Serviços por Perfil

**Feminino:**
- Depilação a Laser
- Limpeza de Pele
- Tratamento Facial
- Massagem
- Drenagem Linfática
- Peeling

**Masculino:**
- Depilação a Laser
- Barba
- Corte de Cabelo
- Tratamento Facial
- Massagem
- Limpeza de Pele

## 👥 Tela Indique

### Componentes

- **Ícone grande** de pessoas (azul)
- **Título** "Indique e Ganhe"
- **Descrição** do programa de indicação
- **Card com código** de indicação
  - Texto "Seu código de indicação:"
  - Código em destaque (ex: BELEZA2026)
  - Botão "Compartilhar Código"

### Funcionalidade
Permite que usuários compartilhem seu código de indicação e ganhem pontos quando amigos agendarem serviços.

## 📅 Tela Agenda

### Componentes

- **Lista de agendamentos** em cards
- Cada card contém:
  - Ícone de calendário (azul)
  - Nome do serviço
  - Data e hora
  - Localização (unidade)
  - Seta para mais detalhes

### Exemplo de Agendamentos
1. Depilação a Laser - 08/01/2026 10:15 - Unidade Paulista
2. Limpeza de Pele - 15/01/2026 14:00 - Unidade Centro
3. Massagem - 22/01/2026 16:30 - Unidade Jardins

## 📍 Tela Lojas

### Componentes

#### 1. Mapa (Metade Superior)
- Mapa interativo com OpenStreetMap
- Marcadores de estabelecimentos
- Marcador de localização do usuário
- Zoom e navegação

#### 2. Lista de Estabelecimentos (Metade Inferior)
- Cards com informações:
  - Ícone de localização (azul)
  - Nome do estabelecimento
  - Endereço
  - Rating com estrelas (dourado)
  - Distância do usuário
  - Seta para mais detalhes

### Estabelecimentos Exemplo
1. **Espaçolaser Paulista**
   - Av. Paulista, 1000
   - ⭐ 4.9 • 2.5 km

2. **Espaçolaser Centro**
   - Rua das Flores, 100
   - ⭐ 4.8 • 1.2 km

## ☰ Tela Menu

### Header (Cabeçalho)
- Fundo azul (#0047BB)
- Ícone de perfil grande (branco)
- Nome do usuário (se logado)
- Email do usuário (se logado)
- Texto "Visitante" (se não logado)

### Opções do Menu

#### Quando NÃO Logado
1. **Fazer Login** - ícone de login
2. **Criar Conta** - ícone de adicionar pessoa
3. *(Divisor)*
4. Meus Dados
5. Histórico de Agendamentos
6. Favoritos
7. Formas de Pagamento
8. Notificações
9. Ajuda e Suporte
10. Sobre o App

#### Quando Logado
1. Meus Dados
2. Histórico de Agendamentos
3. Favoritos
4. Formas de Pagamento
5. Notificações
6. Ajuda e Suporte
7. Sobre o App
8. *(Divisor)*
9. **Sair** (vermelho)

### Rodapé
- Versão do app (ex: Versão 1.0.0)
- Centralizado, cinza claro

## 🎨 Paleta de Cores

### Cores Principais

| Cor | Código Hex | Uso |
|-----|-----------|------|
| **Azul Primário** | #0047BB | Botões, ícones ativos, títulos |
| **Azul Escuro** | #000033 | Banner promocional |
| **Dourado** | #D4AF37 | Destaques, estrelas, texto banner |
| **Cinza Claro** | #F5F5F5 | Background das telas |
| **Branco** | #FFFFFF | Cards, superfícies |
| **Preto** | #000000 | Textos principais |
| **Cinza** | #808080 | Textos secundários |
| **Vermelho** | #FF0000 | Botão "Sair" |

### Aplicação das Cores

**Azul Primário (#0047BB):**
- Logo "espaçolaser"
- Ícones da bottom navigation (quando ativos)
- Botões principais
- Títulos importantes
- Ícones de serviços

**Dourado (#D4AF37):**
- Texto do banner "80% OFF"
- Estrelas de avaliação
- Destaques promocionais

**Cinza Claro (#F5F5F5):**
- Background de todas as telas
- Indicador da bottom navigation

## 📐 Espaçamentos e Tamanhos

### Padding/Margin Padrão
- **Extra pequeno:** 4dp
- **Pequeno:** 8dp
- **Médio:** 12dp
- **Normal:** 16dp
- **Grande:** 24dp
- **Extra grande:** 32dp

### Tamanhos de Fonte
- **Título grande:** 28sp
- **Título médio:** 20sp
- **Título pequeno:** 16sp
- **Corpo:** 14sp
- **Legenda:** 12sp

### Tamanhos de Ícones
- **Pequeno:** 16dp
- **Médio:** 24dp
- **Grande:** 40dp
- **Extra grande:** 80dp

### Elevação de Cards
- **Baixa:** 1dp
- **Média:** 2dp
- **Alta:** 4dp

### Arredondamento
- **Botões:** 20dp
- **Cards:** 12dp
- **Círculos:** 50% (CircleShape)

## 🔄 Fluxo de Navegação

### Fluxo Principal

```
Início → Home (Tab 0)
         ├─→ Indique (Tab 1)
         ├─→ Agenda (Tab 2)
         ├─→ Lojas (Tab 3)
         └─→ Menu (Tab 4)
                ├─→ Fazer Login (se não logado)
                ├─→ Criar Conta (se não logado)
                └─→ Sair (se logado)
```

### Navegação por Tabs
- Usuário pode alternar entre as 5 tabs livremente
- Tab selecionada fica azul
- Tabs não selecionadas ficam cinza
- Indicador visual abaixo da tab ativa

## 💡 Funcionalidades Especiais

### Sistema de Pontos
- Exibido na Home
- Atualizado após cada agendamento
- Pode ser usado para descontos

### Próximo Agendamento
- Card na Home mostra próximo compromisso
- Data e hora formatadas
- Clicável para ver detalhes

### Carrossel de Banners
- Múltiplos banners promocionais
- Indicadores de página (bolinhas)
- Deslizável (swipe)

### Toggle Feminino/Masculino
- Altera serviços exibidos
- Animação suave de transição
- Persiste seleção

### Mapa Interativo
- OpenStreetMap gratuito
- Marcadores de estabelecimentos
- Localização do usuário
- Zoom e navegação

## 📱 Responsividade

### Adaptação de Layout
- Grid de serviços: 2 colunas em portrait
- Mapa e lista: 50/50 em portrait
- Padding ajustado para diferentes tamanhos

### Orientação
- Suporte a portrait (vertical)
- Landscape (horizontal) adapta automaticamente

## 🔐 Sistema de Login/Cadastro

### Localização
- **Apenas no Menu** (Tab 4)
- Não há tela de login inicial
- App abre direto na Home

### Estados

#### Visitante (Não Logado)
- Pode navegar em todas as telas
- Pode ver serviços e estabelecimentos
- Opções "Fazer Login" e "Criar Conta" no menu
- Mostra "Visitante" no header do menu

#### Usuário Logado
- Acesso completo a todas funcionalidades
- Nome e email no header do menu
- Opção "Sair" no menu
- Sistema de pontos ativo

## 🎯 Diferenças da Versão Anterior

### Removido ✂️
- ❌ Tela de login inicial obrigatória
- ❌ Navegação por telas empilhadas
- ❌ Home simples sem informações
- ❌ Ausência de sistema de pontos
- ❌ Sem banners promocionais

### Adicionado ✅
- ✅ Bottom Navigation Bar (5 tabs)
- ✅ Sistema de pontos
- ✅ Card de próximo agendamento
- ✅ Carrossel de banners promocionais
- ✅ Toggle Feminino/Masculino
- ✅ Tela de indicação
- ✅ Menu com login/cadastro
- ✅ Top bar completa
- ✅ Grid de serviços com imagens
- ✅ Mapa integrado na tab Lojas

## 🚀 Como Usar

### Primeira Execução
1. App abre na **Home** (Tab 0)
2. Usuário vê banners promocionais
3. Pode explorar serviços sem login
4. Para agendar, precisa fazer login no **Menu**

### Navegação
1. Toque nas tabs inferiores para alternar
2. Cada tab mantém seu estado
3. Scroll vertical em todas as telas
4. Botões e cards são clicáveis

### Login
1. Vá para tab **Menu** (Tab 4)
2. Toque em "Fazer Login"
3. Após login, nome aparece no header
4. Acesso completo às funcionalidades

## 📝 Notas Técnicas

### Tecnologias
- **Jetpack Compose** - UI moderna
- **Material Design 3** - Design system
- **OpenStreetMap** - Mapas gratuitos
- **Google Play Services** - Localização

### Performance
- Lazy loading em listas
- Cache de mapas
- Imagens otimizadas
- Animações suaves

### Acessibilidade
- Content descriptions em ícones
- Contraste adequado de cores
- Tamanhos de toque adequados (48dp mínimo)
- Suporte a leitores de tela

---

**Interface redesenhada para replicar fielmente o Espaçolaser! 🎨✨**
