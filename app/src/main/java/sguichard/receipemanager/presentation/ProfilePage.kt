package sguichard.receipemanager.presentation

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import sguichard.receipemanager.repositories.ScrutinsRepository

@Composable
fun ProfilePage(){
    val scrutinsRepository = ScrutinsRepository
    LaunchedEffect(true) {
        val result = scrutinsRepository.getScrutinByUid("VTANR5L17V9856")
        result.fold(
            onSuccess = { data ->
                Log.v("summary", data.scrutinSummary.toString())
                Log.v("resultat", data.resultat.toString())
                Log.v("resultatGroupe", data.resultatParGroupe.toString())
            },
            onFailure = {

            }
        )
    }
}