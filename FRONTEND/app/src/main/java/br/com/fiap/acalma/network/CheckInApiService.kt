package br.com.fiap.mindtek.network

import br.com.fiap.mindtek.model.CheckInRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface CheckInApiService {
    @POST("check-in-avaliacao")
    suspend fun sendCheckIn(@Body request: CheckInRequest)
}

object ApiClient {
    val checkInService: CheckInApiService by lazy {
        val retrofit = HttpClient.createSimpleRetrofitClient(NetworkConfig.getCheckInBaseUrl())
        retrofit.create(CheckInApiService::class.java)
    }
}