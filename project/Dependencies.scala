import sbt.*


object Dependencies {

  object Versions {
    val newtype = "0.4.4"
    val smithy = "1.70.0"
    val alloy = "0.3.38"
  }

  val newtype = "io.estatico" %% "newtype" % Versions.newtype

  val smithyDeps = Seq(
    "software.amazon.smithy" % "smithy-model" % Versions.smithy,
    "com.disneystreaming.alloy" % "alloy-core" % Versions.alloy
  )
}
