package sguichard.receipemanager.repositories

import android.util.Log
import sguichard.receipemanager.data.ScrutinDetail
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

    suspend fun getScrutinByUid(uid: String): Result<ScrutinDetail>{
        try {
            val scrutin = networkService.getScrutinByUid(uid).data
            return Result.success(scrutin)
        } catch (e: Exception){
            Log.e("getScrutinByUid", e.toString())
            return Result.failure(e)
        }
    }
}