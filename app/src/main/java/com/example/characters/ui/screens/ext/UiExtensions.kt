package com.example.characters.ui.screens.ext

import com.example.characters.R
import com.example.characters.core.resource.ResourceProvider
import com.example.characters.domain.errors.DomainError

fun DomainError.Network.toUiMessage(resourceProvider: ResourceProvider): String {
    return when (this) {
        DomainError.Network.NO_INTERNET -> resourceProvider.getString(R.string.no_internet_connection)
        DomainError.Network.TIMEOUT -> resourceProvider.getString(R.string.request_timed_out)
        DomainError.Network.SERVER_ERROR -> resourceProvider.getString(R.string.server_error)
        DomainError.Network.TOO_MANY_REQUESTS -> resourceProvider.getString(R.string.too_many_requests)
        DomainError.Network.UNAUTHORIZED -> resourceProvider.getString(R.string.unauthorized_access)
        DomainError.Network.NOT_FOUND -> resourceProvider.getString(R.string.requested_resource_not_found)
        DomainError.Network.FORBIDDEN -> resourceProvider.getString(R.string.access_forbidden)
        DomainError.Network.REQUEST_ENTITY_TOO_LARGE -> resourceProvider.getString(R.string.the_request_is_too_large)
        DomainError.Network.BAD_REQUEST -> resourceProvider.getString(R.string.bad_request)
        DomainError.Network.UNKNOWN -> resourceProvider.getString(R.string.unknown_error)
        DomainError.Network.SERIALIZATION -> resourceProvider.getString(R.string.serialization_error)
    }
}
