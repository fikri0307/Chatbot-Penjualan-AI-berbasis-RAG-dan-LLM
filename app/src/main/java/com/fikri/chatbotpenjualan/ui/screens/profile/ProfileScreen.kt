package com.fikri.chatbotpenjualan.ui.screens.profile

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.AppDefaults
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.ui.components.SapaMartIcons
import com.fikri.chatbotpenjualan.ui.illustration.BrandLogo
import com.fikri.chatbotpenjualan.ui.illustration.MascotSize
import com.fikri.chatbotpenjualan.ui.illustration.SapaBotMascot
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.BorderInputFocus
import com.fikri.chatbotpenjualan.ui.theme.BorderSoft
import com.fikri.chatbotpenjualan.ui.theme.DividerSoft
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.Muted
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.PrimaryDark
import com.fikri.chatbotpenjualan.ui.theme.SapaMartCustomShapes
import com.fikri.chatbotpenjualan.ui.theme.SapaMartElevation
import com.fikri.chatbotpenjualan.ui.theme.SapaMartGradients
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowBlue
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.StatusDiprosesBg
import com.fikri.chatbotpenjualan.ui.theme.StatusDiprosesText
import com.fikri.chatbotpenjualan.ui.theme.Success
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftAlt
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintSubtle
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.TrackOff
import kotlinx.coroutines.delay

private data class ProfileMenuItem(
    val icon: ImageVector,
    val titleRes: Int,
    val subtitleRes: Int,
)

/**
 * Layar Profil SapaMart sesuai `ProfileScreen.tsx`:
 * kartu pengguna, 3 statistik, preferensi AI dengan switch animasi 20 dp,
 * form kustomisasi nama aplikasi & panggilan (fallback SapaMart/Nadia, flash Tersimpan! 1500 ms),
 * dan daftar menu akun.
 */
@Composable
fun ProfileScreen(
    appName: String,
    userName: String,
    totalOrders: Int,
    totalChats: Int,
    aiMemoryEnabled: Boolean,
    onToggleAiMemory: () -> Unit,
    onUpdateProfile: (nextAppName: String, nextUserName: String) -> Unit,
    onOpenChat: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var draftApp by remember(appName) { mutableStateOf(appName) }
    var draftUser by remember(userName) { mutableStateOf(userName) }
    var savedToast by remember { mutableStateOf(false) }

    LaunchedEffect(savedToast) {
        if (savedToast) {
            delay(SapaMartMotion.PROFILE_SAVED_FLASH_MS)
            savedToast = false
        }
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = SapaMartSpacing.screenHorizontal)
            .padding(bottom = SapaMartSpacing.scrollBottomNavPadding)
            .navigationBarsPadding(),
    ) {
        ProfileHeader()

        UserIdentityCard(userName = userName)

        ProfileStatsGrid(
            totalOrders = totalOrders,
            totalChats = totalChats,
        )

        AiPreferenceCard(
            aiMemoryEnabled = aiMemoryEnabled,
            onToggleAiMemory = onToggleAiMemory,
            onOpenChat = onOpenChat,
        )

        ProfileCustomizationCard(
            draftApp = draftApp,
            draftUser = draftUser,
            savedToast = savedToast,
            onDraftAppChange = { draftApp = it },
            onDraftUserChange = { draftUser = it },
            onSave = {
                val resolvedApp = draftApp.trim().ifEmpty { AppDefaults.APP_NAME }
                val resolvedUser = draftUser.trim().ifEmpty { AppDefaults.USER_NAME }
                draftApp = resolvedApp
                draftUser = resolvedUser
                onUpdateProfile(resolvedApp, resolvedUser)
                savedToast = true
            },
        )

        AccountMenuSection()
    }
}

@Composable
private fun ProfileHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
    ) {
        Column {
            Text(
                text = stringResource(R.string.profile_title),
                style = SapaMartTextStyles.screenTitle,
            )
            Text(
                text = stringResource(R.string.profile_subtitle),
                style = SapaMartTextStyles.caption,
            )
        }
        BrandLogo(size = 36.dp)
    }
}

@Composable
private fun UserIdentityCard(userName: String) {
    val initial = userName.trim().take(1).uppercase().ifEmpty { "N" }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.contentCardLarge,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.contentCardLarge)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.contentCardLarge)
            .padding(16.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(56.dp)
                .shadow(
                    elevation = SapaMartElevation.blueGlow,
                    shape = CircleShape,
                    ambientColor = ShadowBlue.copy(alpha = 0.45f),
                    spotColor = ShadowBlue.copy(alpha = 0.45f),
                )
                .clip(CircleShape)
                .background(SapaMartGradients.profileAvatar),
        ) {
            Text(
                text = initial,
                style = SapaMartTextStyles.avatarInitial,
                color = SurfaceWhite,
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = stringResource(R.string.profile_full_name, userName),
                    style = SapaMartTextStyles.cardTitleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(StatusDiprosesBg)
                        .padding(horizontal = 8.dp, vertical = 2.dp),
                ) {
                    Text(
                        text = stringResource(R.string.profile_member_badge),
                        style = SapaMartTextStyles.badgeSmall.copy(fontWeight = FontWeight.Bold),
                        color = StatusDiprosesText,
                    )
                }
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(R.string.profile_email_city),
                style = SapaMartTextStyles.caption,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ProfileStatsGrid(
    totalOrders: Int,
    totalChats: Int,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        ProfileStatTile(
            value = totalOrders.toString(),
            label = stringResource(R.string.profile_stat_orders),
            valueColor = Primary,
            modifier = Modifier.weight(1f),
        )
        ProfileStatTile(
            value = totalChats.toString(),
            label = stringResource(R.string.profile_stat_chats),
            valueColor = Success,
            modifier = Modifier.weight(1f),
        )
        ProfileStatTile(
            value = stringResource(R.string.profile_stat_rag_value),
            label = stringResource(R.string.profile_stat_rag_label),
            valueColor = Accent,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun ProfileStatTile(
    value: String,
    label: String,
    valueColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.buttonLarge,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.buttonLarge)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.buttonLarge)
            .padding(12.dp),
    ) {
        Text(
            text = value,
            style = SapaMartTextStyles.statValue,
            color = valueColor,
            textAlign = TextAlign.Center,
        )
        Text(
            text = label,
            style = SapaMartTextStyles.metaMedium,
            color = Muted,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun AiPreferenceCard(
    aiMemoryEnabled: Boolean,
    onToggleAiMemory: () -> Unit,
    onOpenChat: () -> Unit,
) {
    val testInteraction = remember { MutableInteractionSource() }
    val isTestPressed by testInteraction.collectIsPressedAsState()
    val testScale by animateFloatAsState(
        targetValue = if (isTestPressed) SapaMartMotion.PRESS_SCALE_LARGE else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "testChatBtnScale",
    )
    val testBg by animateColorAsState(
        targetValue = if (isTestPressed) SurfaceTint else SurfaceTintSubtle,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "testChatBtnBg",
    )

    ProfileSectionCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(SapaMartCustomShapes.buttonSmall)
                        .background(SurfaceTint),
                ) {
                    SapaBotMascot(size = MascotSize.Xs)
                }

                Column {
                    Text(
                        text = stringResource(R.string.profile_ai_pref_title),
                        style = SapaMartTextStyles.cardSectionTitle,
                        color = Ink,
                    )
                    Text(
                        text = stringResource(R.string.profile_ai_pref_subtitle),
                        style = SapaMartTextStyles.helper,
                        color = Muted,
                    )
                }
            }

            ProfileToggleSwitch(
                checked = aiMemoryEnabled,
                onToggle = onToggleAiMemory,
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 40.dp)
                .graphicsLayer {
                    scaleX = testScale
                    scaleY = testScale
                }
                .clip(SapaMartCustomShapes.buttonSmall)
                .background(testBg)
                .clickable(
                    interactionSource = testInteraction,
                    indication = null,
                    role = Role.Button,
                    onClick = onOpenChat,
                )
                .padding(vertical = 9.dp, horizontal = 12.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.Sparkles,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = stringResource(R.string.profile_ai_test_cta),
                style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Bold),
                color = Primary,
            )
        }
    }
}

@Composable
private fun ProfileToggleSwitch(
    checked: Boolean,
    onToggle: () -> Unit,
) {
    val switchDescription = stringResource(R.string.profile_ai_switch_cd)
    val trackColor by animateColorAsState(
        targetValue = if (checked) Success else TrackOff,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "profileSwitchTrack",
    )
    val knobOffset by animateDpAsState(
        targetValue = if (checked) SapaMartMotion.toggleKnobTravel else 0.dp,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "profileSwitchKnob",
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .defaultMinSize(
                minWidth = SapaMartSpacing.minTouchTarget,
                minHeight = SapaMartSpacing.minTouchTarget,
            )
            .semantics { contentDescription = switchDescription }
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Switch,
                onClick = onToggle,
            ),
    ) {
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .size(width = 44.dp, height = 24.dp)
                .clip(CircleShape)
                .background(trackColor)
                .padding(2.dp),
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(knobOffset.roundToPx(), 0) }
                    .size(20.dp)
                    .shadow(
                        elevation = 2.dp,
                        shape = CircleShape,
                        ambientColor = ShadowInk.copy(alpha = 0.14f),
                        spotColor = ShadowInk.copy(alpha = 0.14f),
                    )
                    .clip(CircleShape)
                    .background(SurfaceWhite),
            )
        }
    }
}

@Composable
private fun ProfileCustomizationCard(
    draftApp: String,
    draftUser: String,
    savedToast: Boolean,
    onDraftAppChange: (String) -> Unit,
    onDraftUserChange: (String) -> Unit,
    onSave: () -> Unit,
) {
    val saveInteraction = remember { MutableInteractionSource() }
    val isSavePressed by saveInteraction.collectIsPressedAsState()
    val saveScale by animateFloatAsState(
        targetValue = if (isSavePressed && !savedToast) SapaMartMotion.PRESS_SCALE_LARGE else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "profileSaveScale",
    )
    val saveBg by animateColorAsState(
        targetValue = when {
            savedToast -> Success
            isSavePressed -> PrimaryDark
            else -> Primary
        },
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "profileSaveBg",
    )

    ProfileSectionCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.Sliders,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = stringResource(R.string.profile_custom_title),
                style = SapaMartTextStyles.cardSectionTitle,
                color = Ink,
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            ProfileInputField(
                label = stringResource(R.string.profile_custom_app_label),
                value = draftApp,
                onValueChange = onDraftAppChange,
                modifier = Modifier.weight(1f),
            )
            ProfileInputField(
                label = stringResource(R.string.profile_custom_user_label),
                value = draftUser,
                onValueChange = onDraftUserChange,
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
                .graphicsLayer {
                    scaleX = saveScale
                    scaleY = saveScale
                }
                .clip(SapaMartCustomShapes.buttonSmall)
                .background(saveBg)
                .clickable(
                    interactionSource = saveInteraction,
                    indication = null,
                    role = Role.Button,
                    onClick = onSave,
                )
                .padding(vertical = 10.dp, horizontal = 12.dp),
        ) {
            AnimatedContent(
                targetState = savedToast,
                transitionSpec = {
                    (scaleIn(tween(160)) + fadeIn(tween(160)))
                        .togetherWith(scaleOut(tween(120)) + fadeOut(tween(120)))
                },
                label = "profileSaveContent",
            ) { saved ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    if (saved) {
                        Icon(
                            imageVector = SapaMartIcons.Check,
                            contentDescription = null,
                            tint = SurfaceWhite,
                            modifier = Modifier.size(14.dp),
                        )
                    }
                    Text(
                        text = stringResource(
                            if (saved) R.string.profile_saved_toast else R.string.profile_save_cta,
                        ),
                        style = SapaMartTextStyles.bodySmallBold,
                        color = SurfaceWhite,
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isFocused by remember { mutableStateOf(false) }
    val borderColor by animateColorAsState(
        targetValue = if (isFocused) Primary else BorderInputFocus,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "profileInputBorder",
    )

    Column(modifier = modifier) {
        Text(
            text = label,
            style = SapaMartTextStyles.metaSemiBold,
            color = Muted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
                .clip(SapaMartCustomShapes.chipSmall)
                .background(SurfaceSoftAlt)
                .border(width = 1.dp, color = borderColor, shape = SapaMartCustomShapes.chipSmall)
                .padding(horizontal = 12.dp),
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = SapaMartTextStyles.bodySmallSemiBold.copy(color = Ink),
                cursorBrush = SolidColor(Primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged { isFocused = it.isFocused },
            )
        }
    }
}

@Composable
private fun AccountMenuSection() {
    val menuItems = remember {
        listOf(
            ProfileMenuItem(
                icon = SapaMartIcons.MapPin,
                titleRes = R.string.profile_menu_address_title,
                subtitleRes = R.string.profile_menu_address_sub,
            ),
            ProfileMenuItem(
                icon = SapaMartIcons.CreditCard,
                titleRes = R.string.profile_menu_payment_title,
                subtitleRes = R.string.profile_menu_payment_sub,
            ),
            ProfileMenuItem(
                icon = SapaMartIcons.BookOpenCheck,
                titleRes = R.string.profile_menu_rag_title,
                subtitleRes = R.string.profile_menu_rag_sub,
            ),
            ProfileMenuItem(
                icon = SapaMartIcons.Bell,
                titleRes = R.string.profile_menu_notif_title,
                subtitleRes = R.string.profile_menu_notif_sub,
            ),
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.contentCard,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.contentCard)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.contentCard)
            .padding(8.dp),
    ) {
        menuItems.forEachIndexed { index, item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    val iconShape = SapaMartCustomShapes.profileMenuIcon
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(iconShape)
                            .background(SurfaceTintSubtle),
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = null,
                            tint = Primary,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(item.titleRes),
                            style = SapaMartTextStyles.bodySmallSemiBold,
                            color = Ink,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = stringResource(item.subtitleRes),
                            style = SapaMartTextStyles.meta,
                            color = Muted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                Icon(
                    imageVector = SapaMartIcons.ChevronRight,
                    contentDescription = null,
                    tint = Muted,
                    modifier = Modifier.size(16.dp),
                )
            }
            if (index < menuItems.lastIndex) {
                HorizontalDivider(thickness = 1.dp, color = DividerSoft)
            }
        }
    }
}

@Composable
private fun ProfileSectionCard(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.contentCard,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.contentCard)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.contentCard)
            .padding(16.dp),
    ) {
        content()
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ProfileScreenPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            ProfileScreen(
                appName = "SapaMart",
                userName = "Nadia",
                totalOrders = 3,
                totalChats = 3,
                aiMemoryEnabled = true,
                onToggleAiMemory = {},
                onUpdateProfile = { _, _ -> },
                onOpenChat = {},
            )
        }
    }
}
