package studio.vitr.bookstore.model.api

import studio.vitr.bookstore.model.ProjectType

class ProjectRequest(
    val name: String,
    val type: ProjectType,
)