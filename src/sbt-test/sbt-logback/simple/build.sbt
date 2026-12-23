lazy val root = (project in file("."))
  .enablePlugins(LogbackPlugin)
  .settings(
    name := "Main",
    version := "0.0.0",
    slf4jVersion := "2.0.20",
    logbackVersion := "1.6.10"
  )
