package app.miaw
data class Content(val id:String,val title:String,val category:String,val year:Int,val description:String)
interface ContentRepository { fun all():List<Content>; fun search(query:String):List<Content> = all().filter { it.title.contains(query.trim(),ignoreCase=true) } }
class FakeContentRepository:ContentRepository {
 override fun all()=listOf(Content("1","Orbite violette","Film",2025,"Une pilote cherche une station disparue."),Content("2","Les Toits de Néon","Série",2026,"Des coursiers traversent une ville sans sol."),Content("3","Chat-Samouraï","Animé",2024,"Un félin errant protège un village."))
}