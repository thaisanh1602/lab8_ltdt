package com.example.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

class HomeScreen {
}
@Composable
fun HomeScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()

    Column(modifier = Modifier.padding(16.dp)) {

        Button(onClick = {
            auth.signOut()
            navController.navigate(Screen.Signin.rout)
        }) {
            Text("Sign Out")
        }
    }
}