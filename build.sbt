name := "ASCIIArt"

version := "1.0.0"

scalaVersion := "3.4.2"
javacOptions ++= Seq("-source", "17", "-target", "17")

libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.19"
libraryDependencies += "org.scalatestplus" %% "mockito-5-12" % "3.2.19.0"

coverageMinimumStmtTotal := 50.0
coverageFailOnMinimum := true