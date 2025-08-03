package studio.vitr.bookstore.model.api

import studio.vitr.bookstore.model.ProjectType
import java.util.UUID

class ProjectResponse(
    val id: UUID,
    val name: String,
    val type: ProjectType,
    val createdAt: Long
)