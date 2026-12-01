package dev.kevin.kevtemoin.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.kevin.kevtemoin.game.GameController
import dev.kevin.kevtemoin.game.GameDeps
import dev.kevin.kevtemoin.game.GameEvent
import dev.kevin.kevtemoin.game.GameMode
import dev.kevin.kevtemoin.game.GameUiState
import dev.kevin.kevtemoin.game.Overlay
import dev.kevin.kevtemoin.presentation.GameClock
import dev.kevin.kevtemoin.presentation.feedback.GameFeedback
import dev.kevin.kevtemoin.presentation.navigation.AppNavigator
import dev.kevin.kevtemoin.presentation.navigation.Route
import dev.kevin.kevtemoin.scene.BoardScene
import kotlinx.coroutines.flow.StateFlow

/** Une partie à l'écran : le déroulé vit dans [GameController] (Kotlin pur), ici la navigation. */
class GameViewModel(
    mode: GameMode,
    deps: GameDeps,
    private val navigator: AppNavigator,
    private val feedback: GameFeedback,
    private val clock: GameClock,
) : ViewModel() {
    private val controller = GameController(mode, deps, viewModelScope)

    val state: StateFlow<GameUiState> = controller.state

    val scene: BoardScene get() = controller.scene

    fun now(): Long = clock.now()

    fun onEvent(event: GameEvent) {
        when (event) {
            GameEvent.NextClicked -> next()
            GameEvent.HomeClicked -> navigator.home()
            else -> controller.onEvent(event)
        }
    }

    /** Retour système : ouvre la pause, ou la referme. */
    fun onBack() {
        when (state.value.overlay) {
            Overlay.None -> controller.onEvent(GameEvent.PauseClicked)
            Overlay.Pause -> controller.onEvent(GameEvent.ResumeClicked)
            else -> navigator.home()
        }
    }

    fun starShown(index: Int) = feedback.star(index)

    fun chestShown() = feedback.chest()

    private fun next() {
        val mode = controller.mode
        if (mode is GameMode.Route && state.value.overlay is Overlay.Won) {
            navigator.replace(Route.Game(GameMode.Route(mode.number + 1)))
        } else {
            navigator.home()
        }
    }
}
