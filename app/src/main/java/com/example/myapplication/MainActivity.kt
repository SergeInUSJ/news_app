package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

// --- CHANGE ITEM STRUCTURE HERE ---
data class NewsItem(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val iconColor: Color = Color(0xFF4CAF50) // Default Green
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        Text(
                            text = "News",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .padding(top = 48.dp, bottom = 16.dp)
                        )
                    }
                ) { innerPadding ->
                    // --- CHANGE NEWS CONTENT (Title, Body, Icon) HERE ---
                    val myNewsList = listOf(
                        NewsItem(
                            title = "Google's New AI",
                            description = "Google announces a breakthrough in AI technology.",
                            icon = Icons.Default.AutoAwesome
                        ),
                        NewsItem(
                            title = "Android 15 Features",
                            description = "Discover the most exciting new features coming soon.",
                            icon = Icons.Default.Android
                        ),
                        NewsItem(
                            title = "Tech Market Trends",
                            description = "Analysts predict a significant shift in the market.",
                            icon = Icons.Default.TrendingUp
                        ),
                        NewsItem(
                            title = "Cybersecurity Alert",
                            description = "New security measures are being implemented.",
                            icon = Icons.Default.Security
                        ),
                        NewsItem(
                            title = "SpaceX Mission",
                            description = "The latest mission successfully landed today.",
                            icon = Icons.Default.RocketLaunch
                        )
                    )

                    NewsList(
                        modifier = Modifier.padding(innerPadding),
                        newsItems = myNewsList
                    )
                }
            }
        }
    }
}

@Composable
fun NewsList(newsItems: List<NewsItem>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        itemsIndexed(newsItems) { index, item ->
            NewsRow(item = item)
            
            // --- SEPARATOR LOGIC ---
            // This adds a line strictly BETWEEN items (not after the last one)
            if (index < newsItems.size - 1) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = 2.dp,
                    color = Color.LightGray
                )
            }
        }
    }
}

@Composable
fun NewsRow(item: NewsItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // News Icon
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(item.iconColor, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = item.icon, // Uses the icon defined in the list
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(35.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // News Title and Body
        Column {
            Text(
                text = item.title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = item.description,
                fontSize = 14.sp,
                color = Color.Gray,
                lineHeight = 18.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewsPreview() {
    MyApplicationTheme {
        NewsList(
            newsItems = listOf(
                NewsItem("Preview Title", "Preview Description", Icons.Default.Info)
            )
        )
    }
}
