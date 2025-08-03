package studio.vitr.bookstore.model.api

import studio.vitr.bookstore.model.ProjectType
import java.util.*

class ProjectWithUserResponse(
    val id: UUID,
    val name: String,
    val type: ProjectType,
    val user : UserResponse
)
