package efficient_sort

private[efficient_sort] final class RedBlackNode(val key: Int):
  var count: Int = 1
  var isRed: Boolean = true
  var left: RedBlackNode = null
  var right: RedBlackNode = null

object EfficientSort:
  def quickSort(arr: Array[Int]): Array[Int] = null

  def mergeSort(arr: Array[Int]): Array[Int] = null

  def heapSort(arr: Array[Int]): Array[Int] = null

  def redBlackTreeSort(arr: Array[Int]): Array[Int] = null

  private[efficient_sort] def heapBuild(arr: Array[Int]): Unit = ()

  private[efficient_sort] def siftDown(arr: Array[Int], n: Int, root: Int): Unit = ()

  private[efficient_sort] def llrbInsert(node: RedBlackNode, value: Int): RedBlackNode = null

  private[efficient_sort] def appendInOrder(
      node: RedBlackNode,
      result: scala.collection.mutable.ArrayBuffer[Int]
  ): Unit = ()
