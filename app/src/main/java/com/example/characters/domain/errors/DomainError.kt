package com.example.characters.domain.errors

import com.example.characters.core.result.Error

sealed interface DomainError: Error {
    enum class Network : DomainError {
        NO_INTERNET,
        TIMEOUT,
        SERVER_ERROR,
        TOO_MANY_REQUESTS,
        UNAUTHORIZED,
        NOT_FOUND,
        FORBIDDEN,
        REQUEST_ENTITY_TOO_LARGE,
        BAD_REQUEST,
        UNKNOWN,
        SERIALIZATION,
    }
}
