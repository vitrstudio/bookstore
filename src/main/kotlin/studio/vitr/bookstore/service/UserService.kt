package studio.vitr.bookstore.service

import org.springframework.stereotype.Service
import studio.vitr.bookstore.constants.Properties.USER
import studio.vitr.bookstore.errors.NotFound
import studio.vitr.bookstore.model.User
import studio.vitr.bookstore.repository.UserRepository
import java.util.UUID

@Service
class UserService(val userRepository: UserRepository) {

    fun getAll(): List<User> = userRepository.findAll()

    fun get(id: UUID): User? = userRepository
        .findById(id)
        .orElse(null)

    fun create(user: User) = userRepository.save(user)

    fun delete(userId: UUID) = get(userId)
        ?.let { userRepository.delete(it) }
        ?: throw NotFound(USER, userId.toString())
}