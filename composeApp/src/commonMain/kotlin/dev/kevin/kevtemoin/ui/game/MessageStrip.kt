package dev.kevin.kevtemoin.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import dev.kevin.kevtemoin.game.GameEvent
import dev.kevin.kevtemoin.game.GameUiState
import dev.kevin.kevtemoin.game.Tone
import dev.kevin.kevtemoin.resources.Res
import dev.kevin.kevtemoin.resources.upcoming
import dev.kevin.kevtemoin.ui.components.TemoinIcons
import dev.kevin.kevtemoin.ui.text.label
import dev.kevin.kevtemoin.ui.text.lexicon
import dev.kevin.kevtemoin.ui.text.text
import dev.kevin.kevtemoin.ui.theme.Dimens
import dev.kevin.kevtemoin.ui.theme.Spacing
import dev.kevin.kevtemoin.ui.theme.TemoinColors
import dev.kevin.kevtemoin.ui.theme.TemoinTheme
import org.jetbrains.compose.resources.stringResource

private class Message(
    val text: String,
    val border: Color,
    val icon: ImageVector?,
    /** Toucher le bandeau d'un indice le referme. */
    val dismiss: Boolean = false,
)

/**
 * Le carnet de l'inspectrice, de hauteur fixe pour que la photo ne bouge jamais : une seule phrase à
 * la fois, la plus utile sur le moment (l'indice demandé, ce que montre le détail touché, la leçon de
 * l'affaire, la nouveauté qui approche). Le bord dit le ton, l'icône aussi : jamais la couleur seule.
 */
@Composable
fun MessageStrip(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val message = messageFor(state)
    Box(
        modifier.fillMaxWidth().height(Dimens.messageStrip).padding(horizontal = Spacing.m, vertical = Spacing.xxs),
        contentAlignment = Alignment.Center,
    ) {
        if (message != null) {
            val shape = RoundedCornerShape(Dimens.cardRadius)
            Row(
                Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(TemoinColors.Paper)
                    .border(Dimens.border, message.border, shape)
                    .then(if (message.dismiss) Modifier.clickable { onEvent(GameEvent.HintDismissed) } else Modifier)
                    .padding(horizontal = Spacing.m, vertical = Spacing.xs)
                    .testTag("conseil")
                    .semantics { liveRegion = LiveRegionMode.Polite },
                horizontalArrangement = Arrangement.spacedBy(Spacing.s),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (message.icon != null) {
                    Icon(message.icon, contentDescription = null, tint = TemoinColors.Ink, modifier = Modifier.size(Dimens.star))
                }
                Text(
                    message.text,
                    style = TemoinTheme.type.bodyStrong.copy(fontSize = NOTE_SIZE.sp, lineHeight = NOTE_LINE.sp),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun messageFor(state: GameUiState): Message? {
    val hint = state.hint
    val note = state.note
    val lesson = state.lesson
    val upcoming = state.upcoming
    val words = lexicon()
    return when {
        hint != null -> Message(words.render(hint.line), TemoinColors.Gold, TemoinIcons.Hint, dismiss = true)
        note != null ->
            when (note.tone) {
                Tone.GOOD -> Message(words.render(note.line), TemoinColors.Gold, TemoinIcons.Check)
                Tone.WARN -> Message(words.render(note.line), TemoinColors.Danger, null)
                Tone.INFO -> Message(words.render(note.line), TemoinColors.Line, null)
            }
        lesson != null -> Message(stringResource(lesson.text), TemoinColors.Gold, null)
        upcoming != null ->
            Message(
                stringResource(Res.string.upcoming, upcoming.level, stringResource(upcoming.label)),
                TemoinColors.Line,
                TemoinIcons.Lock,
            )
        else -> null
    }
}

private const val NOTE_SIZE = 15
private const val NOTE_LINE = 19
