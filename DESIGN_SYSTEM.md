# 🎨 Design System - Serenity

## Visão Geral

O **Serenity** é um aplicativo de bem-estar mental com um design system moderno e intuitivo, focado em proporcionar uma experiência calma e serena aos usuários.

## 🎯 Princípios de Design

### 1. **Serenidade**

- Paleta de cores suaves e tranquilizantes
- Animações fluidas e naturais
- Interface limpa e minimalista

### 2. **Acessibilidade**

- Contraste adequado para leitura
- Tamanhos de fonte apropriados
- Navegação intuitiva

### 3. **Consistência**

- Componentes reutilizáveis
- Padrões visuais uniformes
- Hierarquia clara de informações

## 🎨 Paleta de Cores

### Cores Principais

- **Serenity Primary**: `#4A90E2` - Azul sereno principal
- **Serenity Secondary**: `#7FB069` - Verde sereno secundário
- **Gradient Start**: `#4A90E2` - Início do gradiente
- **Gradient End**: `#7FB069` - Fim do gradiente

### Cores de Emoções

- **Calma**: `#E3F2FD` - Azul claro
- **Ansiedade**: `#FFF3E0` - Laranja suave
- **Medo**: `#F3E5F5` - Roxo suave
- **Raiva**: `#FFEBEE` - Vermelho suave
- **Alegria**: `#E8F5E8` - Verde claro
- **Tristeza**: `#E1F5FE` - Azul claro

### Cores de Estado

- **Sucesso**: `#4CAF50`
- **Aviso**: `#FF9800`
- **Erro**: `#F44336`
- **Informação**: `#2196F3`

## 🧩 Componentes

### 1. **Botões**

- **PrimaryButton**: Botão principal com gradiente e animações
- **SecondaryButton**: Botão secundário com borda
- **IconButton**: Botão com ícone e gradiente circular

### 2. **Campos de Texto**

- **CustomTextField**: Campo de texto com validação e animações
- **SearchTextField**: Campo de busca com ícones

### 3. **Cards**

- **SurfaceCard**: Card básico com sombra e bordas arredondadas
- **ElevatedCard**: Card elevado para destaque
- **GlassCard**: Card com efeito de vidro

### 4. **Emoções**

- **EmotionCard**: Card de emoção com animações de seleção
- **EmotionCardCompact**: Versão compacta do card de emoção

### 5. **Navegação**

- **HorizontalMenu**: Menu horizontal com animações
- **TabMenu**: Menu de abas com indicador

### 6. **Loading**

- **SerenityLoading**: Loading principal com animações
- **PulseLoading**: Loading pulsante
- **ShimmerLoading**: Loading com efeito shimmer

## 🔤 Tipografia

### Hierarquia

- **Display Large**: Títulos principais com gradiente
- **Title Large**: Títulos de seção
- **Title Medium**: Subtítulos
- **Body Large**: Texto principal
- **Body Medium**: Texto secundário
- **Label Small**: Labels e captions

### Pesos

- **Bold**: Para destaque e títulos
- **Medium**: Para texto importante
- **Regular**: Para texto normal

## 📐 Espaçamento

### Sistema de Grid

- **4dp**: Espaçamento mínimo
- **8dp**: Espaçamento pequeno
- **16dp**: Espaçamento médio
- **24dp**: Espaçamento grande
- **32dp**: Espaçamento extra grande

### Padding

- **16dp**: Padding padrão de cards
- **20dp**: Padding de componentes principais
- **24dp**: Padding de seções

## 🎭 Animações

### Transições

- **300ms**: Transições rápidas (cores, opacidade)
- **500ms**: Transições médias (escala, posição)
- **1000ms**: Transições lentas (loading, efeitos especiais)

### Curvas de Animação

- **EaseInOutCubic**: Para transições suaves
- **LinearEasing**: Para animações contínuas

## 🎨 Sombras

### Elevação

- **2dp**: Sombras sutis
- **4dp**: Sombras médias
- **8dp**: Sombras pronunciadas
- **12dp**: Sombras fortes

### Cores de Sombra

- **shadowLight**: `#1A000000` - Sombra clara
- **shadowMedium**: `#33000000` - Sombra média
- **shadowDark**: `#4D000000` - Sombra escura

## 📱 Responsividade

### Breakpoints

- **Mobile**: < 600dp
- **Tablet**: 600dp - 1024dp
- **Desktop**: > 1024dp

### Adaptações

- Tamanhos de fonte escaláveis
- Espaçamento proporcional
- Layout flexível

## 🎯 Estados de Interface

### Estados de Botões

- **Normal**: Cor padrão
- **Hover**: Elevação aumentada
- **Pressed**: Escala reduzida
- **Disabled**: Opacidade reduzida

### Estados de Campos

- **Normal**: Borda padrão
- **Focused**: Borda colorida e sombra
- **Error**: Borda vermelha
- **Success**: Borda verde

## 🔧 Implementação

### Uso dos Componentes

```kotlin
// Botão primário
PrimaryButton(
    text = "Entrar",
    onClick = { /* ação */ },
    isLoading = false
)

// Campo de texto
CustomTextField(
    value = text,
    onValueChange = { text = it },
    label = "Email",
    isPassword = false
)

// Card
SurfaceCard {
    Text("Conteúdo do card")
}
```

### Tema

```kotlin
SerenityTheme {
    // Conteúdo do app
}
```

## 🎨 Logotipo

### Versões

- **SerenityLogo**: Logo completo com texto
- **SerenityLogoCompact**: Logo compacto apenas com ícone

### Ícones

- **SelfImprovement**: Para o logo principal
- **Psychology**: Para o logo compacto

## 📋 Checklist de Implementação

- [x] Paleta de cores definida
- [x] Componentes principais criados
- [x] Animações implementadas
- [x] Tipografia configurada
- [x] Sistema de espaçamento definido
- [x] Sombras e elevações configuradas
- [x] Logotipo criado
- [x] Documentação completa

## 🚀 Próximos Passos

1. **Testes de Usabilidade**

   - Testar com usuários reais
   - Coletar feedback
   - Iterar sobre o design

2. **Otimizações**

   - Performance das animações
   - Acessibilidade
   - Compatibilidade com diferentes dispositivos

3. **Expansão**
   - Novos componentes conforme necessário
   - Temas adicionais
   - Modo escuro aprimorado

---

_Design System criado para o aplicativo Serenity - Bem-estar mental_
