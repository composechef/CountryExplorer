package com.composechef.countryexplorer.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.serialization.SerializationException
import java.io.IOException

fun Throwable.toUserMessage(): String {
    return when (this) {
        is RedirectResponseException,
        is ClientRequestException,
        is ServerResponseException -> "Le serveur a répondu avec une erreur."

        is SerializationException -> "Les données reçues ne correspondent pas au format attendu."
        is IOException -> "Impossible de se connecter. Vérifiez votre connexion internet."
        else -> "Une erreur inattendue est survenue."
    }
}