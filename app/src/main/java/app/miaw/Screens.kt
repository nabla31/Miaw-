package app.miaw
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
@Composable fun KeyScreen(storage:SecureStorage,done:()->Unit) {
 var key by remember { mutableStateOf("") }; var visible by remember { mutableStateOf(false) }; var message by remember { mutableStateOf("") }
 Column(Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),Arrangement.spacedBy(12.dp)) {
  Text("Votre clé API",style=MaterialTheme.typography.headlineMedium)
  OutlinedTextField(key,{key=it;message=""},Modifier.fillMaxWidth(),singleLine=true,label={Text("Clé API")},visualTransformation=if(visible) VisualTransformation.None else PasswordVisualTransformation(),trailingIcon={TextButton({visible=!visible}) { Text(if(visible) "Masquer" else "Afficher") }})
  OutlinedButton({message="Test impossible : la documentation de l’API n’est pas encore intégrée."}) { Text("Tester la connexion") }
  Button({runCatching { storage.save(key.trim()) }.onSuccess { done() }.onFailure { message="La clé n’a pas pu être enregistrée. Réessayez." }},enabled=key.isNotBlank()) { Text("Enregistrer") }
  TextButton(done) { Text("Continuer avec des données fictives") }; Text(message,color=MaterialTheme.colorScheme.secondary)
 }
}
@Composable fun MainScreen(repo:ContentRepository,storage:SecureStorage,editKey:()->Unit) {
 var tab by rememberSaveable { mutableIntStateOf(0) }; var query by rememberSaveable { mutableStateOf("") }
 val tabs=listOf("Accueil" to Icons.Default.Home,"Recherche" to Icons.Default.Search,"Téléchargements" to Icons.Default.KeyboardArrowDown,"Profil" to Icons.Default.Person)
 Scaffold(bottomBar={ NavigationBar { tabs.forEachIndexed { i,(label,icon)-> NavigationBarItem(tab==i,{tab=i},{Icon(icon,label)},label={Text(label,maxLines=1,style=MaterialTheme.typography.labelSmall)}) } } }) { padding ->
  Column(Modifier.padding(padding).padding(16.dp).fillMaxSize(),Arrangement.spacedBy(12.dp)) {
   Text(tabs[tab].first,style=MaterialTheme.typography.headlineMedium)
   when(tab) { 0->ContentList(repo.all()); 1->{OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),singleLine=true,label={Text("Titre")});ContentList(repo.search(query))}; 2->Text("Le gestionnaire de téléchargements n’est pas encore disponible."); else->{var saved by remember { mutableStateOf(storage.hasKey()) };Text(if(saved) "Clé API enregistrée" else "Aucune clé API");Button(editKey){Text(if(saved) "Modifier la clé" else "Ajouter une clé")};if(saved) TextButton({storage.delete();saved=false}){Text("Supprimer la clé")} } }
  }
 }
}
@Composable private fun ContentList(items:List<Content>) {
 if(items.isEmpty()) Text("Aucun titre trouvé. Essayez un autre mot.")
 LazyColumn(verticalArrangement=Arrangement.spacedBy(10.dp)) { items(items,key={it.id}) { Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) { Text(it.title,style=MaterialTheme.typography.titleLarge);Text("${it.category}, ${it.year}",color=MaterialTheme.colorScheme.secondary);Text(it.description) } } } }
}