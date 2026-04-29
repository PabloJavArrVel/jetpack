package com.example.tc2007b_2026_e3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.tc2007b_2026_e3.ui.theme.TC2007B2026E3Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TC2007B2026E3Theme {

                val snackbarHostState = remember { SnackbarHostState() }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
                ) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding),
                        snackbarHostState = snackbarHostState
                    )
                }
            }
        }
    }

    // Lifecycle methods (unchanged)
    override fun onStart() {
        super.onStart()
        Toast.makeText(this, "Executing onStart method", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, "Executing onResume method", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Toast.makeText(this, "Executing onPause method", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        Toast.makeText(this, "Executing onStop method", Toast.LENGTH_SHORT).show()
    }

    override fun onRestart() {
        super.onRestart()
        Toast.makeText(this, "Executing onRestart method", Toast.LENGTH_LONG).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Toast.makeText(this, "Executing onDestroy method", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun Greeting(
    name: String,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState
) {
    val myContext = LocalContext.current
    val scope = rememberCoroutineScope()
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Main Menu",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Hello $name!",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                val intent = Intent(myContext, SecondActivity::class.java)
                myContext.startActivity(intent)

                scope.launch {
                    snackbarHostState.showSnackbar("Opening Second Activity")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Go to Second Activity")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                showDialog = true
                scope.launch {
                    snackbarHostState.showSnackbar("Dialog opened")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Show Dialog")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(text = "This is a Dialog!") },
            text = { Text(text = "Confirm or Dismiss?") },

            confirmButton = {
                Button(onClick = {
                    showDialog = false
                    scope.launch {
                        snackbarHostState.showSnackbar("Confirmed!")
                    }
                }) {
                    Text(text = "Confirm")
                }
            },

            dismissButton = {
                Button(onClick = {
                    showDialog = false
                    scope.launch {
                        snackbarHostState.showSnackbar("Dismissed!")
                    }
                }) {
                    Text(text = "Dismiss")
                }
            }
        )
    }
}