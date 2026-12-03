package sguichard.receipemanager.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import sguichard.receipemanager.data.Depute
import sguichard.receipemanager.repositories.DeputesRepository

data class DeputesUIState(
    val deputes: List<Depute>,
    val depute: Depute?,
    val isLoading: Boolean,
    val error: String? = null
)

class DeputesViewModel: ViewModel(){
    private val deputesRepository = DeputesRepository

    private val _uiState :MutableStateFlow<DeputesUIState> = MutableStateFlow(DeputesUIState(listOf(), null, true))
    val uiState: StateFlow<DeputesUIState> = _uiState.asStateFlow()



    fun fetchDeputes() {
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(isLoading = true)
            }
            val result = deputesRepository.getDeputes()

            result.fold(
                onSuccess = {data ->
                    _uiState.update { currentState ->
                        currentState.copy(deputes = data, isLoading = false, error = null)
                    }
                },
                onFailure = {error ->
                    _uiState.update { currentState ->
                        currentState.copy( isLoading = false, error = error.localizedMessage)
                    }
                }
            )


        }
    }

    fun fetchDeputeByUid(uid : String) {
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(isLoading = true)
            }
            val result = deputesRepository.getDeputeByUID(uid)

            result.fold(
                onSuccess = {data ->
                    _uiState.update { currentState ->
                        currentState.copy(deputes = listOf(), depute = data, isLoading = false, error = null)
                    }
                },
                onFailure = {error ->
                    _uiState.update { currentState ->
                        currentState.copy(deputes = listOf(), isLoading = false, error = error.localizedMessage)
                    }
                }
            )

        }
    }
}