package zamudio.ramon.practicaautenticacioinzamudior.presentation.home

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import zamudio.ramon.practicaautenticacioinzamudior.presentation.model.Artist

class HomeViewModel:ViewModel() {
    private var db: FirebaseFirestore = Firebase.firestore
    private val _artists = MutableStateFlow<List<Artist>>(emptyList())
    val artists : StateFlow<List<Artist>> = _artists

    init{
        getArtist()
    }

    private fun getArtist(){
        viewModelScope.launch {
            val result : List<Artist> = withContext(Dispatchers.IO){
                getAllArtist()
            }
            _artists.value =  result }
    }

    suspend fun getAllArtist():List<Artist>{

        return db.collection("artists")
                .get()
                .await()
                .documents
                .map { snapshot -> snapshot.toObject(Artist::class.java) as Artist }

    }

}