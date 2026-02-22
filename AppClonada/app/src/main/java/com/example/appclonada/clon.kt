package com.example.appclonada

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val BotonBoy = Color(0xFF1C996B)
val BotonGirl = Color(0xFFD84F7A)
val BotonSave = Color(0xFF780A39)
val TextGray = Color(0xFF000000)
val LightGrayText = Color(0xFF2F2F2F)
val FondoColor = Color(0xFFF2D2CC)

@Composable
fun CreateProfileScreen() {
    var selectedGender by remember { mutableStateOf("Boy") }
    var selectedAge by remember { mutableStateOf(5) }

    Column(
        modifier = Modifier

            .fillMaxSize()
            .background(FondoColor)
            .padding(top = 16.dp, bottom = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBar()

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            GenderButton(
                text = "Boy",
                isSelected = selectedGender == "Boy",
                color = BotonBoy,
                onClick = { selectedGender = "Boy" }
            )
            Spacer(modifier = Modifier.width(16.dp))
            GenderButton(
                text = "Girl",
                isSelected = selectedGender == "Girl",
                color = BotonGirl,
                onClick = { selectedGender = "Girl" }
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.literalmenteyo),
                contentDescription = "Character Illustration",
                modifier = Modifier.size(250.dp),
                contentScale = ContentScale.Fit
            )
        }

        AgeSelector(
            currentAge = selectedAge,
            onAgeChange = { newAge -> selectedAge = newAge }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BotonSave),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Save",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

@Composable
fun TopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = {},
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = BotonSave
            )
        }
        Text(
            text = "Create Profile",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TextGray
        )
    }
}

@Composable
fun GenderButton(
    text: String,
    isSelected: Boolean,
    color: Color,
    onClick: () -> Unit
) {
    Box(modifier = Modifier.padding(top = 8.dp, end = 8.dp)) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .width(130.dp)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = color),
            shape = RoundedCornerShape(20.dp),
            border = if (isSelected) BorderStroke(3.dp, Color.White) else null,
            contentPadding = PaddingValues(0.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = text,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun AgeSelector(currentAge: Int, onAgeChange: (Int) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Your Age",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextGray
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "${currentAge - 2}", fontSize = 24.sp, color = LightGrayText, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "${currentAge - 1}", fontSize = 28.sp, color = LightGrayText, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "▶",
                fontSize = 12.sp,
                color = TextGray,
                modifier = Modifier
                    .graphicsLayer(rotationZ = 180f)
                    .clickable {
                        if (currentAge > 1) onAgeChange(currentAge - 1)
                    }
                    .padding(8.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "$currentAge",
                fontSize = 64.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextGray,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "▶",
                fontSize = 12.sp,
                color = TextGray,
                modifier = Modifier
                    .clickable { onAgeChange(currentAge + 1) }
                    .padding(8.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(text = "${currentAge + 1}", fontSize = 28.sp, color = LightGrayText, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "${currentAge + 2}", fontSize = 24.sp, color = LightGrayText, fontWeight = FontWeight.Bold)
        }
    }
}