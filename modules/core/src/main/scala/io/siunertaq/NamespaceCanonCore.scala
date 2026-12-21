package io.siunertaq

object NamespaceCanonCore:
  sealed abstract class Segments
  case object Empty extends Segments
  case class Cons(head: String, tail: Segments) extends Segments

  def joinDot(segments: Segments): String = segments match
    case Empty => ""
    case Cons(head, Empty) => head
    case Cons(head, tail) => head + "." + joinDot(tail)
