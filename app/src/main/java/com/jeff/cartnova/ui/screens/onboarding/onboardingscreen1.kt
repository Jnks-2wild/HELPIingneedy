package com.jeff.cartnova.ui.screens.onboarding



import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jeff.cartnova.R
import com.jeff.cartnova.ui.theme.jumanji

@Composable
fun onboardingscreen1(){

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        Image(
            painter = painterResource(R.drawable.product),
            contentDescription = "product",
            modifier = Modifier.size(300.dp)

        )

        Spacer(modifier = Modifier.height(20.dp))



        Text(
            text = "Welcome to CartNova",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            color = jumanji,


            )


        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "CartNova is a modern mobile application designed to simplify and improve the online and in-store shopping experience. The app acts as a smart digital shopping cart that helps users organize their purchases, compare prices, manage budgets, and discover the best deals in real time. With the increasing shift toward digital commerce, CartNova provides a convenient solution for shoppers who want efficiency, organization, and savings all in one platform.",
            fontSize = 15.sp,
            textAlign = TextAlign.Center



        )
        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(jumanji),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.height(50.dp)



        ) {
            Text(text = "Get Started")
        }








































    }




}

@Preview(showBackground = true)
@Composable
fun onboardingscreen1preview(){

    onboardingscreen1()

}