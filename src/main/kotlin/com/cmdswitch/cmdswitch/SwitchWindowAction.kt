package com.cmdswitch.cmdswitch

import com.intellij.ide.impl.ProjectUtil
import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.project.Project
import com.intellij.openapi.project.ProjectManager
import com.intellij.openapi.wm.IdeFocusManager
import com.intellij.openapi.wm.WindowManager
import java.awt.Window

/**
 * Switches to a specific project window based on the action's index.
 * The index (1-9) is extracted from the action ID suffix.
 * Windows are ordered by when they were opened.
 */
class SwitchWindowAction : AnAction(), DumbAware {

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabled = ProjectManager.getInstance().openProjects.isNotEmpty()
    }

    override fun actionPerformed(e: AnActionEvent) {
        val index = extractIndex(ActionManager.getInstance().getId(this)) ?: return
        val projects = ProjectManager.getInstance().openProjects.filter { !it.isDisposed }
        
        if (projects.isEmpty()) return

        // Get target project (clamp to last if index exceeds count)
        val target = projects.getOrElse(index - 1) { projects.last() }
        focusProjectWindow(target)
    }

    private fun focusProjectWindow(project: Project) {
        ProjectUtil.focusProjectWindow(project, true)

        WindowManager.getInstance().getFrame(project)?.let { frame ->
            if (frame is Window) {
                frame.toFront()
                frame.requestFocus()
            }
            IdeFocusManager.getInstance(project).requestFocus(frame, true)
        }
    }

    private fun extractIndex(actionId: String?): Int? {
        return actionId?.takeLastWhile { it.isDigit() }?.toIntOrNull()
    }
}
