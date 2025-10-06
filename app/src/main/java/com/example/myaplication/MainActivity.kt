package com.example.myaplication

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myaplication.ui.theme.MyAplicationTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyAplicationTheme {
                Conversations(message = SampleData.conversationSample)
            }
           MessageCard(
               message = Message(author = "Lucy", body = "Hola, Alumnos!")
           )
        }
    }
}

data class Message(val author: String, val body: String)

@Composable
fun MessageCard(message: Message) {
    Row(modifier = Modifier.padding(all = 8.dp)) {
        Image(
            painter = painterResource(id = R.drawable.playas),
            contentDescription = "Foto de perfil",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.error, CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        //realizamos un seguimiento si el mensaje se expande o no en esta variable
        var isExpanded by remember { mutableStateOf(value = false) }
        //surfaceColor se actualizara de un color a otro
        val surfaceColor by animateColorAsState(
            targetValue = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        )
        //alternamos la variable isExpanded cuando hacemos clic en esta columna
        Column (modifier = Modifier.clickable {isExpanded = !isExpanded}){
            Text(text = message.author,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.width(8.dp))
            Surface (shape = MaterialTheme.shapes.medium, shadowElevation = 5.dp,
                // el color de la surface cambiara gradualmente del color primary al color del surface
                color = surfaceColor,
                //animatedContentsize cambiara el tamaño de la surface gradualmente
                modifier = Modifier.animateContentSize().padding(all = 1.dp)
                ) {

                Text(
                    text = message.body,Modifier.padding(all = 4.dp),
                    // si el mensaje esta expandido mostramos todo su contenido
                    // de lo contrario solo mostrara la primera linea
                    maxLines = if (isExpanded) Int.MAX_VALUE else 1 ,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
@Composable
fun Conversations(message: List<Message>){
    LazyColumn {
        items(items = message ){
            message->
            MessageCard( message)
        }
    }
}

@Preview
@Composable
fun PreviewConversation(){
MyAplicationTheme {
    Conversations(message = SampleData.conversationSample)
}
}


@Preview(name = "Light Mode")

@Preview( uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark  Mode ")
@Composable
fun PreviewMessageCard() {
    MyAplicationTheme {
        Surface {
            MessageCard(
                message = Message(author = "Hiii", body = "Bienvenidos")
            )
        }
    }
}