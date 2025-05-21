package com.example.courses

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.courses.data.DataSource.topics
import com.example.courses.model.Topic
import com.example.courses.ui.theme.CoursesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        //enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            CoursesTheme {
                CourseApp(modifier = Modifier)
            }
        }
    }
}

@Composable
fun CourseTopicCard(modifier: Modifier = Modifier, topic: Topic){
    Card {
        Row(
            modifier = modifier
                .clip(shape = RoundedCornerShape(10.dp)),
        ){
            Image(
                painter = painterResource(topic.image),
                contentDescription = null,
                modifier = modifier
                    .size(68.dp)
                    .aspectRatio(1f),
            )
            Column (
                modifier = modifier
                    .padding(top = 16.dp, start = 16.dp, end = 16.dp),
            ){
                Text(
                    text = stringResource( topic.title),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = modifier.padding(bottom = 8.dp),
                )
                Row (verticalAlignment = Alignment.CenterVertically){
                    Icon(
                        painter = painterResource(R.drawable.ic_grain),
                        contentDescription = null,
                        modifier = modifier.padding(end = 8.dp),
                    )
                    Text(
                        text = "${topic.count}",
                        style = MaterialTheme.typography.labelMedium,
                    )
                }
            }
        }
    }
}

@Composable
fun CourseAppContent(modifier: Modifier = Modifier, padding: PaddingValues){
    Column(
        modifier = modifier
            .padding(padding)
        .background(color = MaterialTheme.colorScheme.background)
    ){
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            content = {
                items(topics.size){ index ->
                    CourseTopicCard(modifier = modifier, topic = topics[index])
                }
            }
        )
    }
}

@Composable
fun CourseApp(modifier: Modifier = Modifier){
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary),
    ) { innerPadding -> CourseAppContent(modifier = modifier, padding = innerPadding)
    }
}

@Preview()
@Composable
fun TopicCardPreview(
    topic: Topic = Topic(R.string.architecture, 58, R.drawable.architecture)
){
    CoursesTheme {
        CourseTopicCard(Modifier,topic)
    }
}

@Preview (showSystemUi = true)
@Composable
fun CourseAppPreview(){
    CoursesTheme { CourseApp(Modifier) }
}