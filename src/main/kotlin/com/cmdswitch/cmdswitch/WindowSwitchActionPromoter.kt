package com.cmdswitch.cmdswitch

import com.intellij.openapi.actionSystem.ActionPromoter
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.DataContext

/**
 * Promotes our window-switch actions to execute before default tool window actions
 * when they share the same keyboard shortcut.
 */
class WindowSwitchActionPromoter : ActionPromoter {
    override fun promote(actions: List<AnAction>, context: DataContext): List<AnAction> {
        // Find our actions and move them to the front
        val ourActions = actions.filter { it is SwitchWindowAction }
        val otherActions = actions.filter { it !is SwitchWindowAction }
        
        return if (ourActions.isNotEmpty()) {
            ourActions + otherActions
        } else {
            actions
        }
    }
}

