package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.audio.rememberVietnameseSpeaker
import com.example.model.PracticeSkill
import com.example.ui.components.UnlockPackageDialog
import com.example.ui.screens.ExamRunnerScreen
import com.example.ui.screens.ExamsHomeScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.RhymesAndProgressScreen
import com.example.ui.screens.SkillPracticeScreen
import com.example.ui.theme.TiengViet1Theme
import com.example.viewmodel.StudyViewModel

private const val ROUTE_EXAMS = "exams_home"
private const val ROUTE_PRACTICE = "practice_hub"
private const val ROUTE_RHYMES = "rhymes_and_progress"
private const val ROUTE_EXAM_DETAIL = "exam_runner/{examId}"
private const val ROUTE_SKILL_PRACTICE = "skill_practice/{skillName}"

private data class TopDestination(
  val route: String,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val tag: String,
)

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      TiengViet1Theme {
        TiengViet1App()
      }
    }
  }
}

@Composable
fun TiengViet1App(studyViewModel: StudyViewModel = viewModel()) {
  val uiState by studyViewModel.homeUiState.collectAsStateWithLifecycle()
  val speaker = rememberVietnameseSpeaker(slowMode = uiState.prefs.slowSpeechMode)
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = navBackStackEntry?.destination
  var showUnlockModal by remember { mutableStateOf(false) }

  if (showUnlockModal) {
    UnlockPackageDialog(
      deviceCode = uiState.prefs.deviceCode,
      isUnlocked = uiState.prefs.isUnlocked,
      onTryActivate = studyViewModel::tryActivateCode,
      onDismiss = { showUnlockModal = false },
    )
  }

  val topDestinations =
    listOf(
      TopDestination(
        route = ROUTE_EXAMS,
        labelRes = R.string.nav_exams,
        selectedIcon = Icons.Rounded.Description,
        unselectedIcon = Icons.Outlined.Description,
        tag = "tab_exams",
      ),
      TopDestination(
        route = ROUTE_PRACTICE,
        labelRes = R.string.nav_practice,
        selectedIcon = Icons.Rounded.Extension,
        unselectedIcon = Icons.Outlined.Extension,
        tag = "tab_practice",
      ),
      TopDestination(
        route = ROUTE_RHYMES,
        labelRes = R.string.nav_rhymes,
        selectedIcon = Icons.Rounded.AutoStories,
        unselectedIcon = Icons.Outlined.AutoStories,
        tag = "tab_rhymes",
      ),
    )

  val topRoutes = setOf(ROUTE_EXAMS, ROUTE_PRACTICE, ROUTE_RHYMES)
  val showTopChrome = currentDestination?.route in topRoutes || currentDestination == null

  fun navigateTopLevel(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useRail = maxWidth >= 700.dp

    Scaffold(
      contentWindowInsets = if (showTopChrome) WindowInsets.safeDrawing else WindowInsets(0, 0, 0, 0),
      bottomBar = {
        if (showTopChrome && !useRail) {
          NavigationBar(windowInsets = WindowInsets.navigationBars) {
            topDestinations.forEach { dest ->
              val selected =
                currentDestination?.hierarchy?.any { it.route == dest.route } == true
              val label = stringResource(dest.labelRes)
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTopLevel(dest.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(label) },
                modifier = Modifier.testTag(dest.tag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (showTopChrome && useRail) {
          NavigationRail {
            topDestinations.forEach { dest ->
              val selected =
                currentDestination?.hierarchy?.any { it.route == dest.route } == true
              val label = stringResource(dest.labelRes)
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTopLevel(dest.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(label) },
                modifier = Modifier.testTag(dest.tag),
              )
            }
          }
        }

        Box(modifier = Modifier.weight(1f).fillMaxSize()) {
          NavHost(navController = navController, startDestination = ROUTE_EXAMS) {
            composable(ROUTE_EXAMS) {
              ExamsHomeScreen(
                uiState = uiState,
                onSelectFilter = studyViewModel::setFilter,
                onOpenExam = { id ->
                  if (uiState.prefs.isExamUnlocked(id)) {
                    navController.navigate("exam_runner/$id")
                  } else {
                    showUnlockModal = true
                  }
                },
                onOpenActivationModal = { showUnlockModal = true },
              )
            }

            composable(ROUTE_PRACTICE) {
              PracticeHubScreen(
                isUnlocked = uiState.prefs.isUnlocked,
                onOpenSkill = { skill ->
                  navController.navigate("skill_practice/${skill.name}")
                },
                onOpenActivationModal = { showUnlockModal = true },
              )
            }

            composable(ROUTE_RHYMES) {
              RhymesAndProgressScreen(
                prefs = uiState.prefs,
                speaker = speaker,
                onToggleSlowSpeech = studyViewModel::setSlowSpeechMode,
                onResetProgress = studyViewModel::resetAllProgress,
              )
            }

            composable(
              route = ROUTE_EXAM_DETAIL,
              arguments = listOf(navArgument("examId") { type = NavType.IntType }),
            ) { backStackEntry ->
              val examId = backStackEntry.arguments?.getInt("examId") ?: 1
              if (!uiState.prefs.isExamUnlocked(examId)) {
                LaunchedEffect(examId) {
                  showUnlockModal = true
                  navController.popBackStack()
                }
              } else {
                ExamRunnerScreen(
                  examId = examId,
                  speaker = speaker,
                  onSaveScore = studyViewModel::recordExamScore,
                  onNavigateBack = { navController.popBackStack() },
                )
              }
            }

            composable(
              route = ROUTE_SKILL_PRACTICE,
              arguments = listOf(navArgument("skillName") { type = NavType.StringType }),
            ) { backStackEntry ->
              val skillName = backStackEntry.arguments?.getString("skillName") ?: PracticeSkill.FILL_BLANK.name
              val skill =
                runCatching { PracticeSkill.valueOf(skillName) }
                  .getOrDefault(PracticeSkill.FILL_BLANK)
              SkillPracticeScreen(
                skill = skill,
                isUnlocked = uiState.prefs.isUnlocked,
                speaker = speaker,
                onNavigateBack = { navController.popBackStack() },
              )
            }
          }
        }
      }
    }
  }
}
