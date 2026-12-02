package com.example.assignment.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assignment.R


@Composable
fun CrashlyticsScreen(
    onFatalClick: () -> Unit,
    onNonFatalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.navy_blue))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {

        // Header
        Column {
            Text(
                text = stringResource(R.string.crashlytics_title),
                color = colorResource(R.color.white),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 30.dp)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(R.string.subtitle),
                color = colorResource(R.color.grey),
                fontSize = 14.sp
            )
        }
        Spacer(modifier = Modifier.height(6.dp))

        // Firebase Setup Status Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorResource(R.color.light_blue)
            )
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painterResource(R.drawable.dot),
                    contentDescription = "active",
                    tint = colorResource(R.color.green)
                )


                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = stringResource(R.string.crashlytics_setup),
                        color = colorResource(R.color.white),
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        text = stringResource(R.string.ready_text),
                        color = colorResource(R.color.green),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 5.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = stringResource(R.string.test_scenario),
            color = colorResource(R.color.white),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,

            )

        // Fatal Card
        TestCard(

            title = stringResource(R.string.fatal_crash),
            description = stringResource(R.string.fatal_desc),
            buttonText = stringResource(R.string.test_fatal),
            buttonColor = colorResource(R.color.pink),
            onClick = onFatalClick,
            modifier = Modifier.size(15.dp)
        )

        // Non-Fatal Card
        TestCard(
            title = stringResource(R.string.non_fatal),
            description = stringResource(R.string.non_fatal_desc),
            buttonText = stringResource(R.string.test_non_fatal),
            buttonColor = colorResource(R.color.purple),
            onClick = onNonFatalClick
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = stringResource(R.string.powered_by),
            color = colorResource(R.color.grey),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun TestCard(
    title: String,
    description: String,
    buttonText: String,
    buttonColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.light_blue)
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (title == "Fatal Crash") {
                    Icon(
                        painterResource(R.drawable.warning),
                        contentDescription = "active",
                        tint = colorResource(R.color.yellow),
                        modifier = Modifier.size(25.dp)
                    )

                } else {
                    Icon(
                        painterResource(R.drawable.high),
                        contentDescription = "active",
                        tint = colorResource(R.color.red),
                        modifier = Modifier.size(25.dp)
                    )

                }


                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = title,
                    color = colorResource(R.color.white),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = description,
                color = colorResource(R.color.white),
                fontSize = 13.sp,
                lineHeight = 20.sp
            )

            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonColor
                )
            ) {
                Text(
                    text = buttonText,
                    color = colorResource(R.color.white),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun PreviewCrashlyticsScreen() {
    CrashlyticsScreen({}, {})
}

