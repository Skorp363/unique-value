import scala.util.Random

object Main extends App {
  val random = new Random()
  val origList = List.fill(20)(random.nextInt(10))

  def findUniqueElements[T](list: List[T]) : List[T] = {
    list
      .groupBy(identity)
      .mapValues(_.length)
      .filter(_._2 == 1)
      .keys
      .toList
  }

  val uniqueList = findUniqueElements(origList)

  println(origList)
  println(uniqueList)
}