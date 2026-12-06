package kh.com.vireak.developer.basic.portfolioui.util

import retrofit2.Response

class ApiException(val code: Int) : Exception("HTTP $code")
// Returns the body, or throws ApiException when the server answered with an error (401, 404, 500...)/
fun <T> Response<T>.requireBody(): T {
    if(!isSuccessful) throw ApiException(code())
    return body() ?: throw ApiException(code())
}


//Retrofit doesn't throw on a 401 by itself. This function
//turns an error response into an exception, so the ViewModel can catch it.