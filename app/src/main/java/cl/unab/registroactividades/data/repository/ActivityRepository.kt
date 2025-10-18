package cl.unab.registroactividades.data.repository

import cl.unab.registroactividades.data.model.Activity
import kotlinx.coroutines.delay
import java.util.concurrent.atomic.AtomicLong

class ActivityRepository {

    private val idGen = AtomicLong(1)
    private val items = mutableListOf<Activity>()

    suspend fun loadAll(): List<Activity> {
        delay(1200) // Simula tiempo de espera de la base de datos
        return items.toList()
    }

    suspend fun add(item: Activity){
        delay(600) // Simula tiempo de escritura
        items.add(item)
    }

    fun nextId(): Long = idGen.getAndIncrement()
}