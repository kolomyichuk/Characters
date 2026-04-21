package com.example.characters.data.network.mappers

import com.example.characters.domain.errors.DomainError
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException

fun Throwable.toNetworkError(): DomainError.Network = when (this) {
    is CancellationException -> throw this
    is UnknownHostException -> DomainError.Network.NO_INTERNET
    is SocketTimeoutException -> DomainError.Network.TIMEOUT
    is HttpException -> when(this.code()){
        400 -> DomainError.Network.BAD_REQUEST
        401 -> DomainError.Network.UNAUTHORIZED
        403 -> DomainError.Network.FORBIDDEN
        404 -> DomainError.Network.NOT_FOUND
        408 -> DomainError.Network.TIMEOUT
        413 -> DomainError.Network.REQUEST_ENTITY_TOO_LARGE
        429 -> DomainError.Network.TOO_MANY_REQUESTS
        in 500..599 -> DomainError.Network.SERVER_ERROR
        else -> DomainError.Network.UNKNOWN
    }
    is IOException -> DomainError.Network.NO_INTERNET
    is SerializationException -> DomainError.Network.SERIALIZATION
    else -> DomainError.Network.UNKNOWN
}
