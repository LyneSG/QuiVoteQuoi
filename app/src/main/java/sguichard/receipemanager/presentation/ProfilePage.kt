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
        val result = scrutinsRepository.getScrutins()
        result.fold(
            onSuccess = { data ->
                data.forEach { scrutin ->
                    Log.v("------------", "--------------------")
                    Log.v("UID", scrutin.uid)
                    Log.v("Titre", scrutin.titre)
                    Log.v("date", scrutin.date)
                    Log.v("numero", scrutin.numero.toString())
                    Log.v("dossier legi", scrutin.dossierLegislatif.toString())
                    Log.v("accepted ?", scrutin.isAccept.toString())
                }
                Log.v("Test Scrutins", data.toString())
            },
            onFailure = {

            }
        )
    }
}