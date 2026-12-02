package dev.kevin.kevtemoin.di

import dev.kevin.kevtemoin.data.repository.ProgressRepositoryImpl
import dev.kevin.kevtemoin.data.time.SystemCalendar
import dev.kevin.kevtemoin.domain.repository.Calendar
import dev.kevin.kevtemoin.domain.repository.ProgressRepository
import dev.kevin.kevtemoin.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevtemoin.domain.usecase.RecordDailyWinUseCase
import dev.kevin.kevtemoin.domain.usecase.RecordWinUseCase
import dev.kevin.kevtemoin.domain.usecase.ResetProgressUseCase
import dev.kevin.kevtemoin.domain.usecase.SaveDailyRunUseCase
import dev.kevin.kevtemoin.domain.usecase.SaveRunUseCase
import dev.kevin.kevtemoin.domain.usecase.TodayUseCase
import dev.kevin.kevtemoin.domain.usecase.UpdateSettingsUseCase
import dev.kevin.kevtemoin.game.GameDeps
import dev.kevin.kevtemoin.game.GameMode
import dev.kevin.kevtemoin.presentation.AppConfig
import dev.kevin.kevtemoin.presentation.AppController
import dev.kevin.kevtemoin.presentation.GameClock
import dev.kevin.kevtemoin.presentation.album.AlbumViewModel
import dev.kevin.kevtemoin.presentation.feedback.GameFeedback
import dev.kevin.kevtemoin.presentation.game.GameViewModel
import dev.kevin.kevtemoin.presentation.home.HomeViewModel
import dev.kevin.kevtemoin.presentation.navigation.AppNavigator
import dev.kevin.kevtemoin.presentation.settings.SettingsViewModel
import dev.kevin.kevtemoin.scene.Timing
import dev.kevin.kit.i18n.LanguagePreference
import dev.kevin.kit.ui.PlatformServices
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/** Services du système fournis par la plateforme (stockage, vibrations, sons) et réglages de lancement. */
fun platformModule(
    services: PlatformServices,
    config: AppConfig,
): Module =
    module {
        single { services }
        single { services.store }
        single { LanguagePreference(services.store) }
        single { services.haptics }
        single { services.sounds }
        single { config }
    }

val dataModule: Module =
    module {
        single<ProgressRepository> { ProgressRepositoryImpl(get()) }
        single<Calendar> { SystemCalendar() }
    }

val domainModule: Module =
    module {
        factory { ObserveProgressUseCase(get()) }
        factory { SaveRunUseCase(get()) }
        factory { SaveDailyRunUseCase(get()) }
        factory { RecordWinUseCase(get()) }
        factory { RecordDailyWinUseCase(get()) }
        factory { UpdateSettingsUseCase(get()) }
        factory { ResetProgressUseCase(get()) }
        factory { TodayUseCase(get()) }
    }

val presentationModule: Module =
    module {
        single { AppNavigator() }
        single { GameClock() }
        single {
            val progress = get<ObserveProgressUseCase>()
            GameFeedback(get(), get()) { progress().value.settings }
        }
        single { AppController(get(), get(), get()) }
        factory {
            val clock = get<GameClock>()
            GameDeps(
                observeProgress = get(),
                saveRun = get(),
                saveDailyRun = get(),
                recordWin = get(),
                recordDailyWin = get(),
                feedback = get<GameFeedback>(),
                timing = if (get<AppConfig>().fast) Timing.INSTANT else Timing(),
                clock = clock::now,
            )
        }
        viewModel { HomeViewModel(get(), get(), get(), get()) }
        viewModel { SettingsViewModel(get(), get(), get(), get(), get()) }
        viewModel { AlbumViewModel(get(), get()) }
        viewModel { (mode: GameMode) -> GameViewModel(mode, get(), get(), get(), get()) }
    }

/** Tous les modules de l'appli. */
fun appModules(
    services: PlatformServices,
    config: AppConfig,
): List<Module> = listOf(platformModule(services, config), dataModule, domainModule, presentationModule)
