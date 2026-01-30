package com.bcit.myminiapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bcit.myminiapp.colorapidata.ColorItem

/**
 * Stateless composables below
 */
@Composable
fun MyText2(
    value: String,
    onValueChanged: (String) -> Unit,
    invalid: Boolean = false,
    label: String = ""
) {
    TextField(
        value = value,
        onValueChange = onValueChanged,
        textStyle = TextStyle(fontSize = 20.sp),
        isError = invalid,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth()
    )
}

/**
 * Stateless Composables
 */
@Composable
fun RenderColorItem(color: ColorItem) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(android.graphics.Color.parseColor(color.hex.value)))
        )

        Text(
            text = color.hex.value,
            fontSize = 12.sp,
            modifier = Modifier.padding(top = 4.dp)
        )

        Text(
            text = color.name.value,
            fontSize = 10.sp,
            maxLines = 1
        )
    }
}