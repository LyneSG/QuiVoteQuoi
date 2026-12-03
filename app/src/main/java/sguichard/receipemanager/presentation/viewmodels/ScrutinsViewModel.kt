package sguichard.receipemanager.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import sguichard.receipemanager.data.ScrutinDetail
import sguichard.receipemanager.data.ScrutinSummary
import sguichard.receipemanager.repositories.ScrutinsRepository

data class ScrutinsUIState(
    val scrutins: List<ScrutinSummary>,
    val scrutin: ScrutinDetail?,
    val isLoading: Boolean,
    val error: String? = null
)

class ScrutinsViewModel: ViewModel(){

    private val scrutinsRepository = ScrutinsRepository

    private val _uiState : MutableStateFlow<ScrutinsUIState> = MutableStateFlow(ScrutinsUIState(listOf(), null, true))
    val uiState: StateFlow<ScrutinsUIState> = _uiState.asStateFlow()

    fun fetchScrutins(){
        viewModelScope.launch {
            _uiState.update { currenState ->
                currenState.copy(isLoading = true)
            }
            val result = scrutinsRepository.getScrutins()

            result.fold(
                onSuccess = {data ->
                    _uiState.update { currentState ->
                        currentState.copy(scrutins = data, isLoading = false, error = null)
                    }
                },
                onFailure = {error ->
                    _uiState.update { currentState ->
                        currentState.copy(isLoading = false, error = error.localizedMessage)
                    }
                },
            )
        }
    }

    fun fetchScrutinByUid(uid: String){
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(isLoading = true)
            }
            val result = scrutinsRepository.getScrutinByUid(uid)

            result.fold(
                onSuccess = {data ->
                    _uiState.update { currentState ->
                        currentState.copy(scrutins = listOf(), scrutin = data, isLoading = false, error = null)
                    }
                },
                onFailure = {error ->
                    _uiState.update { currentState ->
                        currentState.copy(scrutins = listOf(), isLoading = false, error = error.localizedMessage)
                    }
                }
            )

        }
    }
}