package br.com.fiap.mindtek.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fiap.mindtek.features.progress.model.ProgressState
import br.com.fiap.mindtek.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProgressViewModel : ViewModel() {
    private val repository = ProgressRepository()
    
    private val _progressState = MutableStateFlow<ProgressState?>(null)
    val progressState: StateFlow<ProgressState?> = _progressState
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    
    init {
        loadProgressData()
    }
    
    fun loadProgressData() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                repository.getProgressData().collect { progressData ->
                    _progressState.value = progressData
                }
            } catch (e: Exception) {
                _error.value = "Erro ao carregar dados de progresso: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun loadProgressDataByPeriod(startDate: String, endDate: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                val progressData = repository.getProgressDataByPeriod(startDate, endDate)
                _progressState.value = progressData
            } catch (e: Exception) {
                _error.value = "Erro ao carregar dados de progresso: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun saveProgressData(progressData: ProgressState) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                val success = repository.saveProgressData(progressData)
                if (success) {
                    // Recarregar dados após salvar
                    loadProgressData()
                } else {
                    _error.value = "Erro ao salvar dados de progresso"
                }
            } catch (e: Exception) {
                _error.value = "Erro ao salvar dados de progresso: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}
