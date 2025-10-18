package cl.unab.registroactividades.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.unab.registroactividades.data.model.Activity
import cl.unab.registroactividades.data.repository.ActivityRepository
import kotlinx.coroutines.launch

class ActivityViewModel(
    private val repository: ActivityRepository = ActivityRepository()
): ViewModel() {

    private val _activities = MutableLiveData<List<Activity>>(emptyList())
    val activities: LiveData<List<Activity>> = _activities

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    fun loadActivities() {
        _loading.value = true
        viewModelScope.launch {
            // Se simula carga desde servidos o base de datos
            val list = repository.loadAll()
            _activities.postValue(list)
            _loading.postValue(false)
        }
    }

    fun addActivity(name: String, date: String, time: String, description: String) {
        viewModelScope.launch {
            _loading.value = true
            val item = Activity(
                id = repository.nextId(),
                name = name,
                date = date,
                time = time,
                description = description
            )
            repository.add(item)
            // resfrescar lista
            val updated = repository.loadAll()
            _activities.postValue(updated)
            _loading.postValue(false)

        }
    }

}