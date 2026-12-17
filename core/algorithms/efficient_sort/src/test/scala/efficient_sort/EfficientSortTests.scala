package efficient_sort

import org.scalatest.funsuite.AnyFunSuite

import scala.collection.mutable.ArrayBuffer

class EfficientSortTests extends AnyFunSuite:
  private val unorderedInput = Array(12, 11, 13, 5, 6, 7)
  private val unorderedOutput = Array(5, 6, 7, 11, 12, 13)
  private val duplicatesInput = Array(4, 10, 3, 5, 1, 4)
  private val duplicatesOutput = Array(1, 3, 4, 4, 5, 10)
  private val allEqualInput = Array(5, 5, 5)
  private val allEqualOutput = Array(5, 5, 5)
  private val ascendingInput = Array(1, 2, 3, 4, 5)
  private val ascendingOutput = Array(1, 2, 3, 4, 5)
  private val reverseInput = Array(9, 8, 7, 6, 5, 4)
  private val reverseOutput = Array(4, 5, 6, 7, 8, 9)
  private val oddInput = Array(3, 1, 2)
  private val oddOutput = Array(1, 2, 3)
  private val evenInput = Array(4, 2, 1, 3)
  private val evenOutput = Array(1, 2, 3, 4)
  private val negativesInput = Array(0, -5, 7, -2, 3)
  private val negativesOutput = Array(-5, -2, 0, 3, 7)
  private val twoDescendingInput = Array(2, 1)
  private val twoDescendingOutput = Array(1, 2)
  private val twoAscendingInput = Array(1, 2)
  private val twoAscendingOutput = Array(1, 2)
  private val twoEqualInput = Array(1, 1)
  private val twoEqualOutput = Array(1, 1)
  private val repeatedNegativesInput = Array(-1, 0, -1)
  private val repeatedNegativesOutput = Array(-1, -1, 0)
  private val singleInput = Array(1)
  private val singleOutput = Array(1)
  private val emptyInput = Array.empty[Int]
  private val emptyOutput = Array.empty[Int]
  private val absentInput: Array[Int] = null
  private val zeroSingleInput = Array(0)
  private val negativeSingleInput = Array(-1)

  private val sortCases: Seq[(String, Array[Int], Array[Int])] = Seq(
    ("unordered sequence", unorderedInput, unorderedOutput),
    ("sequence with duplicates", duplicatesInput, duplicatesOutput),
    ("all equal", allEqualInput, allEqualOutput),
    ("ascending", ascendingInput, ascendingOutput),
    ("reverse-ordered sequence", reverseInput, reverseOutput),
    ("odd sized sequence", oddInput, oddOutput),
    ("even sized sequence", evenInput, evenOutput),
    ("sequence with negatives", negativesInput, negativesOutput),
    ("two elements descending", twoDescendingInput, twoDescendingOutput),
    ("two elements ascending", twoAscendingInput, twoAscendingOutput),
    ("two equal elements", twoEqualInput, twoEqualOutput),
    ("repeated negatives", repeatedNegativesInput, repeatedNegativesOutput),
    ("single element", singleInput, singleOutput),
    ("empty sequence", emptyInput, emptyOutput)
  )

  private val inPlaceSorts: Seq[(String, Array[Int] => Array[Int])] = Seq(
    ("quickSort", EfficientSort.quickSort),
    ("heapSort", EfficientSort.heapSort)
  )
  private val copyingSorts: Seq[(String, Array[Int] => Array[Int])] = Seq(
    ("mergeSort", EfficientSort.mergeSort),
    ("redBlackTreeSort", EfficientSort.redBlackTreeSort)
  )
  private val allSorts = inPlaceSorts ++ copyingSorts

  private def frequencies(arr: Array[Int]): Map[Int, Int] =
    arr.toSeq.groupBy(identity).map((k, v) => k -> v.size)

  private def assertOrderedPermutation(subject: String, input: Array[Int], output: Array[Int]): Unit =
    assert(output != null, s"$subject should return a present sequence")
    assert(output.length == input.length, s"$subject should preserve length")
    assert(output.toSeq == input.sorted.toSeq, s"$subject should return ascending order")
    assert(frequencies(output) == frequencies(input), s"$subject should preserve frequencies")

  for (name, sort) <- allSorts do
    for (caseName, input, expected) <- sortCases do
      test(s"$name sorts $caseName"):
        val copy = input.clone()
        val result = sort(copy)
        assert(result != null, s"$name should return a present sequence for $caseName")
        assert(result.toSeq == expected.toSeq, s"$name should return ${expected.toSeq} for $caseName")
        assertOrderedPermutation(s"$name on $caseName", input, result)

    test(s"$name returns absent for absent input"):
      assert(sort(absentInput) == null, s"$name should return absent for absent input")

    test(s"$name distinguishes absent from empty, [0] and [-1]"):
      val emptyResult = sort(emptyInput.clone())
      assert(emptyResult != null && emptyResult.isEmpty, s"$name should return present empty for []")
      val zeroResult = sort(zeroSingleInput.clone())
      assert(zeroResult != null && zeroResult.toSeq == Seq(0), s"$name should return [0] for [0]")
      val negativeResult = sort(negativeSingleInput.clone())
      assert(negativeResult != null && negativeResult.toSeq == Seq(-1), s"$name should return [-1] for [-1]")

  for (name, sort) <- inPlaceSorts do
    for (caseName, input, _) <- sortCases do
      test(s"$name keeps identity of the input for $caseName"):
        val copy = input.clone()
        val result = sort(copy)
        assert(result eq copy, s"$name should return the same array for $caseName")
        assert(copy.toSeq == input.sorted.toSeq, s"$name should sort the input in place for $caseName")

  for (name, sort) <- copyingSorts do
    for (caseName, input, _) <- sortCases do
      test(s"$name preserves input and returns a new array for $caseName"):
        val copy = input.clone()
        val result = sort(copy)
        assert(result != null && !(result eq copy), s"$name should return another array for $caseName")
        assert(copy.toSeq == input.toSeq, s"$name should not alter the input for $caseName")

  private def assertMaxHeap(subject: String, arr: Array[Int], n: Int): Unit =
    for i <- 0 until n do
      val left = 2 * i + 1
      val right = 2 * i + 2
      if left < n then assert(arr(i) >= arr(left), s"$subject should keep parent >= left child at $i")
      if right < n then assert(arr(i) >= arr(right), s"$subject should keep parent >= right child at $i")

  private val heapCases: Seq[(String, Array[Int])] = Seq(
    ("unordered even size", unorderedInput),
    ("duplicates even size", duplicatesInput),
    ("ascending odd size", ascendingInput),
    ("odd size with left child only", oddInput),
    ("even size", evenInput),
    ("negatives odd size", negativesInput),
    ("all equal", allEqualInput)
  )

  for (caseName, input) <- heapCases do
    test(s"heap build and extraction invariants hold for $caseName"):
      val arr = input.clone()
      val n = arr.length
      EfficientSort.heapBuild(arr)
      assertMaxHeap(s"heapBuild on $caseName", arr, n)
      assert(frequencies(arr) == frequencies(input), s"heapBuild on $caseName should preserve frequencies")
      var active = n
      while active > 1 do
        val last = active - 1
        val top = arr(0)
        arr(0) = arr(last)
        arr(last) = top
        active = last
        EfficientSort.siftDown(arr, active, 0)
        assertMaxHeap(s"siftDown on $caseName with active=$active", arr, active)
        val suffix = arr.slice(active, n)
        assert(suffix.toSeq == suffix.sorted.toSeq, s"suffix of $caseName should be sorted at active=$active")
        assert(
          arr.slice(0, active).max <= suffix.head,
          s"prefix of $caseName should be <= suffix at active=$active"
        )
      assert(arr.toSeq == input.sorted.toSeq, s"extraction on $caseName should leave ascending order")

  private def blackHeight(node: RedBlackNode, lower: Option[Int], upper: Option[Int]): Int =
    if node == null then 1
    else
      assert(lower.forall(_ < node.key), s"key ${node.key} should be greater than its lower ancestor bound")
      assert(upper.forall(_ > node.key), s"key ${node.key} should be lower than its upper ancestor bound")
      assert(node.count > 0, s"count of ${node.key} should be positive")
      assert(
        !(node.isRed && ((node.left != null && node.left.isRed) || (node.right != null && node.right.isRed))),
        s"red node ${node.key} should have no red child"
      )
      assert(node.right == null || !node.right.isRed, s"node ${node.key} should have no red right link")
      val leftHeight = blackHeight(node.left, lower, Some(node.key))
      val rightHeight = blackHeight(node.right, Some(node.key), upper)
      assert(leftHeight == rightHeight, s"node ${node.key} should have equal black heights")
      leftHeight + (if node.isRed then 0 else 1)

  private def countSum(node: RedBlackNode): Int =
    if node == null then 0 else node.count + countSum(node.left) + countSum(node.right)

  private def assertTreeInvariants(subject: String, root: RedBlackNode, inserted: Int): Unit =
    assert(root != null, s"$subject should have a root")
    assert(!root.isRed, s"$subject should have a black root")
    blackHeight(root, None, None)
    assert(countSum(root) == inserted, s"$subject should have counts summing to $inserted")

  private val treeCases: Seq[(String, Array[Int])] = Seq(
    ("left rotation [1, 2]", Array(1, 2)),
    ("right rotation and colors [3, 2, 1]", Array(3, 2, 1)),
    ("combined rotations [3, 1, 2]", Array(3, 1, 2)),
    ("propagation ascending", Array(1, 2, 3, 4, 5, 6, 7)),
    ("propagation descending", Array(7, 6, 5, 4, 3, 2, 1)),
    ("counters [2, 2, 1, 3, 2]", Array(2, 2, 1, 3, 2))
  )

  for (caseName, input) <- treeCases do
    test(s"red-black invariants hold after each insertion for $caseName"):
      var root: RedBlackNode = null
      for (value, index) <- input.zipWithIndex do
        root = EfficientSort.llrbInsert(root, value)
        if root != null then root.isRed = false
        assertTreeInvariants(s"$caseName after inserting $value", root, index + 1)
      val out = ArrayBuffer.empty[Int]
      EfficientSort.appendInOrder(root, out)
      assert(out.toSeq == input.sorted.toSeq, s"appendInOrder for $caseName should emit ascending with repeats")

  test("appendInOrder on an absent tree emits nothing"):
    val out = ArrayBuffer.empty[Int]
    EfficientSort.appendInOrder(null, out)
    assert(out.isEmpty, "appendInOrder should emit nothing for an absent tree")
