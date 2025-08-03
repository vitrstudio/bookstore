package studio.vitr.bookstore.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import studio.vitr.bookstore.adapter.ProjectAdapter
import studio.vitr.bookstore.constants.Properties.USER
import studio.vitr.bookstore.constants.Properties.USER_ID
import studio.vitr.bookstore.errors.MissingExpectedParameter
import studio.vitr.bookstore.service.ProjectService
import studio.vitr.bookstore.service.UserService

@RestController
@RequestMapping("/projects")
class ProjectController(
    private val projectService: ProjectService,
    private val userService: UserService,
    private val projectAdapter: ProjectAdapter,
) {

    @GetMapping
    fun getAll() = projectService
        .getAll()
        .map { Pair(it, userService.get(it.user.id ?: throw MissingExpectedParameter(USER_ID))) }
        .map { Pair(it.first, it.second ?: throw MissingExpectedParameter(USER)) }
        .map { projectAdapter.toProjectWithUserResponse(it.first, it.second) }
}