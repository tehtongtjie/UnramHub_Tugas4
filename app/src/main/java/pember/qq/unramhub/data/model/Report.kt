package pember.qq.unramhub.data.model

data class Report(
    val id: Int,
    val title: String,
    val description: String,
    val location: String,
    val date: String,
    val category: String // Tambahkan ini
)