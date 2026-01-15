package com.taskmanagement.tasks

import com.taskmanagement.repository.TaskRepository

class TaskService(
    private val repo: TaskRepository = TaskRepository()
) {

    fun createTask(
        title: String,
        description: String?,
        userId: Int
    ) = repo.create(title, description, userId)

    fun getMyTasks(userId: Int) =
        repo.findByUser(userId)

    fun updateTask(
        taskId: Int,
        userId: Int,
        request: UpdateTaskRequest
    ) {
        if (!repo.findByIdAndUser(taskId, userId)) {
            throw IllegalAccessException("Not allowed")
        }

        repo.update(
            taskId,
            request.title,
            request.description,
            request.completed
        )
    }

    fun deleteTask(taskId: Int, userId: Int) {
        if (!repo.findByIdAndUser(taskId, userId)) {
            throw IllegalAccessException("Not allowed")
        }

        repo.delete(taskId)
    }

}
