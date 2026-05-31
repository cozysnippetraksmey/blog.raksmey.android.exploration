//package blog.raksmey.exploration
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
//import androidx.compose.material3.LoadingIndicator
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.pulltorefresh.PullToRefreshBox
//import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//
//@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
//@Composable
//fun PullToRefreshScreen() {
//    var isRefreshing by remember { mutableStateOf(false) }
//    val pullState = rememberPullToRefreshState()
//    val coroutineScope = rememberCoroutineScope()
//
//    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//        PullToRefreshBox(
//            isRefreshing = isRefreshing,
//            state = pullState,
//            onRefresh = {
//                coroutineScope.launch {
//                    isRefreshing = true
//                    delay(3000)
//                    isRefreshing = false
//                }
//            },
//            indicator = {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(top = 16.dp),
//                    contentAlignment = Alignment.Center
//                ) {
//                    if (isRefreshing) {
//                        LoadingIndicator(color = Color(0xFF8E44AD))
//                    } else {
//                        LoadingIndicator(
//                            progress = { pullState.distanceFraction.coerceIn(0f, 1f) },
//                            color = Color(0xFF8E44AD)
//                        )
//                    }
//                }
//            },
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//        ) {
//            LazyColumn(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .background(Color(0xFFF5F5F5))
//            ) {
//                item {
//                    Text(
//                        text = "Your Feed Updates",
//                        style = MaterialTheme.typography.headlineMedium,
//                        fontWeight = FontWeight.Bold,
//                        modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 16.dp),
//                        color = Color.Black
//                    )
//                }
//
//                items(10) { index ->
//                    StackedNewsCard(
//                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
//                        topics = listOf("Android", "Compose", "UI-Design")
//                    )
//                }
//            }
//        }
//    }
//}