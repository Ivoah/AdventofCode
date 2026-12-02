import scala.io.Source

val ids = Source.fromFile("1.txt").getLines().map(_.toInt).toSeq
val counts = ids.groupMapReduce(identity)(_ => 1)(_ + _)
val sorted = counts.toSeq.sortBy(_._2).map(_._1)

println(sorted.takeRight(3).reduce(_ * _))
println(sorted.take(3).reduce(_ * _))
