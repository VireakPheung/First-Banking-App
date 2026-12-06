package kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.account

import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.network.ApiService
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.network.RetrofitClient
import kh.com.vireak.developer.basic.portfolioui.util.requireBody
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class AccountRepository(private val api: ApiService = RetrofitClient.api) {
    // Two calls at the same time, then put them together
    // Two calls at the same time, then put them together
    suspend fun getAccountData(): AccountsData{
        val summary = api.getAccountSummary().requireBody()
        val accounts = api.getAccount().requireBody()
        return AccountsData(summary, accounts)
    }
}