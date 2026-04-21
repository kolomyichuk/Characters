package com.example.characters.core.result

typealias RootError = Error

sealed interface Result<out D, out E : Error> {
    data class Success<out D>(val data: D) : Result<D, Nothing>
    data class Error<out D, out E : RootError>(val error: E) : Result<D, E>
}
