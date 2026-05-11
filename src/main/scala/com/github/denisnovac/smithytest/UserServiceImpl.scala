package com.github.denisnovac.smithytest

import cats.Id
import com.github.denisnovac.smithytest.Model.DomainUserId
import com.github.denisnovac.smithytest.UserServiceImpl.DomainUser

import java.util.UUID


class UserServiceImpl extends UserService[Id] {

  /** HTTP GET /api/user */
  override def userGet(): Id[UserGetOutput] = {
    val returnedDomainUser = DomainUser(DomainUserId(UUID.randomUUID()))

    Id(
      UserGetOutput(
        data = User(
          userId = returnedDomainUser.userId.value
        )
      )
    )
  }
}

object UserServiceImpl {
  final case class DomainUser(userId: DomainUserId)
}