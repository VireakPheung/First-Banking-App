package kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kh.com.vireak.developer.basic.portfolioui.util.ApiException
import kh.com.vireak.developer.basic.portfolioui.util.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okio.IOException

class AccountVm (
    private val repository: AccountRepository = AccountRepository()
): ViewModel(){

    private val _state = MutableStateFlow<UiState<AccountsData>>(UiState.Idle)
    val state = _state.asStateFlow()

    fun load(){

        if (_state.value is UiState.Loading) return
            viewModelScope.launch {
                _state.value = UiState.Loading
                _state.value = try {
                    UiState.Success(repository.getAccountData())
                } catch (e: ApiException){
                    if(e.code == 401) UiState.Error("Your session expire, please log in again")
                    else UiState.Error("Server Error (${e.code})")
                } catch (e: IOException){
                    UiState.Error("Cannot reach the server. Is it running?")
                }
            }
    }

}