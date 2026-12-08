package com.nutritrack.ai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val DarkBackground = Color(0xFF121212)
val DarkCardBackground = Color(0xFF1E1E1E)
val AccentGreen = Color(0xFF8BE28B)
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFB0B0B0)

/**
 * Hàm private dùng chung tính tỷ lệ tiến trình từ current và target một cách an toàn.
 * - Trả về 0f nếu target <= 0.
 * - Giới hạn giá trị trong khoảng [0f, 1f] bằng coerceIn.
 */
private fun calculateProgress(current: Float, target: Float): Float {
    if (target <= 0f) return 0f
    return (current / target).coerceIn(0f, 1f)
}

@Composable
fun DashboardScreen() {
    val scrollState = rememberScrollState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DarkBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header: Greeting & Date
            DashboardHeader()

            // Calories Card
            CaloriesOverviewCard()

            // Macros Card (Protein, Carbs, Fat)
            MacrosOverviewCard()

            // Meals Section
            MealsSection()

            // Add Food Button / Action Area
            AddFoodActionSection()

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun DashboardHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Xin chào, Bạn",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Hôm nay, Thứ Hai, 15/10",
                color = TextSecondary,
                fontSize = 14.sp
            )
        }
        
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(AccentGreen),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "AI",
                color = DarkBackground,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun CaloriesOverviewCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCardBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(AccentGreen)
                    )
                    Text(
                        text = "Tổng quan Calories",
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp
                    )
                }
                Text(
                    text = "Còn lại: 550 kcal",
                    color = AccentGreen,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text(
                        text = "Đã nạp",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "1,450 kcal",
                        color = TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Mục tiêu",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "2,000 kcal",
                        color = TextSecondary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            LinearProgressIndicator(
                progress = { calculateProgress(1450f, 2000f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = AccentGreen,
                trackColor = Color(0xFF2C2C2C),
            )
        }
    }
}

@Composable
fun MacrosOverviewCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCardBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            MacroItem(label = "Protein", current = 85f, target = 120f, unit = "g")
            MacroItem(label = "Carbs", current = 180f, target = 250f, unit = "g")
            MacroItem(label = "Fat", current = 45f, target = 65f, unit = "g")
        }
    }
}

@Composable
fun MacroItem(label: String, current: Float, target: Float, unit: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            color = TextSecondary,
            fontSize = 13.sp
        )
        Text(
            text = "${current.toInt()}/${target.toInt()}$unit",
            color = TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
        LinearProgressIndicator(
            progress = { calculateProgress(current, target) },
            modifier = Modifier
                .width(60.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp)),
            color = AccentGreen,
            trackColor = Color(0xFF2C2C2C)
        )
    }
}

@Composable
fun MealsSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Các bữa ăn trong ngày",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        MealCard(
            mealName = "Bữa sáng",
            calories = "420 kcal",
            items = "Phở bò (1 bát), Cà phê sữa (1 cốc)"
        )
        MealCard(
            mealName = "Bữa trưa",
            calories = "650 kcal",
            items = "Cơm trắng (1 bát), Thịt gà luộc (150g), Canh rau"
        )
        MealCard(
            mealName = "Bữa tối",
            calories = "380 kcal",
            items = "Cá hồi áp chảo (120g), Khoai lang luộc"
        )
        MealCard(
            mealName = "Bữa phụ",
            calories = "0 kcal",
            items = "Chưa ghi nhận món ăn"
        )
    }
}

@Composable
fun MealCard(mealName: String, calories: String, items: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCardBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = mealName,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = items,
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = calories,
                color = AccentGreen,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun AddFoodActionSection() {
    Button(
        onClick = { /* Action to add food */ },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = AccentGreen)
    ) {
        Text(
            text = "+ Thêm thực phẩm",
            color = DarkBackground,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen()
}
