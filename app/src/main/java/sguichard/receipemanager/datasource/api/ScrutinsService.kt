package sguichard.receipemanager.datasource.api

import retrofit2.http.GET
import sguichard.receipemanager.data.DataGroupeS

interface ScrutinsService {

    @GET("scrutins")
    suspend fun getScrutins(): DataGroupeS
}