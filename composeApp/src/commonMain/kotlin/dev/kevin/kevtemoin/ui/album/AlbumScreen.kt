package dev.kevin.kevtemoin.ui.album

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.kevin.kevtemoin.domain.campaign.Campaign
import dev.kevin.kevtemoin.presentation.album.AlbumUiState
import dev.kevin.kevtemoin.presentation.album.AlbumViewModel
import dev.kevin.kevtemoin.presentation.album.StageCard
import dev.kevin.kevtemoin.resources.Res
import dev.kevin.kevtemoin.resources.album_best_streak
import dev.kevin.kevtemoin.resources.album_beyond
import dev.kevin.kevtemoin.resources.album_locked
import dev.kevin.kevtemoin.resources.album_progress
import dev.kevin.kevtemoin.resources.album_stamp_done
import dev.kevin.kevtemoin.resources.album_stamp_todo
import dev.kevin.kevtemoin.resources.album_title
import dev.kevin.kevtemoin.resources.back
import dev.kevin.kevtemoin.resources.stars
import dev.kevin.kevtemoin.ui.components.MenuScaffold
import dev.kevin.kevtemoin.ui.components.ProgressPill
import dev.kevin.kevtemoin.ui.components.TemoinIcons
import dev.kevin.kevtemoin.ui.text.stageName
import dev.kevin.kevtemoin.ui.theme.Dimens
import dev.kevin.kevtemoin.ui.theme.Spacing
import dev.kevin.kevtemoin.ui.theme.TemoinColors
import dev.kevin.kevtemoin.ui.theme.TemoinTheme
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AlbumScreen(viewModel: AlbumViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    AlbumScreenContent(state, viewModel::onBack)
}

/** Le carnet d’enquêtes : une page par quartier, tamponnée quand ses dix affaires sont résolues. */
@Composable
fun AlbumScreenContent(
    state: AlbumUiState,
    onBack: () -> Unit,
) {
    MenuScaffold(stringResource(Res.string.album_title), stringResource(Res.string.back), onBack, "ecran-carnet") {
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(bottom = Spacing.xl),
            verticalArrangement = Arrangement.spacedBy(Spacing.m),
        ) {
            Text(
                pluralStringResource(Res.plurals.stars, state.stars, state.stars) + " · " +
                    pluralStringResource(Res.plurals.album_best_streak, state.bestStreak, state.bestStreak),
                style = TemoinTheme.type.bodyStrong,
            )
            state.stages.forEach { Stage(it) }
            if (state.beyond > 0) {
                Text(pluralStringResource(Res.plurals.album_beyond, state.beyond, state.beyond), style = TemoinTheme.type.body)
            }
        }
    }
}

@Composable
private fun Stage(card: StageCard) {
    val reached = card.won > 0 || card.current
    val shape = RoundedCornerShape(Dimens.cardRadius)
    Row(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (reached) TemoinColors.Paper else TemoinColors.CreamDeep)
            .border(Dimens.border, if (card.current) TemoinColors.Action else TemoinColors.Line, shape)
            .padding(Spacing.m)
            .testTag("quartier-${card.index}"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.m),
    ) {
        Stamp(card)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            Text(stringResource(stageName(card.index)), style = TemoinTheme.type.heading)
            if (reached) {
                ProgressPill(card.won / Campaign.STAGE.toFloat(), Modifier.fillMaxWidth())
                Text(
                    stringResource(Res.string.album_progress, card.won, Campaign.STAGE) + " · " +
                        pluralStringResource(Res.plurals.stars, card.stars, card.stars),
                    style = TemoinTheme.type.label,
                )
            } else {
                Text(stringResource(Res.string.album_locked, card.index * Campaign.STAGE + 1), style = TemoinTheme.type.label)
            }
        }
    }
}

/** Le tampon du quartier : une loupe à l'encre de sa couleur une fois gagné, un cadenas sinon. */
@Composable
private fun Stamp(card: StageCard) {
    val ink = Color(STAMP_INKS[card.index % STAMP_INKS.size])
    val label = stringResource(if (card.stamped) Res.string.album_stamp_done else Res.string.album_stamp_todo)
    Box(Modifier.size(Dimens.stamp).semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
        if (card.stamped) {
            Canvas(Modifier.size(Dimens.stamp).rotate(STAMP_TILT).clearAndSetSemantics {}) {
                val r = size.minDimension / 2
                val c = Offset(size.width / 2, size.height / 2)
                drawCircle(ink, r * OUTER, c, style = Stroke(r * RING))
                drawCircle(ink, r * INNER, c, style = Stroke(r * THIN))
                // La loupe de l'inspectrice.
                val lens = Offset(c.x - r * LENS_SHIFT, c.y - r * LENS_SHIFT)
                drawCircle(ink, r * LENS, lens, style = Stroke(r * RING))
                val from = Offset(lens.x + r * LENS * DIAG, lens.y + r * LENS * DIAG)
                drawLine(ink, from, Offset(c.x + r * HANDLE, c.y + r * HANDLE), r * RING * HANDLE_WIDTH)
            }
        } else {
            Icon(TemoinIcons.Lock, contentDescription = null, tint = TemoinColors.InkFaint, modifier = Modifier.size(Dimens.icon))
        }
    }
}

private val STAMP_INKS = listOf(0xFFB5602F, 0xFF4F6B70, 0xFFC0587A, 0xFF3D7A3A, 0xFF2F6FA8, 0xFF5A3D8C)
private const val STAMP_TILT = -12f
private const val LENS = 0.26f
private const val LENS_SHIFT = 0.1f
private const val DIAG = 0.7071f
private const val HANDLE = 0.42f
private const val HANDLE_WIDTH = 1.4f
private const val OUTER = 0.9f
private const val INNER = 0.72f
private const val RING = 0.1f
private const val THIN = 0.04f
