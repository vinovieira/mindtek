# Mindtek - App de Bem-estar Mental

Mindtek é um aplicativo Android desenvolvido em Kotlin com Jetpack Compose para ajudar usuários a gerenciar seu bem-estar mental através de check-ins emocionais, exercícios de relaxamento e acompanhamento de progresso. Com um design system moderno e intuitivo, o Mindtek oferece uma experiência calma e serena aos usuários.

## 🎨 Design System Moderno

O aplicativo foi **completamente redesenhado** com um novo design system moderno chamado **Mindtek**, focado em proporcionar uma experiência calma e serena aos usuários.

### ✅ Novidades do Design:

1. **Nova Paleta de Cores**: Tons de azul e verde serenos
2. **Logotipo Redesenhado**: Novo logotipo "Mindtek" com ícones modernos
3. **Componentes Atualizados**: Todos os componentes com design moderno
4. **Animações Fluidas**: Transições suaves e naturais
5. **Tipografia Melhorada**: Hierarquia clara e legível
6. **Sombras e Elevação**: Sistema de sombras consistente
7. **Loading States**: Componentes de loading animados

## 🚀 Refatoração Completa do Backend

O aplicativo foi **completamente refatorado** para remover todas as dependências hardcoded de backend mockado e torná-lo **totalmente configurável** para integração com qualquer backend.

### ✅ O que foi feito:

1. **Configuração Centralizada**: Criada classe `NetworkConfig` para gerenciar todas as URLs de API
2. **Interface Unificada**: Criada interface `ApiService` que unifica todos os serviços
3. **Repositório Unificado**: Criado `UnifiedRepository` que usa a ApiService configurável
4. **Cliente HTTP Unificado**: Criado `HttpClient` para gerenciar conexões Retrofit
5. **ViewModels Atualizados**: Todos os ViewModels agora usam o repositório unificado
6. **Dados Mockados Preservados**: Dados mockados mantidos para desenvolvimento/teste
7. **Documentação Completa**: Criado guia de configuração de backend

### 🔧 Como Configurar:

#### Para Desenvolvimento (APIs Mockadas):

```kotlin
// Na MainActivity.kt
NetworkConfig.initialize(this)
NetworkConfig.configureForDevelopment()
```

#### Para Produção:

```kotlin
// Na MainActivity.kt
NetworkConfig.initialize(this)
NetworkConfig.configureForProduction()
```

#### Para Backend Personalizado:

```kotlin
NetworkConfig.setAuthBaseUrl("https://seu-backend.com/auth/")
NetworkConfig.setCheckInBaseUrl("https://seu-backend.com/checkin/")
NetworkConfig.setAnotacoesBaseUrl("https://seu-backend.com/anotacoes/")
```

## 📱 Funcionalidades

- **Autenticação**: Login e registro de usuários
- **Check-in Emocional**: Avaliação diária de emoções e bem-estar
- **Exercícios**: Técnicas de relaxamento para diferentes emoções
- **Progresso**: Acompanhamento de tendências e histórico
- **Suporte**: Chat de suporte e FAQ
- **Anotações**: Sistema de anotações anônimas

## 🛠️ Tecnologias

- **Kotlin** - Linguagem principal
- **Jetpack Compose** - UI declarativa
- **Retrofit** - Cliente HTTP
- **Room** - Banco de dados local
- **ViewModel & LiveData** - Gerenciamento de estado
- **Navigation Compose** - Navegação
- **Coroutines** - Programação assíncrona

## 🧱 Requisitos de Build

- **minSdk**: 24
- **targetSdk**: 35
- **compileSdk**: 35
- **Kotlin**: 2.0.21
- **Compose BOM**: 2024.09.00

## 📁 Estrutura do Projeto

```
app/src/main/java/br/com/fiap/acalma/
├── components/          # Componentes reutilizáveis
├── features/            # Funcionalidades do app
│   ├── auth/            # Autenticação
│   ├── checkin/         # Check-in emocional
│   ├── exercises/       # Exercícios de relaxamento
│   ├── progress/        # Acompanhamento de progresso
│   └── support/         # Suporte e conteúdos
├── network/             # Integração de rede (Retrofit)
│   ├── ApiService.kt
│   ├── ApiRegisterService.kt
│   ├── CheckInApiService.kt
│   ├── HttpClient.kt
│   ├── NetworkConfig.kt
│   ├── MockApiService.kt
│   └── RealApiService.kt
├── repository/          # Repositórios (ex.: UnifiedRepository, AnotacaoRepository)
├── model/               # Modelos de dados
├── viewmodel/           # ViewModels
└── ui/theme/            # Tema e estilos (cores, tipografia)
```

## 🔄 Arquivos de Configuração de Backend

- `NetworkConfig.kt` - Configuração centralizada de URLs
- `HttpClient.kt` - Criação de clientes Retrofit
- `ApiService.kt` - Contrato unificado para todos os serviços
- `ApiRegisterService.kt` - Endpoints de autenticação (register/login)
- `CheckInApiService.kt` - Endpoints de check-in
- `UnifiedRepository.kt` - Orquestra chamadas e alterna Real/Mock
- `MockApiService.kt` - Implementação mock para desenvolvimento
- `RealApiService.kt` - Implementação real (auth/check-in); progresso mock; anotação via repositório
- `AnotacaoRepository.kt` - Integração temporária de anotações

## 📖 Documentação

- [Design System](DESIGN_SYSTEM.md) - Guia completo do design system Mindtek
- [Guia de Configuração de Backend](BACKEND_CONFIGURATION.md) - Como integrar com novo backend
- [Estrutura de Dados](BACKEND_CONFIGURATION.md#estrutura-de-dados) - Modelos esperados pela API
- [Endpoints](BACKEND_CONFIGURATION.md#endpoints-esperados) - Endpoints necessários

## 🚀 Como Executar

1. Clone o repositório
2. Abra no Android Studio
3. Configure o backend desejado na `MainActivity.kt`
4. Execute o aplicativo

## 🔧 Configuração de Ambiente

### Desenvolvimento

```kotlin
// Usa APIs mockadas para desenvolvimento
NetworkConfig.configureForDevelopment()
```

### Produção

```kotlin
// Usa URLs de produção
NetworkConfig.configureForProduction()
```

### Personalizado

```kotlin
// Configure suas próprias URLs
NetworkConfig.setAuthBaseUrl("https://api.seudominio.com/auth/")
```

## 📊 Status do Projeto

### Design System

- ✅ Nova paleta de cores implementada
- ✅ Logotipo redesenhado
- ✅ Componentes modernizados
- ✅ Animações implementadas
- ✅ Tipografia atualizada
- ✅ Sistema de sombras configurado
- ✅ Loading states criados

### Backend

- ✅ URLs hardcoded removidas
- ✅ Configuração centralizada implementada
- ✅ Interface unificada criada
- ✅ Repositórios refatorados
- ✅ ViewModels atualizados
- ✅ Dados mockados preservados
- ✅ Documentação criada
- ✅ Tratamento de erros melhorado
- ⏳ Progresso: endpoints pendentes (dados mockados em tempo de execução)
- ⏳ Anotações: integração via `AnotacaoRepository` até migração para API

## 🤝 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature
3. Commit suas mudanças
4. Push para a branch
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Caso o arquivo `LICENSE` ainda não esteja no repositório, a licença padrão MIT deve ser adicionada.

## 📞 Suporte

Para dúvidas sobre a configuração do backend, consulte o [Guia de Configuração](BACKEND_CONFIGURATION.md).
