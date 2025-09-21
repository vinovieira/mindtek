# Configuração do Backend - mindtek

Este documento explica como configurar e integrar o aplicativo mindtek com diferentes backends.

## Estrutura de Configuração

A configuração é centralizada na classe `NetworkConfig`, que persiste URLs em `SharedPreferences` e expõe helpers para desenvolvimento e produção.

### Arquivos de Configuração

- `NetworkConfig.kt` — Configuração centralizada de URLs (auth, check-in, anotações)
- `HttpClient.kt` — Fábricas de `Retrofit` (com e sem adapter `LocalDateTime`)
- `ApiService.kt` — Contrato unificado de alto nível
- `ApiRegisterService.kt` — Interface Retrofit para autenticação
- `CheckInApiService.kt` — Interface Retrofit para check-in
- `UnifiedRepository.kt` — Orquestra e alterna Real/Mock
- `MockApiService.kt` — Implementação mock
- `RealApiService.kt` — Implementação real (auth/check-in), progresso mock e anotações via repositório

## Como Configurar

### 1. Desenvolvimento (Mock/Endpoints de teste)

```kotlin
// Na MainActivity.kt
NetworkConfig.initialize(this)
NetworkConfig.configureForDevelopment()
```

Configura o app para usar as URLs de mock atuais:

- Auth: `https://682d0a324fae18894754b357.mockapi.io/`
- Check-in: `https://682ba466d29df7a95be403b9.mockapi.io/api/v1/`
- Anotações: `https://682ba466d29df7a95be403b9.mockapi.io/api/v1/`

### 2. Produção

```kotlin
NetworkConfig.initialize(this)
NetworkConfig.configureForProduction()
```

Define as URLs padrão de produção:

- Auth: `https://auth.mindtek.com/`
- Check-in: `https://checkin.mindtek.com/`
- Anotações: `https://anotacoes.mindtek.com/`

### 3. Personalizado

```kotlin
NetworkConfig.setAuthBaseUrl("https://seu-backend.com/auth/")
NetworkConfig.setCheckInBaseUrl("https://seu-backend.com/checkin/")
NetworkConfig.setAnotacoesBaseUrl("https://seu-backend.com/anotacoes/")
```

## Integração com Novo Backend

### 1) Implementar `ApiService` (opção A) ou apenas interfaces Retrofit (opção B)

- Opção A: criar uma classe `SeuBackendApiService : ApiService` usando `HttpClient` e suas interfaces Retrofit.
- Opção B: manter `RealApiService` e adicionar suas interfaces Retrofit específicas.

Exemplo (A):

```kotlin
class SeuBackendApiService : ApiService {
    private val retrofit = HttpClient.createRetrofitClient(NetworkConfig.getAuthBaseUrl())
    private val auth = retrofit.create(SeuAuthApi::class.java)
    // ... outros serviços

    override suspend fun loginUser(req: LoginRequest) = auth.login(req)
    // implementar demais métodos
}
```

### 2) Apontar `UnifiedRepository` para sua implementação (se usar A)

```kotlin
class UnifiedRepository {
    private val apiService: ApiService = SeuBackendApiService()
    // ...
}
```

### 3) Definir Interfaces Retrofit

```kotlin
interface ApiRegisterService {
    @POST("login/Register")
    suspend fun registerUser(@Body register: Register): Register
    @POST("login/Login")
    suspend fun loginUser(@Body loginRequest: LoginRequest): LoginResponse
}

interface CheckInApiService {
    @POST("check-in-avaliacao")
    suspend fun sendCheckIn(@Body request: CheckInRequest)
}
```

## Endpoints Esperados

### Autenticação

- `POST login/Register` — Registrar usuário
- `POST login/Login` — Fazer login

### Check-in

- `POST check-in-avaliacao` — Enviar dados de check-in

### Anotações

- `POST anotacoes` — Enviar anotação (em uso hoje via `AnotacaoRepository`)

### Progresso (pendente de API)

- `GET /progress`
- `POST /progress`
- `GET /progress/{startDate}/{endDate}`

## Estrutura de Dados

```kotlin
// LoginRequest
data class LoginRequest(
    val email: String,
    val password: String
)

// LoginResponse (modelo atual)
data class LoginResponse(
    val userId: String,
    val username: String
)

// CheckInRequest
data class CheckInRequest(
    val selectedEmotions: List<String>,
    val trabalho: Int,
    val alertas: Int,
    val relacoes: Int,
    val comunicacao: Int,
    val lideranca: Int
)

// Anotacao
data class Anotacao(
    val mensagem: String,
    val anonimo: Boolean
)
```

## Tratamento de Erros

- Estados de loading nos ViewModels
- Try/catch no envio de check-in no `RealApiService`
- Feedback visual para o usuário

## Testes

1. Configure URLs no `NetworkConfig`
2. Use Postman para validar endpoints
3. Verifique logs de rede no Android Studio
4. Cubra cenários de erro (timeout, 5xx, sem conexão)

## Considerações de Segurança

- HTTPS em produção
- Autenticação adequada (JWT/OAuth)
- Validação de entrada
- Rate limiting quando aplicável
- Certificados SSL válidos
