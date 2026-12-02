package dev.kevin.kevtemoin.ui.game

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import dev.kevin.kevtemoin.domain.model.Status
import dev.kevin.kevtemoin.game.GameUiState
import dev.kevin.kevtemoin.resources.Res
import dev.kevin.kevtemoin.resources.witness_accuse
import dev.kevin.kevtemoin.resources.witness_cleared
import dev.kevin.kevtemoin.resources.witness_liar
import dev.kevin.kevtemoin.resources.witness_quote
import dev.kevin.kevtemoin.resources.witness_says
import dev.kevin.kevtemoin.resources.witness_state_cleared
import dev.kevin.kevtemoin.resources.witness_state_liar
import dev.kevin.kevtemoin.resources.witness_state_ready
import dev.kevin.kevtemoin.scene.BadgeShape
import dev.kevin.kevtemoin.scene.CaseScene
import dev.kevin.kevtemoin.scene.badgeShape
import dev.kevin.kevtemoin.ui.components.LocalUiFeedback
import dev.kevin.kevtemoin.ui.text.letters
import dev.kevin.kevtemoin.ui.text.lexicon
import dev.kevin.kevtemoin.ui.theme.Dimens
import dev.kevin.kevtemoin.ui.theme.Spacing
import dev.kevin.kevtemoin.ui.theme.TemoinColors
import dev.kevin.kevtemoin.ui.theme.TemoinTheme
import org.jetbrains.compose.resources.stringResource

/**
 * Les témoins et leurs phrases, sous la photo. Toucher une carte, c'est accuser ce témoin ; une fois
 * le détail trouvé, les cartes passent à l'indigo de l'action. Le menteur démasqué reçoit le tampon.
 */
@Composable
fun WitnessPanel(
    state: GameUiState,
    scene: CaseScene,
    frame: Long,
    onAccuse: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val ready = state.game.found != null && state.game.status == Status.PLAYING
    val words = lexicon()
    val initials = words.initials(state.witnesses.map { it.who })
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
        state.witnesses.forEachIndexed { w, card ->
            val pose = scene.cardPose(w, frame)
            val wrong = state.game.status == Status.LOST && state.game.accused == w
            WitnessCardView(
                w = w,
                said = Said(words.name(card.who), initials[w], words.render(card.claim)),
                ready = ready,
                liar = state.liar == w,
                wrong = wrong,
                shake = pose.shake,
                stamp = pose.stamp,
                onAccuse = onAccuse,
            )
        }
    }
}

@Suppress("LongParameterList", "LongMethod")
@Composable
private fun WitnessCardView(
    w: Int,
    said: Said,
    ready: Boolean,
    liar: Boolean,
    wrong: Boolean,
    shake: Float,
    stamp: Float,
    onAccuse: (Int) -> Unit,
) {
    val feedback = LocalUiFeedback.current
    val density = LocalDensity.current
    val says = stringResource(Res.string.witness_says, said.name, said.claim)
    val status =
        when {
            liar -> stringResource(Res.string.witness_state_liar)
            wrong -> stringResource(Res.string.witness_state_cleared)
            ready -> stringResource(Res.string.witness_state_ready)
            else -> ""
        }
    val shape = RoundedCornerShape(Dimens.cardRadius)
    Box(
        Modifier
            .fillMaxWidth()
            .graphicsLayer { translationX = shake * with(density) { Spacing.m.toPx() } }
            .clip(shape)
            .background(TemoinColors.Paper)
            .border(Dimens.border, if (ready) TemoinColors.Action else TemoinColors.Line, shape)
            .testTag("temoin-$w")
            .semantics {
                contentDescription = says
                if (status.isNotEmpty()) stateDescription = status
            }.clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
            ) {
                feedback()
                onAccuse(w)
            },
    ) {
        Row(
            Modifier.heightIn(min = Dimens.witnessCard).padding(horizontal = Spacing.m, vertical = Spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.m),
        ) {
            WitnessBadge(w, said.initial, Dimens.badge)
            Column(Modifier.weight(1f).clearAndSetSemantics {}) {
                Text(said.name, style = TemoinTheme.type.bodyStrong)
                Text(
                    stringResource(Res.string.witness_quote, said.claim),
                    style = TemoinTheme.type.body,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            when {
                wrong -> Tag(stringResource(Res.string.witness_cleared), TemoinColors.CreamDeep, TemoinColors.Ink)
                ready && !liar -> Tag(stringResource(Res.string.witness_accuse), TemoinColors.Action, TemoinColors.White)
            }
        }
        if (stamp >= 0f) {
            val s = STAMP_FROM - (STAMP_FROM - 1f) * stamp
            Text(
                stringResource(Res.string.witness_liar),
                style = TemoinTheme.type.heading.copy(color = TemoinColors.Danger, fontWeight = FontWeight.Bold),
                modifier =
                    Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = Spacing.m)
                        .graphicsLayer {
                            scaleX = s
                            scaleY = s
                            rotationZ = STAMP_TILT
                            alpha = stamp.coerceIn(0f, 1f)
                        }.border(Dimens.border, TemoinColors.Danger, RoundedCornerShape(Spacing.xs))
                        .padding(horizontal = Spacing.s, vertical = Spacing.xxs)
                        .clearAndSetSemantics {},
            )
        }
    }
}

@Composable
private fun Tag(
    text: String,
    background: Color,
    color: Color,
) {
    Text(
        text,
        style = TemoinTheme.type.label.copy(color = color),
        modifier =
            Modifier
                .clip(CircleShape)
                .background(background)
                .padding(horizontal = Spacing.s, vertical = Spacing.xxs)
                .clearAndSetSemantics {},
    )
}

/** Badge d'un témoin : sa forme, sa couleur et son initiale (la couleur n'est jamais seule). */
@Composable
fun WitnessBadge(
    w: Int,
    initial: String,
    size: Dp,
    modifier: Modifier = Modifier,
) {
    Box(modifier.size(size).clearAndSetSemantics {}, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val edge = Dimens.border.toPx()
            val color = TemoinColors.badge(w)
            when (badgeShape(w)) {
                BadgeShape.CIRCLE -> {
                    drawCircle(TemoinColors.Ink, this.size.minDimension / 2)
                    drawCircle(color, this.size.minDimension / 2 - edge)
                }
                BadgeShape.SQUARE -> {
                    val r = CornerRadius(this.size.minDimension * SQUARE_ROUND)
                    drawRoundRect(TemoinColors.Ink, cornerRadius = r)
                    drawRoundRect(color, Offset(edge, edge), Size(this.size.width - 2 * edge, this.size.height - 2 * edge), r)
                }
                BadgeShape.DIAMOND -> {
                    fun diamond(inset: Float) =
                        Path().apply {
                            moveTo(this@Canvas.size.width / 2, inset)
                            lineTo(this@Canvas.size.width - inset, this@Canvas.size.height / 2)
                            lineTo(this@Canvas.size.width / 2, this@Canvas.size.height - inset)
                            lineTo(inset, this@Canvas.size.height / 2)
                            close()
                        }
                    drawPath(diamond(0f), TemoinColors.Ink)
                    drawPath(diamond(edge * DIAMOND_EDGE), color)
                }
            }
        }
        // Plusieurs lettres (« Ко », « Ку ») : un cran plus petit pour tenir dans le badge.
        val type = if (letters(initial) > 1) TemoinTheme.type.label else TemoinTheme.type.heading
        Text(initial, style = type.copy(color = TemoinColors.badgeGlyph(w), fontWeight = FontWeight.Bold), maxLines = 1)
    }
}

/** Une carte de témoin mise en mots : prénom, badge et phrase dans la langue affichée. */
private class Said(
    val name: String,
    val initial: String,
    val claim: String,
)

private const val STAMP_FROM = 1.8f
private const val STAMP_TILT = -12f
private const val SQUARE_ROUND = 0.22f
private const val DIAMOND_EDGE = 1.5f
