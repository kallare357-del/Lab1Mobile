package com.example.lab1mobile.ui

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab1mobile.R

@Composable
fun MainScreenUI() {
    val configuration = LocalConfiguration.current
    val isLandscape =
        configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = colorResource(R.color.background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(dimensionResource(R.dimen.padding_standard))
        ) {
            if (!isLandscape) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.weight(1f))
                    ProfileHeader()
                    Spacer(modifier = Modifier.weight(1f))
                    ContactSection(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentWidth(Alignment.CenterHorizontally)
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ProfileHeader()
                    ContactSection()
                }
            }
        }
    }
}

@Composable
fun ProfileHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = stringResource(R.string.logo_cd),
            modifier = Modifier
                .size(dimensionResource(R.dimen.avatar_size))
                .clip(RoundedCornerShape(14.dp))
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_medium)))

        Text(
            text = stringResource(R.string.profile_name),
            fontSize = dimensionResource(R.dimen.font_name).value.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.text_primary)
        )

        Text(
            text = stringResource(R.string.profile_title),
            fontSize = dimensionResource(R.dimen.font_group).value.sp,
            color = colorResource(R.color.text_secondary)
        )
    }
}

@Composable
fun ContactSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.width(IntrinsicSize.Max),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.spacer_small)
        )
    ) {
        ContactRow(
            iconId = R.drawable.phone,
            text = stringResource(R.string.phone_number)
        )

        ContactRow(
            iconId = R.drawable.gmail,
            text = stringResource(R.string.email_address)
        )

        ContactRow(
            iconId = R.drawable.tg,
            text = stringResource(R.string.telegram_handle)
        )
    }
}

@Composable
fun ContactRow(iconId: Int, text: String) {
    Row(
        modifier = Modifier.padding(
            vertical = dimensionResource(R.dimen.padding_small)
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconId),
            contentDescription = null,
            modifier = Modifier.size(dimensionResource(R.dimen.icon_size)),
            tint = colorResource(R.color.icon_tint)
        )

        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacer_medium)))

        Text(
            text = text,
            fontSize = dimensionResource(R.dimen.font_contact).value.sp,
            color = colorResource(R.color.text_secondary),
            maxLines = 1
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview() {
    MainScreenUI()
}
