package kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.network

import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.account.AccountSummary
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.authapi.auth.request.LoginRequest
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.authapi.auth.request.RegisterRequest
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.authapi.auth.response.AuthResponse
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.home.homemember.homemember.BankAccount
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.home.homemember.homemember.Favorite
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.home.homemember.homemember.Promotion
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.home.homemember.homemember.ScheduledPayment
import kh.com.vireak.developer.basic.portfolioui.feature.welcome_screen.home.homemember.homemember.UserProfile
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @GET("accounts")
    suspend fun getAccount(): Response<List<BankAccount>>

    @GET("accounts/summary")
    suspend fun getAccountSummary(): Response<AccountSummary>

    @GET("users/me")
    suspend fun getMe(): Response<UserProfile>

    @GET("accounts/default")
    suspend fun getDefaultAccount(): Response<BankAccount>

    @GET("scheduled-payments")
    suspend fun getScheduledPayments(): Response<List<ScheduledPayment>>

    @GET("favorites")
    suspend fun getFavorites(): Response<List<Favorite>>

    @GET("promotions")
    suspend fun getPromotions(): Response<List<Promotion>>

}