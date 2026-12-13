package com.learning.features.presentation.workspace

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun PageUI() {
    val focusRequester = remember { FocusRequester() } // To show focus
    val keyboardController = LocalSoftwareKeyboardController.current // to show keyboard
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
        keyboardController?.show()// Show keyboard on first launch
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {}
        ) {innerPadding->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)) {

            CustomTextInputHolder(
                modifier = Modifier.fillMaxHeight(0.15f).fillMaxWidth().focusRequester(focusRequester)
                ,"",
                onValueChange = {

                })
        }
    }
}

@Composable
fun CustomTextInputHolder(modifier: Modifier= Modifier, value: String, onValueChange:(String)-> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Done
        )
    )
}