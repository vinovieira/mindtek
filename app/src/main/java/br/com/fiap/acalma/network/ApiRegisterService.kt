package br.com.fiap.mindtek.network

import android.os.Build
import androidx.annotation.RequiresApi
import br.com.fiap.mindtek.model.LoginRequest
import br.com.fiap.mindtek.model.LoginResponse
import br.com.fiap.mindtek.model.Register
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiRegisterService {
    @POST("login/Register")
    suspend fun registerUser(@Body register: Register): Register
    @POST("login/Login")
    suspend fun loginUser(@Body loginRequest: LoginRequest): LoginResponse
}

@RequiresApi(Build.VERSION_CODES.O)
object RetrofitClient {
    val apiRegisterService: ApiRegisterService by lazy {
        val retrofit = HttpClient.createRetrofitClient(NetworkConfig.getAuthBaseUrl())
        retrofit.create(ApiRegisterService::class.java)
    }
}