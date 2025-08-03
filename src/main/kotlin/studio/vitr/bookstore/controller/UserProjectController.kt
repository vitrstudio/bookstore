package studio.vitr.bookstore.controller

import org.springframework.web.bind.annotation.*
import studio.vitr.bookstore.adapter.ProjectAdapter
import studio.vitr.bookstore.constants.Properties.USER
import studio.vitr.bookstore.errors.NotFound
import studio.vitr.bookstore.model.api.ProjectRequest
import studio.vitr.bookstore.model.api.ProjectResponse
import studio.vitr.bookstore.service.ProjectService
import studio.vitr.bookstore.service.UserService
import java.util.*

@RestController
@RequestMapping("/users/{userId}/projects")
class UserProjectController(
    private val userService: UserService,
    private val projectService: ProjectService,
    private val projectAdapter: ProjectAdapter,
) {

    @GetMapping
    fun getProjects(@PathVariable userId: UUID)= projectService.getByUserId(userId)
        .map { projectAdapter.toProjectResponse(it) }

    @PostMapping
    fun createProject(
        @PathVariable userId: UUID,
        @RequestBody request: ProjectRequest,
    ): ProjectResponse {
        val user = userService.get(userId) ?: throw NotFound(USER, userId.toString())
        return projectService.create(user, request)
            .let { projectAdapter.toProjectResponse(it) }
    }

    @DeleteMapping("/{projectId}")
    fun deleteProject(
        @PathVariable userId: UUID,
        @PathVariable projectId: UUID
    ) = projectService.delete(projectId)
}