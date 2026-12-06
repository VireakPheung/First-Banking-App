package kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.home.homemember.homemember

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.account.AccountRepository
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.network.ApiService
import kh.com.vireak.developer.basic.portfolioui.util.ApiException
import kh.com.vireak.developer.basic.portfolioui.util.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class HomeVM(
    private val repository: HomeRepository = HomeRepository()
): ViewModel(){
    private val _state = MutableStateFlow<UiState<HomeData>>(UiState.Idle)
    val state = _state.asStateFlow()

    fun load(){
        if (_state.value is UiState.Loading) return
        viewModelScope.launch {
            _state.value = UiState.Loading
            _state.value = try{
                UiState.Success(repository.getHomeData())
            }catch (e: ApiException){
                if (e.code == 401) UiState.Error("Your session expired. Please log in again.")
                else UiState.Error("Server error (${e.code})")
            }catch (e: IOException) {
                UiState.Error("Cannot reach the server. Is it running?")
            }
        }
    }
}
