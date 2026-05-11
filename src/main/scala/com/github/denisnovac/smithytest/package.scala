package com.github.denisnovac.smithytest

import io.estatico.newtype.macros.newtype

import java.util.UUID

object Model {
  @newtype final case class DomainUserId(value: UUID)
}
