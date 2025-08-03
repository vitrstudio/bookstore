package studio.vitr.bookstore.adapter

import org.springframework.stereotype.Component
import studio.vitr.bookstore.constants.Properties.ID
import studio.vitr.bookstore.errors.InvalidParameter
import studio.vitr.bookstore.model.User
import studio.vitr.bookstore.model.api.UserRequest
import studio.vitr.bookstore.model.api.UserResponse

@Component
class UserAdapter {

    fun toUser(request: UserRequest) = User(
        githubUserId = request.githubUserId
    )

    fun toUserResponse(user: User) = UserResponse(
        id = user.id ?: throw InvalidParameter(ID),
        githubUserId = user.githubUserId,
        createdAt = user.createdAt,
    )
}