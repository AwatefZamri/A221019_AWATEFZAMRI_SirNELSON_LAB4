package viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import data.Action

class ActionViewModel : ViewModel() {
    var actions = mutableStateListOf<Action>()

    var selectedAction by mutableStateOf<Action?>(null)
        private set

    fun selectAction(action: Action) {
        selectedAction = action
    }

    fun confirmSelectedAction() {
        selectedAction?.let { actions.add(it) }
    }

    fun addAction(action: Action) {
        actions.add(action)
    }

    fun removeLastAction() {
        if (actions.isNotEmpty()) {
            actions.removeAt(actions.lastIndex)
        }
    }
}