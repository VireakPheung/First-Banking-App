package kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.home.homemember.homemember

import androidx.lifecycle.ViewModel
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.network.ApiService
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.network.RetrofitClient
import kh.com.vireak.developer.basic.portfolioui.navigation.ComponentModel
import kh.com.vireak.developer.basic.portfolioui.navigation.NavigationKey
import kh.com.vireak.developer.basic.portfolioui.util.requireBody
import kotlinx.coroutines.delay

class HomeRepository(
    private val api: ApiService = RetrofitClient.api
){
    suspend fun getHomeData(): HomeData{
        val user = api.getMe().requireBody()
        val accounts = api.getAccount().requireBody()

        // 404 here only means "this user has no accounts yet", so it is not an error
        val defaultResponse = api.getDefaultAccount()
        val defaultAccount = if (defaultResponse.code() == 404) null else defaultResponse.requireBody()

        val schedule = api.getScheduledPayments().requireBody()
        val favorites = api.getFavorites().requireBody()
        val promotions = api.getPromotions().requireBody()

        return HomeData(
            user = user,
            defaultAccount = defaultAccount,
            accounts = accounts,
            schedule = schedule,
            favorites = favorites,
            promotions = promotions,
        )
    }
}