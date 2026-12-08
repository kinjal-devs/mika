package com.wangzan101.mika.capsule

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * MIKA's compact island surface.
 *
 * This is only the visual layer: CapsuleController still owns the overlay window,
 * task lifecycle, voice actions and permission handling.
 */
@Composable
internal fun MikaIslandContent(
    view: CapsuleView.Shown,
    onTap: () -> Unit,
    onStop: () -> Unit,
    onHandBack: () -> Unit,
    modifier: Modifier = Modifier,
    tapLabel: String = CapsuleCopy.describe(view),
    alpha: Float = 1f,
    holding: Boolean = false,
    onSwapSide: (() -> Unit)? = null,
    onSendScreen: (() -> Unit)? = null,
    onTalk: (() -> Unit)? = null,
    talkLabel: String = "",
) {
    val needsAttention = view.kind.needsYou
    val active = view.kind.active
    val accent = when {
        needsAttention -> Color(0xFFFFA34D)
        view.kind == CapsuleKind.Done -> Color(0xFF55D68B)
        view.kind == CapsuleKind.Failed -> Color(0xFFFF6B6B)
        active -> Color(0xFF62B5FF)
        else -> Color(0xFF9299A3)
    }
    val label = when {
        view.kind == CapsuleKind.Idle -> "MIKA"
        view.text.isBlank() -> "MIKA"
        else -> view.text
    }
    val actions = listOfNotNull(
        onSwapSide?.let { CustomAccessibilityAction(CapsuleCopy.SWAP_SIDE) { it(); true } },
        onSendScreen?.let { CustomAccessibilityAction("Send screen") { it(); true } },
        onTalk?.let { CustomAccessibilityAction(talkLabel.ifBlank { "Talk" }) { it(); true } },
    )

    Row(
        modifier = modifier
            .widthIn(min = 116.dp, max = 300.dp)
            .shadow(if (holding) 14.dp else 10.dp, RoundedCornerShape(28.dp))
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xFF080B10))
            .border(
                width = if (holding) 1.5.dp else 1.dp,
                color = if (holding) Color(0xFF62B5FF) else Color.White.copy(alpha = 0.12f),
                shape = RoundedCornerShape(28.dp),
            )
            .clickable(role = Role.Button, onClickLabel = tapLabel, onClick = onTap)
            .semantics {
                contentDescription = CapsuleCopy.describe(view)
                customActions = actions
            }
            .alpha(alpha)
            .animateContentSize()
            .padding(horizontal = 15.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            Modifier
                .size(if (active || needsAttention) 9.dp else 7.dp)
                .clip(CircleShape)
                .background(accent),
        )
        Text(
            text = label,
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
        if (view.kind == CapsuleKind.HandedOver) {
            Text(
                text = "Stop",
                color = Color(0xFFFFA34D),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable(onClick = onStop).padding(start = 2.dp),
            )
            Text(
                text = "Back",
                color = Color.White.copy(alpha = 0.82f),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable(onClick = onHandBack).padding(start = 2.dp),
            )
        }
    }
}
