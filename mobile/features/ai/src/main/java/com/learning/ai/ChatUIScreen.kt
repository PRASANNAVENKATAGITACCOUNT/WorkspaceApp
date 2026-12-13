package com.learning.ai


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.learning.ai.ui.theme.MobileTheme
import com.learning.core.Message
import kotlinx.coroutines.launch

@Composable
fun ChatUIScreen() {
    var focusRequester by remember {
        mutableStateOf(FocusRequester())
    }
    val mainViewModel = ChatScreenViewmodel()

    val chatState =  mainViewModel.chatState.collectAsStateWithLifecycle()

    LaunchedEffect(true) {
        focusRequester.requestFocus()
    }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet (
                modifier = Modifier.fillMaxWidth(0.8f)
            ){
                Column(
                    modifier = Modifier.fillMaxSize().padding(top = 20.dp, start = 10.dp)
                ) {
                    Text("Chat History ", style = MaterialTheme.typography.titleLarge)
                    NavigationDrawerItem(
                        label = { Text(" option 1") },
                        selected = false,
                        onClick = { /* Navigate to Home */ }
                    )
                    NavigationDrawerItem(
                        label = { Text("option 2") },
                        selected = false,
                        onClick = { /* Navigate to Settings */ }
                    )
                }
            }
        },
        modifier = Modifier.systemBarsPadding(),
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopMenuBar{
                    scope.launch {
                        drawerState.open()
                    }
                }
            },
            bottomBar = {
                BottomUserInputBox(
                    modifier = Modifier.focusRequester(focusRequester),
                    text = chatState.value.userText,
                    onValueChange = mainViewModel::updateUserText,
                    onSendText = { mainViewModel.sendMessageToAI(chatState.value.userText)})

            }
        ) {innerPadding->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                LazyColumn(Modifier.fillMaxSize().padding(5.dp)) {
                    items(chatState.value.listOfMessages){message->
                        DisplayMessage(message)
                    }
                }
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopMenuBar(modifier: Modifier = Modifier, onMenuClick:()-> Unit) {
    TopAppBar(
        title = {
            ElevatedCard(
                modifier= Modifier.height(55.dp).padding(top=5.dp).clip(CircleShape)
            ) {
                IconButton(onClick = onMenuClick) {
                    Icon(painter = painterResource(R.drawable.menu), contentDescription = "")
                }
            }
        },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun BottomUserInputBox(modifier: Modifier = Modifier, text: String, onValueChange:(String)-> Unit, onSendText:()-> Unit) {
    Column (
        Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            text,
            onValueChange,
            modifier = modifier
                .padding(bottom = 10.dp)
                .fillMaxWidth(0.9f)
                .imePadding()
                .height(55.dp),
            leadingIcon = {
                IconButton(onClick = {}) {
                    Icon(painter = painterResource(R.drawable.add_icon), contentDescription = "")
                }
            },
            trailingIcon = {
                IconButton(onClick = onSendText) {
                    Icon(painter = painterResource(R.drawable.send), contentDescription = "")
                }
            },
            shape = RoundedCornerShape(35.dp)
        )
    }
}

@Composable
fun DisplayMessage(message: Message, modifier: Modifier = Modifier) {
    Row(modifier= Modifier.fillMaxWidth(),
        horizontalArrangement = if(message.role == "user") Arrangement.End else Arrangement.Start
    ) {
        ElevatedCard(
            modifier= Modifier.wrapContentSize().padding(5.dp),
        ) {
            Text(
                text = message.content,
                modifier = modifier.padding(5.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ChatUIPreview() {
    MobileTheme  {
        ChatUIScreen(

        )
    }
}