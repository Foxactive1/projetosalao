1| package dev.codepolix.salongeneric
2| 
3| import android.os.Bundle
4| import androidx.activity.ComponentActivity
5| import androidx.activity.compose.setContent
6| import androidx.compose.foundation.*
7| import androidx.compose.foundation.layout.*
8| import androidx.compose.foundation.lazy.LazyColumn
9| import androidx.compose.foundation.lazy.items
10| import androidx.compose.foundation.shape.RoundedCornerShape
11| import androidx.compose.material.icons.Icons
12| import androidx.compose.material.icons.filled.*
13| import androidx.compose.material3.*
14| import androidx.compose.runtime.*
15| import androidx.compose.ui.Alignment
16| import androidx.compose.ui.Modifier
17| import androidx.compose.ui.graphics.Color
18| import androidx.compose.ui.text.font.FontWeight
19| import androidx.compose.ui.unit.dp
20| import androidx.compose.ui.unit.sp
21| 
22| private val Navy = Color(0xFF101B35)
23| private val Blue = Color(0xFF2563EB)
24| private val Surface = Color(0xFFF4F7FC)
25| private val Ink = Color(0xFF17233A)
26| 
27| private data class Item(val name: String, val detail: String, val price: String)
28| private val products = listOf(
29|     Item("Kit Hidratação", "Tratamento capilar", "R$ 75,90"),
30|     Item("Shampoo Profissional", "Cuidados diários", "R$ 49,90"),
31|     Item("Máscara Nutritiva", "Tratamento intensivo", "R$ 64,90")
32| )
33| private val services = listOf(
34|     Item("Corte e finalização", "Duração estimada: 60 min", "R$ 80,00"),
35|     Item("Escova", "Duração estimada: 45 min", "R$ 55,00"),
36|     Item("Hidratação", "Duração estimada: 50 min", "R$ 70,00")
37| )
38| 
39| class MainActivity : ComponentActivity() {
40|     override fun onCreate(savedInstanceState: Bundle?) {
41|         super.onCreate(savedInstanceState)
42|         setContent { InnovaSalonApp() }
43|     }
44| }
45| 
46| @Composable
47| private fun InnovaSalonApp() {
48|     var selected by remember { mutableIntStateOf(0) }
49|     var dark by remember { mutableStateOf(false) }
50|     val bg = if (dark) Color(0xFF0C1425) else Surface
51|     val foreground = if (dark) Color.White else Ink
52|     MaterialTheme(colorScheme = if (dark) darkColorScheme(primary = Color(0xFF83B2FF)) else lightColorScheme(primary = Blue)) {
53|         Scaffold(
54|             containerColor = bg,
55|             topBar = {
56|                 Surface(color = Navy) {
57|                     Row(
58|                         Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
59|                         verticalAlignment = Alignment.CenterVertically
60|                     ) {
61|                         Column(Modifier.weight(1f)) {
62|                             Text("InNovaIdeia®", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
63|                             Text("SALON  •  Gestão & Beleza", color = Color(0xFFBFD2F9), fontSize = 12.sp)
64|                         }
65|                         IconButton(onClick = { dark = !dark }) {
66|                             Icon(if (dark) Icons.Default.LightMode else Icons.Default.DarkMode, "Alternar tema", tint = Color.White)
67|                         }
68|                     }
69|                 }
70|             },
71|             bottomBar = {
72|                 NavigationBar(containerColor = if (dark) Navy else Color.White) {
73|                     listOf(Triple("Início", Icons.Default.Home, 0), Triple("Produtos", Icons.Default.ShoppingBag, 1), Triple("Serviços", Icons.Default.Event, 2), Triple("Perfil", Icons.Default.Person, 3)).forEachIndexed { index, (label, icon, destination) ->
74|                         NavigationBarItem(
75|                             selected = selected == index,
76|                             onClick = { selected = index },
77|                             icon = { Icon(icon, contentDescription = label) },
78|                             label = { Text(label) }
79|                         )
80|                     }
81|                 }
82|             }
83|         ) { padding ->
84|             LazyColumn(
85|                 Modifier.fillMaxSize().padding(padding),
86|                 contentPadding = PaddingValues(20.dp),
87|                 verticalArrangement = Arrangement.spacedBy(14.dp)
88|             ) {
89|                 item {
90|                     Text(
91|                         when (selected) { 0 -> "Bem-vindo ao salão"; 1 -> "Nossos produtos"; 2 -> "Serviços disponíveis"; else -> "Meu perfil" },
92|                         color = foreground, fontSize = 25.sp, fontWeight = FontWeight.Bold
93|                     )
94|                 }
95|                 when (selected) {
96|                     0 -> {
97|                         item { InfoCard("Seu espaço de beleza", "Conheça nossos serviços e produtos em uma experiência simples e moderna.", dark) }
98|                         item { Text("Destaques", color = foreground, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
99|                         items(services.take(2)) { ProductCard(it, dark) }
100|                         item { Button(onClick = { selected = 2 }, modifier = Modifier.fillMaxWidth()) { Text("Explorar serviços") } }
101|                     }
102|                     1 -> items(products) { ProductCard(it, dark) }
103|                     2 -> items(services) { ProductCard(it, dark) }
104|                     else -> {
105|                         item { InfoCard("Área do cliente", "Em breve: autenticação, histórico e agendamentos integrados à API.", dark) }
106|                         item { InfoCard("InNovaIdeia®", "Tecnologia e inovação para transformar negócios.", dark) }
107|                     }
108|                 }
109|                 item { Text("© InNovaIdeia® • Interface demonstrativa", color = if (dark) Color.LightGray else Color.Gray, fontSize = 11.sp) }
110|             }
111|         }
112|     }
113| }
114| 
115| @Composable
116| private fun InfoCard(title: String, description: String, dark: Boolean) {
117|     Card(colors = CardDefaults.cardColors(containerColor = if (dark) Navy else Color.White), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
118|         Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
119|             Text(title, fontSize = 19.sp, fontWeight = FontWeight.Bold)
120|             Text(description, fontSize = 14.sp)
121|         }
122|     }
123| }
124| 
125| @Composable
126| private fun ProductCard(item: Item, dark: Boolean) {
127|     Card(colors = CardDefaults.cardColors(containerColor = if (dark) Navy else Color.White), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
128|         Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
129|             Icon(Icons.Default.Face, contentDescription = null, tint = if (dark) Color(0xFF83B2FF) else Blue, modifier = Modifier.size(36.dp))
130|             Spacer(Modifier.width(14.dp))
131|             Column(Modifier.weight(1f)) {
132|                 Text(item.name, fontWeight = FontWeight.Bold)
133|                 Text(item.detail, fontSize = 12.sp)
134|                 Spacer(Modifier.height(6.dp))
135|                 Text(item.price, color = if (dark) Color(0xFF83B2FF) else Blue, fontWeight = FontWeight.Bold)
136|             }
137|         }
138|     }
139| }
140| 