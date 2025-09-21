package br.com.fiap.mindtek.network

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

object NetworkConfig {
    private const val PREFS_NAME = "network_config"
    private const val KEY_BASE_URL = "base_url"
    private const val KEY_AUTH_BASE_URL = "auth_base_url"
    private const val KEY_CHECKIN_BASE_URL = "checkin_base_url"
    private const val KEY_ANOTACOES_BASE_URL = "anotacoes_base_url"
    
    // URLs padrão (podem ser alteradas via configuração)
    private const val DEFAULT_BASE_URL = "https://api.mindtek.com/"
    private const val DEFAULT_AUTH_BASE_URL = "https://auth.mindtek.com/"
    private const val DEFAULT_CHECKIN_BASE_URL = "https://checkin.mindtek.com/"
    private const val DEFAULT_ANOTACOES_BASE_URL = "https://anotacoes.mindtek.com/"
    
    private lateinit var prefs: SharedPreferences
    
    fun initialize(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
    
    fun getBaseUrl(): String {
        return prefs.getString(KEY_BASE_URL, DEFAULT_BASE_URL) ?: DEFAULT_BASE_URL
    }
    
    fun getAuthBaseUrl(): String {
        return prefs.getString(KEY_AUTH_BASE_URL, DEFAULT_AUTH_BASE_URL) ?: DEFAULT_AUTH_BASE_URL
    }
    
    fun getCheckInBaseUrl(): String {
        return prefs.getString(KEY_CHECKIN_BASE_URL, DEFAULT_CHECKIN_BASE_URL) ?: DEFAULT_CHECKIN_BASE_URL
    }
    
    fun getAnotacoesBaseUrl(): String {
        return prefs.getString(KEY_ANOTACOES_BASE_URL, DEFAULT_ANOTACOES_BASE_URL) ?: DEFAULT_ANOTACOES_BASE_URL
    }
    
    fun setBaseUrl(url: String) {
        prefs.edit { putString(KEY_BASE_URL, url) }
    }
    
    fun setAuthBaseUrl(url: String) {
        prefs.edit { putString(KEY_AUTH_BASE_URL, url) }
    }
    
    fun setCheckInBaseUrl(url: String) {
        prefs.edit { putString(KEY_CHECKIN_BASE_URL, url) }
    }
    
    fun setAnotacoesBaseUrl(url: String) {
        prefs.edit { putString(KEY_ANOTACOES_BASE_URL, url) }
    }
    
    // Método para configurar URLs de desenvolvimento/teste
    fun configureForDevelopment() {
        setAuthBaseUrl("https://682d0a324fae18894754b357.mockapi.io/")
        setCheckInBaseUrl("https://682ba466d29df7a95be403b9.mockapi.io/api/v1/")
        setAnotacoesBaseUrl("https://682ba466d29df7a95be403b9.mockapi.io/api/v1/")
    }
    
    // Método para configurar URLs de produção
    fun configureForProduction() {
        setAuthBaseUrl(DEFAULT_AUTH_BASE_URL)
        setCheckInBaseUrl(DEFAULT_CHECKIN_BASE_URL)
        setAnotacoesBaseUrl(DEFAULT_ANOTACOES_BASE_URL)
    }
}
