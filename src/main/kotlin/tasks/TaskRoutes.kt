package com.taskmanagement.tasks

import com.taskmanagement.auth.userId
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.taskRoutes() {

    val service = TaskService()

    authenticate {
        route("/tasks") {

            post {
                val request = call.receive<CreateTaskRequest>()
                val userId = call.userId()

                val task = service.createTask(
                    title = request.title,
                    description = request.description,
                    userId = userId
                )

                call.respond(task)
            }

            get {
                val userId = call.userId()
                val tasks = service.getMyTasks(userId)
                call.respond(tasks)
            }

            put("/{id}") {
                val taskId = call.parameters["id"]!!.toInt()
                val userId = call.userId()
                val request = call.receive<UpdateTaskRequest>()

                try {
                    service.updateTask(taskId, userId, request)
                    call.respond(HttpStatusCode.OK)
                } catch (e: IllegalAccessException) {
                    call.respond(HttpStatusCode.Forbidden)
                }
            }

            delete("/{id}") {
                val taskId = call.parameters["id"]!!.toInt()
                val userId = call.userId()

                try {
                    service.deleteTask(taskId, userId)
                    call.respond(HttpStatusCode.NoContent)
                } catch (e: IllegalAccessException) {
                    call.respond(HttpStatusCode.Forbidden)
                }
            }

        }
    }
}
