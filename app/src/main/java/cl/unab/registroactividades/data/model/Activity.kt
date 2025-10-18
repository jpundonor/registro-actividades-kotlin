package cl.unab.registroactividades.data.model

data class Activity(
    val id: Long,
    val name: String,
    val date: String,
    val time: String,
    val description: String,
)
