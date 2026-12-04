package sguichard.receipemanager.datasource.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import sguichard.receipemanager.constant.LEGISLATURE
import sguichard.receipemanager.data.DataGroupeS
import sguichard.receipemanager.data.DataSingleS

interface ScrutinsService {

    @GET("scrutins")
    suspend fun getScrutins(
        @Query("page")page: Int = 1,
        @Query("legislature")legislature: Int = LEGISLATURE
    ): DataGroupeS

    @GET("scrutins/{uid}")
    suspend fun getScrutinByUid(@Path("uid") uid: String) : DataSingleS
}