package com.example.ejercicio_menu_resuelto

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.ejercicio_menu_resuelto.ui.theme.Ejercicio_Menu_resueltoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejercicio_Menu_resueltoTheme {
                Scaffold(
                    topBar = {
                    MiTopBar(onclick_opcionTopBar =
                        { texto->
                             Toast.makeText(this, texto, Toast.LENGTH_SHORT).show()
                        }
                    )
                             },
                        modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Text(text = "Hola", modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }







@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiTopBar(moificador: Modifier = Modifier,
             onclick_opcionTopBar:(String)->Unit)
{
    var menu_expanded by remember { mutableStateOf(false) }

    TopAppBar(title = {},
        navigationIcon = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atras")
            }

        }, actions = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(painter=painterResource(R.drawable.carpeta_flecha), contentDescription = "")

            }
            IconButton(onClick = { /*TODO*/ }) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "")
            }
            IconButton(onClick = { /*TODO*/ }) {
                Icon(imageVector = Icons.Default.Email, contentDescription = "")

            }
            IconButton(onClick = {menu_expanded=!menu_expanded }) {
                Icon(imageVector = Icons.Default.MoreVert, contentDescription = "")

            }

            DropdownMenu(
                expanded = menu_expanded,
                onDismissRequest = {menu_expanded=false  }
            ) {
                DropdownMenuItem(
                    text = { Text("Responder a todos") },
                    onClick = {
                        onclick_opcionTopBar("Responder a todos")
                        menu_expanded=false



                    }
                )


                DropdownMenuItem(
                    text = { Text("Reenviar") },
                    onClick = {
                        menu_expanded=false
                        onclick_opcionTopBar("Reenviar")
                    }
                )

                DropdownMenuItem(
                    text = { Text("Destacar") },
                    onClick = {
                        menu_expanded=false
                        onclick_opcionTopBar("Destacar")
                    }
                )

                DropdownMenuItem(
                    text = { Text("Imprimir") },
                    onClick = {
                        menu_expanded=false
                        onclick_opcionTopBar("Imprimir")
                    }
                )

                DropdownMenuItem(
                    text = { Text("Marcar los mensajes como no leídos d..") },
                    onClick = {
                        menu_expanded=false
                        onclick_opcionTopBar("Marcar los mensajes como no leídos d..")
                    }
                )
                DropdownMenuItem(
                    text = { Text("Bloquear a Diego de OpenWebinars") },
                    onClick = {
                        menu_expanded=false
                        onclick_opcionTopBar("Bloquear a Diego de OpenWebinars")
                    }
                )
            }



        })

}

