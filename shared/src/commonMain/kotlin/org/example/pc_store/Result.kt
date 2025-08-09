package org.example.pc_store

typealias RootError = Error

sealed class Result<out T, out E : RootError> {
    data class Success<out T>(val data: T) : Result<T, Nothing>()
    data class Failure<out E : RootError>(val error: E) : Result<Nothing, E>()
}

inline fun <T, R, E : RootError> Result<T, E>.map(transform: (T) -> R): Result<R, E> {
    return when (this) {
        is Result.Success -> Result.Success(transform(data))
        is Result.Failure -> Result.Failure(error)
    }
}

inline fun <T, E : RootError> Result<T, E>.onSucess(action: (T) -> Unit): Result<T, E> {
    return when (this) {
        is Result.Success<T> -> {
            action(this.data)
            this
        }

        is Result.Failure -> this
    }
}

inline fun <T, E : RootError> Result<T, E>.onError(action: (E) -> Unit): Result<T, E> {
    return when (this) {
        is Result.Success -> this
        is Result.Failure -> {
            action(this.error)
            this
        }
    }
}

typealias EmptyResult<E> = Result<Unit, E>