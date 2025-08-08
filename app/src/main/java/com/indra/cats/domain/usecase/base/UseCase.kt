package com.indra.cats.domain.usecase.base

import kotlinx.coroutines.flow.Flow

abstract class UseCase<in P, out R> {
    abstract operator fun invoke(params: P): Flow<R>
}

abstract class NoParamsUseCase<out R> {
    abstract operator fun invoke(): Flow<R>
}

