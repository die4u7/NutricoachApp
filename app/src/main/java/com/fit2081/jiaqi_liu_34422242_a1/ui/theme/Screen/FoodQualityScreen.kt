package com.fit2081.jiaqi_liu_34422242_a1.ui.theme.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fit2081.jiaqi_liu_34422242_a1.R
import com.fit2081.jiaqi_liu_34422242_a1.data.Repository.FoodQualityRepository
import com.fit2081.jiaqi_liu_34422242_a1.data.factory.FoodQualityVMFactory
import com.fit2081.jiaqi_liu_34422242_a1.viewModel.FoodQualityViewModel

private object Style {
    val screenPadding: Dp  = 20.dp
    val sectionSpacing:  Dp = 24.dp
    val smallSpacing:    Dp = 8.dp
    val scoreGreen           = Color(0xFF4CAF50)
    val editPurple           = Color(0xFF6A36FF)
    val dividerGray          = Color(0xFFE0E0E0)
}

@Composable
fun FoodQualityScreen(
    userId: String,
    navController: NavController
) {
    val ctx   = LocalContext.current
    val repo  = remember { FoodQualityRepository(ctx) }
    val viewModel: FoodQualityViewModel = viewModel(
        factory = FoodQualityVMFactory(repo, userId)
    )
    val userData by viewModel.userData.collectAsState()

    Scaffold(
        bottomBar = { BottomNavBar(navController, userId) }
    ) { padding ->

        if (userData == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }
            return@Scaffold
        }

        val data = userData!!

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(Style.screenPadding)
                .verticalScroll(rememberScrollState())
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Hello,", fontSize = 18.sp, color = Color.Gray)
                    Text(
                        text = data.userId,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(Style.smallSpacing))
                    Text(
                        "You've already filled in your Food Intake Questionnaire, but you can change details here…",
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Button(
                    onClick = {
                        navController.navigate("questionnaire/${data.userId}")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Style.editPurple),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                ) {
                    Icon(Icons.Default.Edit, null)
                    Spacer(Modifier.width(6.dp))
                    Text("Edit")
                }
            }

            Spacer(Modifier.height(Style.sectionSpacing))

            Image(
                painterResource(R.drawable.food_fruit),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(Style.sectionSpacing))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("My Score", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = { /* TODO: navigate to all scores */ }) {
                    Text("See all scores")
                    Spacer(Modifier.width(4.dp))
                    Icon(Icons.Filled.ArrowUpward, contentDescription = null, modifier = Modifier.rotate(90f))
                }
            }
            Spacer(Modifier.height(Style.smallSpacing))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color(0x11000000)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.ArrowUpward, contentDescription = null)
                    }
                    Spacer(Modifier.width(10.dp))
                    Text("Your Food Quality score")
                }
                Text(
                    "${data.foodQualityScore}/100",
                    fontWeight = FontWeight.Bold,
                    color = Style.scoreGreen
                )
            }

            Spacer(Modifier.height(Style.sectionSpacing))
            Divider(color = Style.dividerGray)
            Spacer(Modifier.height(Style.smallSpacing))

            Text("What is the Food Quality Score?", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(Style.smallSpacing))
            Text(
                "Your Food Quality Score provides a snapshot of how well your eating patterns align with established food guidelines, helping you identify both strengths and opportunities for improvement in your diet."
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "This personalised measurement considers various food groups including vegetables, fruits, whole grains, and proteins to give you practical insights for making healthier food choices."
            )

            Spacer(Modifier.height(80.dp))
        }
    }
}
