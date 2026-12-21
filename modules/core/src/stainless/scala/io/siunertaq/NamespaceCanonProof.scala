package io.siunertaq

object NamespaceCanonProof:
  import NamespaceCanonCore.*

  def emptySegmentsProduceEmptyName(): Unit =
    assert(joinDot(Empty) == "")

  def oneSegmentIsPreserved(segment: String): Unit =
    assert(joinDot(Cons(segment, Empty)) == segment)

  def twoSegmentsAreJoinedInOrder(first: String, second: String): Unit =
    assert(joinDot(Cons(first, Cons(second, Empty))) == first + "." + second)

  def threeSegmentsAreJoinedInOrder(first: String, second: String, third: String): Unit =
    assert(
      joinDot(Cons(first, Cons(second, Cons(third, Empty)))) ==
        first + "." + second + "." + third
    )
