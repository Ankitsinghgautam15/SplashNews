package com.example.splashnews.domain

import kotlinx.coroutines.flow.Flow

interface LocalUsermanager{

    suspend fun saveAppEntry()

    fun getAppEntry(): Flow<Boolean>

}
