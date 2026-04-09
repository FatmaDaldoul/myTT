package com.example.mytt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import com.example.mytt.ui.theme.MyTTTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyTTTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    InternetPlansScreen()
                }
            }
        }
    }
}

// -------- Données --------
data class InternetPlan(
    val data: String,
    val price: String,
    val duration: String
)

val plansList = listOf(
    InternetPlan("200 GO", "100 DINARS", "60 Jours"),
    InternetPlan("45 GO", "50 DINARS", "30 Jours"),
    InternetPlan("25 GO", "30 DINARS", "30 Jours"),
    InternetPlan("4 GO", "10 DINARS", "30 Jours"),
    InternetPlan("1.5 GO", "6 DINARS", "30 Jours")
)

// -------- Écran principal --------
@Composable
fun InternetPlansScreen() {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = innerPadding.calculateTopPadding() + 32.dp,
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                ),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Nos forfaits Internet mobile",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF001F6E)
                )

                Text(
                    text = "Achetez en ligne et profitez d'une remise de 10% et plus d'internet gratuite",
                    fontSize = 18.sp,
                    color = Color(0xFFAC1EF7),
                    modifier = Modifier.padding(top = 6.dp, bottom = 20.dp)
                )

                LazyRow(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                    items(plansList) { plan ->
                        InternetPlanCard(plan)
                    }
                }

            }
            GradientButton(text = "Afficher/Payer les factures")
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// -------- Carte individuelle --------
@Composable
fun InternetPlanCard(plan: InternetPlan) {
    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFBA1DEB), Color(0xFF2D2DAA))
    )

    Box(
        modifier = Modifier
            .width(180.dp)
            .height(280.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(gradient)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly // ← espacement vertical régulier
        ) {
            Text(
                text = plan.data,
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = plan.price,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = plan.duration,
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }
}

// -------- Bouton global --------
@Composable
fun GradientButton(text: String) {
    Button(
        onClick = { /* Action bouton */ },
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues(),
        elevation = ButtonDefaults.buttonElevation(300.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFBA1DEB), Color(0xFF2D2DAA))
                    ),
                    shape = RoundedCornerShape(12.dp)
                ),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

// -------- Preview --------
@Preview(showBackground = true)
@Composable
fun PreviewInternetPlansScreen() {
    MyTTTheme {
        InternetPlansScreen()
    }
}
