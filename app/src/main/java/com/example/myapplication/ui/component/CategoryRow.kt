package com.example.myapplication.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class CategoryInfo(
    val name: String,
    val emoji: String,
    val color: Color
)

val defaultCategories = listOf(
    CategoryInfo("手机数码", "📱", Color(0xFFE3F2FD)),
    CategoryInfo("服饰鞋包", "👗", Color(0xFFFFF3E0)),
    CategoryInfo("食品生鲜", "🍎", Color(0xFFE8F5E9)),
    CategoryInfo("美妆护肤", "💄", Color(0xFFFCE4EC)),
    CategoryInfo("家居家装", "🏠", Color(0xFFF3E5F5)),
    CategoryInfo("母婴玩具", "🍼", Color(0xFFE0F7FA)),
    CategoryInfo("全部商品", "🔥", Color(0xFFFFEBEE))
)

@Composable
fun CategoryRow(
    categories: List<String>,
    selectedCategory: String?,
    onCategoryClick: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    val displayCategories = defaultCategories.filter { cat ->
        categories.contains(cat.name) || cat.name == "全部商品"
    }

    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp)
    ) {
        items(displayCategories) { category ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable {
                    if (category.name == "全部商品") onCategoryClick(null)
                    else onCategoryClick(category.name)
                }
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(
                            if (selectedCategory == category.name ||
                                (category.name == "全部商品" && selectedCategory == null)
                            ) MaterialTheme.colorScheme.primary
                            else category.color
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category.emoji,
                        fontSize = 24.sp
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = category.name,
                    fontSize = 11.sp,
                    color = if (selectedCategory == category.name ||
                        (category.name == "全部商品" && selectedCategory == null)
                    ) MaterialTheme.colorScheme.primary
                    else Color.Gray,
                    fontWeight = if (selectedCategory == category.name ||
                        (category.name == "全部商品" && selectedCategory == null)
                    ) FontWeight.Bold else FontWeight.Normal,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
