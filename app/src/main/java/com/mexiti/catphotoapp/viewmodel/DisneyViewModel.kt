package com.mexiti.catphotoapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mexiti.catphotoapp.model.DisneyCharacter
import com.mexiti.catphotoapp.network.DisneyApi
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface DisneyUiState {
    data class Success(val photos: List<DisneyCharacter>) : DisneyUiState
    object Error : DisneyUiState
    object Loading : DisneyUiState
}

class DisneyViewModel: ViewModel() {
    var disneyUiState: DisneyUiState by mutableStateOf(DisneyUiState.Loading)
        private set

    init {
        getDisneyPhotos()
    }

    fun getDisneyPhotos() {
        viewModelScope.launch {
            disneyUiState = DisneyUiState.Loading
            disneyUiState = try {
                val response = DisneyApi.retrofitService.getPhotos()
                val listResult = response.data.take(10)
                DisneyUiState.Success(listResult)
            } catch (e: IOException) {
                DisneyUiState.Error
            } catch (e: Exception) {
                DisneyUiState.Error
            }
        }
    }
}
