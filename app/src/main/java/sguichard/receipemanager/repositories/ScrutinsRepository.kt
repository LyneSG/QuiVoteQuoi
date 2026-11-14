package sguichard.receipemanager.repositories

import android.util.Log
import sguichard.receipemanager.data.ScrutinSummary
import sguichard.receipemanager.datasource.api.NetworkDataSource

object ScrutinsRepository {

    val networkService = NetworkDataSource.scrutinsService

    suspend fun getScrutins(): Result<List<ScrutinSummary>>{
        try {
            val scrutins = networkService.getScrutins().data.scrutinsList
            return Result.success(scrutins)
        } catch (e: Exception){
            Log.e("getScrutins", e.toString())
            return Result.failure(e)
        }
    }
}