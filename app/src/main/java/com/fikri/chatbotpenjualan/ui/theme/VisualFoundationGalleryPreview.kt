package com.fikri.chatbotpenjualan.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.ui.illustration.BrandLogo
import com.fikri.chatbotpenjualan.ui.illustration.CategoryIconKey
import com.fikri.chatbotpenjualan.ui.illustration.CategoryTileIcon
import com.fikri.chatbotpenjualan.ui.illustration.CategoryTileSize
import com.fikri.chatbotpenjualan.ui.illustration.EmptyChatIllustration
import com.fikri.chatbotpenjualan.ui.illustration.MascotSize
import com.fikri.chatbotpenjualan.ui.illustration.OrderSuccessIllustration
import com.fikri.chatbotpenjualan.ui.illustration.PastelTone
import com.fikri.chatbotpenjualan.ui.illustration.SapaBotMascot

@Composable
private fun GallerySectionCard(
    title: String,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(SapaMartCustomShapes.contentCard)
            .background(SurfaceWhite)
            .border(1.dp, BorderSoft, SapaMartCustomShapes.contentCard)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(text = title, style = SapaMartTextStyles.cardTitle)
        content()
    }
}

@Composable
private fun ColorSwatch(color: Color, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(SapaMartCustomShapes.chipSmall)
                .background(color)
                .border(1.dp, BorderSoftBlue, SapaMartCustomShapes.chipSmall),
        )
        Text(text = label, style = SapaMartTextStyles.badgeSmall, color = Muted)
    }
}

@Composable
private fun ShapeChipPreview(shape: Shape, label: String) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clip(shape)
            .background(SurfaceTint)
            .border(1.dp, BorderCardFocus, shape)
            .padding(horizontal = 10.dp, vertical = 5.dp),
    ) {
        Text(text = label, style = SapaMartTextStyles.badgeSmall, color = Primary)
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun VisualFoundationGalleryPreview() {
    SapaMartTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = SapaMartSpacing.screenHorizontal, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = stringResource(R.string.preview_gallery_title),
                style = SapaMartTextStyles.screenTitle,
            )

            // 1. Colors & Gradients
            GallerySectionCard(title = stringResource(R.string.preview_section_colors)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    ColorSwatch(Primary, "Primary")
                    ColorSwatch(PrimaryDark, "Dark")
                    ColorSwatch(Accent, "Accent")
                    ColorSwatch(Success, "Success")
                    ColorSwatch(LowStock, "Low")
                    ColorSwatch(Error, "Error")
                    ColorSwatch(Ink, "Ink")
                    ColorSwatch(Muted, "Muted")
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(22.dp)
                            .clip(SapaMartCustomShapes.buttonSmall)
                            .background(SapaMartGradients.heroBanner),
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(22.dp)
                            .clip(SapaMartCustomShapes.buttonSmall)
                            .background(SapaMartGradients.chatAiButton),
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(22.dp)
                            .clip(SapaMartCustomShapes.buttonSmall)
                            .background(SapaMartGradients.profileAvatar),
                    )
                }
            }

            // 2. Typography & Shapes
            GallerySectionCard(title = stringResource(R.string.preview_section_typography)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Text(
                        text = stringResource(R.string.preview_sample_greeting),
                        style = SapaMartTextStyles.greeting,
                    )
                    Text(
                        text = stringResource(R.string.preview_sample_price),
                        style = SapaMartTextStyles.productDetailPrice,
                    )
                }
                Text(
                    text = stringResource(R.string.preview_sample_body),
                    style = SapaMartTextStyles.body,
                )
            }

            GallerySectionCard(title = stringResource(R.string.preview_section_shapes)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    ShapeChipPreview(SapaMartCustomShapes.chipSmall, "12dp")
                    ShapeChipPreview(SapaMartCustomShapes.buttonMedium, "18dp")
                    ShapeChipPreview(SapaMartCustomShapes.userChatBubble, "User")
                    ShapeChipPreview(SapaMartCustomShapes.botChatBubble, "Bot")
                    ShapeChipPreview(SapaMartCustomShapes.pill, "Pill")
                }
            }

            // 3. Mascot & BrandLogo
            GallerySectionCard(title = stringResource(R.string.preview_section_mascot)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom,
                ) {
                    BrandLogo(size = 40.dp)
                    SapaBotMascot(size = MascotSize.Xs)
                    SapaBotMascot(size = MascotSize.Sm)
                    SapaBotMascot(size = MascotSize.Md)
                    SapaBotMascot(size = MascotSize.Lg)
                    SapaBotMascot(size = MascotSize.Hero, animated = true)
                }
            }

            // 4. CategoryTileIcon (5 tones, normal & active)
            GallerySectionCard(title = stringResource(R.string.preview_section_categories)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CategoryTileIcon(PastelTone.Sky, CategoryIconKey.All, size = CategoryTileSize.Md)
                    CategoryTileIcon(PastelTone.Mint, CategoryIconKey.Audio, active = true)
                    CategoryTileIcon(PastelTone.Peach, CategoryIconKey.Skincare)
                    CategoryTileIcon(PastelTone.Lavender, CategoryIconKey.Home)
                    CategoryTileIcon(PastelTone.Yellow, CategoryIconKey.Desk)
                    CategoryTileIcon(PastelTone.Sky, CategoryIconKey.All, size = CategoryTileSize.Sm)
                }
            }

            // 5. Empty & Success Illustrations
            GallerySectionCard(title = stringResource(R.string.preview_section_illustrations)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EmptyChatIllustration()
                    OrderSuccessIllustration()
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
