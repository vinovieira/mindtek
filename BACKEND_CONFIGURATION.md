# Configuração do Backend - mindtek

Este documento explica como configurar e integrar o aplicativo mindtek com diferentes backends.

## Estrutura de Configuração

O aplicativo foi refatorado para ser totalmente configurável, removendo todas as dependências hardcoded de URLs mockadas. A configuração é centralizada na classe `NetworkConfig`.

### Arquivos de Configuração

- `NetworkConfig.kt` - Configuração centralizada de URLs
- `HttpClient.kt` - Cliente HTTP unificado
- `ApiService.kt` - Interface unificada para todos os serviços
- `UnifiedRepository.kt` - Repositório unificado que usa a ApiService

## Como Configurar

### 1. Configuração de Desenvolvimento (Mock APIs)

```kotlin
// Na MainActivity.kt
NetworkConfig.initialize(this)
NetworkConfig.configureForDevelopment()
```

Isso configura o app para usar as APIs mockadas atuais:

- Auth: `https://682d0a324fae18894754b357.mockapi.io/`
- Check-in: `https://682ba466d29df7a95be403b9.mockapi.io/api/v1/`
- Anotações: `https://682ba466d29df7a95be403b9.mockapi.io/api/v1/`

### 2. Configuração de Produção

```kotlin
// Na MainActivity.kt
NetworkConfig.initialize(this)
NetworkConfig.configureForProduction()
```

Isso configura o app para usar URLs de produção:

- Auth: `https://auth.mindtek.com/`
- Check-in: `https://checkin.mindtek.com/`
- Anotações: `https://anotacoes.mindtek.com/`

### 3. Configuração Personalizada

```kotlin
// Configurar URLs específicas
NetworkConfig.setAuthBaseUrl("https://seu-backend.com/auth/")
NetworkConfig.setCheckInBaseUrl("https://seu-backend.com/checkin/")
NetworkConfig.setAnotacoesBaseUrl("https://seu-backend.com/anotacoes/")
```

## Integração com Novo Backend

### 1. Implementar a Interface ApiService

Crie uma nova implementação da `ApiService` para seu backend:

```kotlin
class SeuBackendApiService : ApiService {
    private val retrofit = HttpClient.createRetrofitClient(NetworkConfig.getAuthBaseUrl())
    private val apiService = retrofit.create(SeuApiInterface::class.java)

    override suspend fun loginUser(loginRequest: LoginRequest): LoginResponse {
        return apiService.login(loginRequest)
    }

    // Implementar outros métodos...
}
```

### 2. Atualizar o UnifiedRepository

Modifique o `UnifiedRepository` para usar sua implementação:

```kotlin
class UnifiedRepository {
    private val apiService: ApiService = SeuBackendApiService()
    // ... resto do código
}
```

### 3. Definir Interfaces de API

Crie interfaces Retrofit para seu backend:

```kotlin
interface SeuApiInterface {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("checkin")
    suspend fun sendCheckIn(@Body request: CheckInRequest): Boolean

    // ... outras interfaces
}
```

## Endpoints Esperados

### Autenticação

- `POST /login/Register` - Registrar usuário
- `POST /login/Login` - Fazer login

### Check-in

- `POST /check-in-avaliacao` - Enviar dados de check-in

### Anotações

- `POST /anotacoes` - Enviar anotação

### Progresso (Futuro)

- `GET /progress` - Obter dados de progresso
- `POST /progress` - Salvar dados de progresso
- `GET /progress/{startDate}/{endDate}` - Obter progresso por período

## Estrutura de Dados

### LoginRequest

```kotlin
data class LoginRequest(
    val email: String,
    val password: String
)
```

### LoginResponse

```kotlin
data class LoginResponse(
    val token: String,
    val user: Login
)
```

### CheckInRequest

```kotlin
data class CheckInRequest(
    val selectedEmotions: List<String>,
    val trabalho: Int,
    val alertas: Int,
    val relacoes: Int,
    val comunicacao: Int,
    val lideranca: Int
)
```

### Anotacao

```kotlin
data class Anotacao(
    val mensagem: String,
    val anonimo: Boolean
)
```

## Migração de Dados Mockados

Os dados mockados foram mantidos em:

- `ProgressMock.kt` - Dados de progresso mockados
- `MockApiService.kt` - Implementação mock da ApiService

Para migrar para um backend real:

1. Implemente a `ApiService` para seu backend
2. Atualize o `UnifiedRepository` para usar sua implementação
3. Configure as URLs corretas no `NetworkConfig`
4. Teste cada funcionalidade

## Tratamento de Erros

O aplicativo inclui tratamento de erros robusto:

- Estados de loading nos ViewModels
- Tratamento de exceções de rede
- Feedback visual para o usuário
- Retry automático em alguns casos

## Testes

Para testar a integração:

1. Configure URLs de teste no `NetworkConfig`
2. Use ferramentas como Postman para testar endpoints
3. Verifique logs de rede no Android Studio
4. Teste cenários de erro (sem conexão, servidor indisponível, etc.)

## Considerações de Segurança

- URLs de produção devem usar HTTPS
- Implemente autenticação adequada (JWT, OAuth, etc.)
- Valide dados de entrada
- Implemente rate limiting se necessário
- Use certificados SSL válidos
