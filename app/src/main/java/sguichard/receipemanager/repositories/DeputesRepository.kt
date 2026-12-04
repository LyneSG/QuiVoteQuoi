package sguichard.receipemanager.repositories

import android.util.Log
import sguichard.receipemanager.data.Depute
import sguichard.receipemanager.data.ScrutinSummary
import sguichard.receipemanager.datasource.api.NetworkDataSource

object DeputesRepository {

    val networkService = NetworkDataSource.deputesService

    suspend fun getDeputes(): Result<List<Depute>>{
        try {
            var data = DeputesRepository.networkService.getDeputes().data
            var pagination = data.pagination
            val deputesList: MutableList<Depute> = data.deputesList.toMutableList()

            while (pagination.nextPage != null){
                data = DeputesRepository.networkService.getDeputes(pagination.nextPage).data
                pagination = data.pagination
                deputesList.addAll(data.deputesList)
            }
            deputesList.sortWith (
                compareBy<Depute>( { it.groupeAbbr },{ it.nom }, { it.prenom })
            )
            return Result.success(deputesList)
        } catch (e: Exception){
            Log.e("getDeputes", e.toString())
            return Result.failure(e)
        }
    }

    suspend fun getDeputeByUID(uid: String): Result<Depute>{
        try {
            val depute = networkService.getDeputeByUID(uid).data.depute
            return Result.success(depute)
        } catch(e: Exception){
            Log.e("getDeputeByUID", e.toString())
            return Result.failure(e)
        }
    }
}