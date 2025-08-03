package studio.vitr.bookstore.adapter

import org.springframework.stereotype.Component
import studio.vitr.bookstore.constants.Properties.ID
import studio.vitr.bookstore.errors.InvalidParameter
import studio.vitr.bookstore.model.Project
import studio.vitr.bookstore.model.User
import studio.vitr.bookstore.model.api.ProjectRequest
import studio.vitr.bookstore.model.api.ProjectResponse
import studio.vitr.bookstore.model.api.ProjectWithUserResponse

@Component
class ProjectAdapter(
    private val userAdapter: UserAdapter,
) {
    fun toProject(request: ProjectRequest, user: User, githubRepositoryId: Long) = Project(
        name = request.name,
        type = request.type,
        githubRepositoryId = githubRepositoryId,
        user = user
    )

    fun toProjectResponse(project: Project) = ProjectResponse(
        id = project.id ?: throw InvalidParameter(ID),
        name = project.name,
        type = project.type,
        createdAt = project.createdAt,
    )

    fun toProjectWithUserResponse(project: Project, user: User) = ProjectWithUserResponse(
        id = project.id ?: throw InvalidParameter(ID),
        name = project.name,
        type = project.type,
        user = userAdapter.toUserResponse(user)
    )
} 