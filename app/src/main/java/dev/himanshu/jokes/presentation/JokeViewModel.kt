package dev.himanshu.jokes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.himanshu.jokes.domain.useCases.GetJokeUseCase
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class JokeViewModel @Inject constructor(private val getJokeUseCase: GetJokeUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow<JokeUiState>(JokeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        onIntent(JokeIntent.GetJoke)
    }

    fun onIntent(intent: JokeIntent) {
        when (intent) {
            JokeIntent.GetJoke -> handleAction(JokeAction.GetJoke)
        }
    }

    fun handleAction(action: JokeAction) {
        when (action) {
            JokeAction.GetJoke -> {
                viewModelScope.launch {
                    reduce(JokeResult.Loading)
                    getJokeUseCase()
                        .onSuccess { data-> reduce(JokeResult.Success(data)) }
                        .onFailure { error-> reduce(JokeResult.Error(error.message.toString())) }
                }
            }
        }
    }


    fun reduce(result: JokeResult) {
        when(result){
            is JokeResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
            JokeResult.Loading -> _uiState.update { it.copy(error="", isLoading = true) }
            is JokeResult.Success -> _uiState.update { it.copy(error="", isLoading = false,joke = result.joke) }
        }
    }


}