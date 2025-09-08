package com.adamglin.workflowapi

class TaskManager {
    private val tasks = mutableListOf<Task>()

    fun removeCompletedTasks() {
        tasks.removeIf { !it.isActive }
    }

    fun getAllTasks(): List<Task> {
        return tasks
    }

    fun getTaskById(id: Int): Task? {
        return tasks.getOrNull(id)
    }

    fun addTask(task: Task?) {
        if (task != null) {
            tasks.add(task)
        }
    }

    fun getActiveTasksPercentage(): Double {
        val activeCount = tasks.count { it.isActive }
        return activeCount.toDouble() / tasks.size
    }
}

data class Task(val name: String, val isActive: Boolean, val priority: Int)