package com.kotlin_app_first.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun UserCard(
    name: String,
    lastName: String,
    age: Int,
    modifier: Modifier,
    description: String? = null,
) {
    Row (
        modifier = modifier
            .background(Color.Magenta)
            .padding(16.dp) //orden de los modificadores importa

    )

    {
        Column(
            modifier = Modifier
                .weight(0.5f)
        ) {

            Text( "name: $name $lastName")
            Text("age: $age")
        }

        Box(
            modifier = Modifier
                .fillMaxHeight(0.3f)



        )

        Box() {
            if (description != null) {
                Text(description)
            }

            Box(
            modifier = Modifier
                .clip(CircleShape)
                .background(Color.Gray)
                .padding(8.dp)
                .offset(x = 64.dp)
                          )
        }
    }
}

@Preview(showBackground = true)
@Composable //De instrucciones
fun UserCardPreview() {
    UserCard(
        name = "Pepa",
        lastName = "Perez Soto",
        age = 25,
        modifier = Modifier,
        description = " A super quialifed worker"
    )
}