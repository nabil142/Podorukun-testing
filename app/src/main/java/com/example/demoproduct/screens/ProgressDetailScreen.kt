package com.example.demoproduct.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.demoproduct.data.DummyData
import android.net.Uri
@Composable
fun ProgressDetailScreen(
    navController: NavController,
    title: String?
) {

    val progress = DummyData.progressGallery.find {
        it.title == title
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = progress?.title ?: "",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = progress?.date ?: "",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyRow {

            items(progress?.images ?: emptyList()) { image ->

                AsyncImage(
                    model = image,
                    contentDescription = null,

                    modifier = Modifier
                        .padding(end = 16.dp)
                        .size(260.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .clickable {

                            val encodedUrl = Uri.encode(image)

                            navController.navigate(
                                "viewer/$encodedUrl"
                            )
                        }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF5F5F5)
            )
        ) {

            Text(
                text = progress?.description ?: "",

                modifier = Modifier.padding(20.dp),

                fontSize = 16.sp,

                lineHeight = 28.sp
            )
        }
    }
}