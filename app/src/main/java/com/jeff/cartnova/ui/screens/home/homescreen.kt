package com.jeff.cartnova.ui.screens.home


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jeff.cartnova.R
import com.jeff.cartnova.ui.theme.jumanji

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun homescreen(){

    Column(
        modifier = Modifier.fillMaxSize(),

    ) {
    //TopAppBar

        TopAppBar(

            title = {  Text(text = "Menu")  },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                }
            },
            actions = {

                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "shoppingcart")
                }

                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Notifications, contentDescription = "notifications")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(

                containerColor = jumanji,
                navigationIconContentColor = Color.Cyan,
                actionIconContentColor = Color.White,
                titleContentColor = Color.White
            )



        )








    //End of TopAppBar

        Spacer(modifier = Modifier.height(10.dp))
    //SearchBar
    var search by remember { mutableStateOf("") }
        TextField(
            value = search,
            onValueChange = {search = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            placeholder = {Text(text = "Search for Products and Categories")},
            leadingIcon = {
                Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
            }


        )






    //end of searchbar
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Categories",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(start = 20.dp)


        )
        Spacer(modifier = Modifier.height(10.dp))
       //Row
        Row() {
                Column() {
                    Image(
                        painter = painterResource(R.drawable.grocery),
                        contentDescription = "grocery",
                        modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(30.dp)),
                        contentScale = ContentScale.Crop


                    )
                    Text(
                        text = "Groceries",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif,
                        modifier = Modifier.padding(start = 20.dp)


                    )
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(jumanji),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.height(50.dp)
                    


                    ) {
                        Text(text = "Shop Now")
                    }














                }






        }




        //end of row














      }




}









@Preview(showBackground = true)
@Composable
fun homescreenpreview(){

    homescreen()

}
