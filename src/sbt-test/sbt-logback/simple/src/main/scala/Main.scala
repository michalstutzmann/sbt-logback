import ch.qos.logback.classic.LoggerContext
import org.slf4j.LoggerFactory

object Main extends App {
  val factory = LoggerFactory.getILoggerFactory
  assert(factory.isInstanceOf[LoggerContext], s"Expected Logback LoggerContext, got ${factory.getClass.getName}")
  LoggerFactory.getLogger(getClass).info("ok")
}