// efficient_sort — Quick, Merge, Heap y árbol rojo-negro LLRB 2-3.
//
// Especificación: docs/core/algorithms/08_Efficient_Sort.md
// Guía por familias: docs/implementations/08_Efficient_Sort.md
//
// Contrato: las cuatro funciones reciben un `Array[Int]` (con negativos, cero y
// duplicados) y devuelven sus valores en orden ascendente conservando todas las
// repeticiones. `null` es la entrada ausente y se devuelve `null`; el array
// vacío es una salida presente, distinguible de `null`. No hay excepciones de
// validación y no se invoca `sorted`, `sortBy` ni `sortWith` de la biblioteca
// estándar.
//
// Propiedad y mutación (V1 OO, familia F1):
//   `quickSort` y `heapSort` ordenan in-place y devuelven el MISMO array (`eq`);
//   `mergeSort` y `redBlackTreeSort` devuelven un array NUEVO y no modifican la
//   entrada, ni siquiera con 0 o 1 elemento.
//
// Superficie de prueba (Vía A): `heapBuild`, `siftDown`, `llrbInsert` y
// `appendInOrder` son `private[efficient_sort]` para que la suite del mismo
// paquete los use sin ampliar la API pública de dominio.

package efficient_sort

import scala.collection.mutable.ArrayBuffer

/** Nodo propio del módulo: clave, multiplicidad positiva, color del enlace
  * entrante y los dos hijos. LLRB no usa enlaces al padre y no se importa ningún
  * nodo de los módulos 06/07.
  */
private[efficient_sort] final class RedBlackNode(val key: Int):
  var count: Int = 1
  var isRed: Boolean = true
  var left: RedBlackNode = null
  var right: RedBlackNode = null

object EfficientSort:

  // --- Quick Sort ----------------------------------------------------------

  /** Quick Sort in-place (Hoare, pivote en el índice central).
    *
    * `null` -> `null`; en cualquier otro caso devuelve el mismo array ordenado.
    * Recurre solo sobre la partición menor e itera la mayor: la pila queda en
    * O(log n) aunque el tiempo sea O(n²) en el peor caso.
    */
  def quickSort(arr: Array[Int]): Array[Int] =
    if arr == null then null
    else if arr.length <= 1 then arr
    else
      quickSortHelp(arr, 0, arr.length - 1)
      arr

  private def quickSortHelp(arr: Array[Int], low: Int, high: Int): Unit =
    var lo = low
    var hi = high
    while lo < hi do
      val p = partition(arr, lo, hi)
      if p - lo < hi - p - 1 then
        quickSortHelp(arr, lo, p)
        lo = p + 1
      else
        quickSortHelp(arr, p + 1, hi)
        hi = p

  /** Hoare: devuelve una frontera `p` con `low <= p < high` (no la posición
    * final del pivote). El pivote está en el índice central y no cambia durante
    * la partición.
    */
  private def partition(arr: Array[Int], low: Int, high: Int): Int =
    val pivot = arr(low + (high - low) / 2)
    var i = low
    var j = high
    var pending = true
    while pending do
      while i < high && arr(i) < pivot do i += 1
      while j > low && arr(j) > pivot do j -= 1
      if i >= j then pending = false
      else
        swap(arr, i, j)
        i += 1
        j -= 1
    j

  // --- Merge Sort ----------------------------------------------------------

  /** Merge Sort top-down y estable.
    *
    * `null` -> `null`; en cualquier otro caso devuelve un array nuevo sin tocar
    * la entrada, también para 0 y 1 elemento. O(n log n) siempre y O(n) de
    * memoria auxiliar.
    */
  def mergeSort(arr: Array[Int]): Array[Int] =
    if arr == null then null
    else if arr.length <= 1 then arr.clone()
    else
      val mid = arr.length / 2
      val left = mergeSort(arr.slice(0, mid))
      val right = mergeSort(arr.slice(mid, arr.length))
      merge(left, right)

  /** Fusión manual estable: en caso de empate gana la izquierda. */
  private def merge(left: Array[Int], right: Array[Int]): Array[Int] =
    val result = new Array[Int](left.length + right.length)
    var i = 0
    var j = 0
    var k = 0
    while i < left.length && j < right.length do
      if left(i) <= right(j) then
        result(k) = left(i)
        i += 1
      else
        result(k) = right(j)
        j += 1
      k += 1
    while i < left.length do
      result(k) = left(i)
      i += 1
      k += 1
    while j < right.length do
      result(k) = right(j)
      j += 1
      k += 1
    result

  // --- Heap Sort -----------------------------------------------------------

  /** Heap Sort con max-heap plano sobre el propio array.
    *
    * `null` -> `null`; en cualquier otro caso devuelve el mismo array ordenado.
    * O(n log n) peor y O(1) de memoria auxiliar.
    */
  def heapSort(arr: Array[Int]): Array[Int] =
    if arr == null then null
    else if arr.length <= 1 then arr
    else
      val n = arr.length
      heapBuild(arr)
      var last = n - 1
      while last > 0 do
        swap(arr, 0, last)
        siftDown(arr, last, 0)
        last -= 1
      arr

  /** Construcción bottom-up del max-heap plano: O(n). */
  private[efficient_sort] def heapBuild(arr: Array[Int]): Unit =
    if arr != null then
      val n = arr.length
      var i = n / 2
      while i > 0 do
        i -= 1
        siftDown(arr, n, i)

  /** Restaura el max-heap sobre el prefijo `arr[0, n)` descendiendo desde
    * `root`. Precondición: `0 <= root < n <= arr.length`; si no se cumple no
    * muta el array. Iterativo (sin pila) y O(log n).
    */
  private[efficient_sort] def siftDown(arr: Array[Int], n: Int, root: Int): Unit =
    if arr != null && n <= arr.length && root >= 0 && root < n then
      val half = n / 2
      var current = root
      var descending = true
      while current < half && descending do
        var largest = current
        val left = 2 * current + 1
        if arr(left) > arr(largest) then largest = left
        if left + 1 < n && arr(left + 1) > arr(largest) then largest = left + 1
        if largest == current then descending = false
        else
          swap(arr, current, largest)
          current = largest

  // --- Árbol rojo-negro LLRB (2-3) -----------------------------------------

  /** Ordena insertando cada valor en un LLRB 2-3 con contador y emitiendo las
    * claves in-order.
    *
    * `null` -> `null`; en cualquier otro caso devuelve un array nuevo. Construir
    * cuesta O(n log(d + 1)) con `d` claves distintas y emitir, Θ(n).
    */
  def redBlackTreeSort(arr: Array[Int]): Array[Int] =
    if arr == null then null
    else
      var root: RedBlackNode = null
      var i = 0
      while i < arr.length do
        root = llrbInsert(root, arr(i))
        root.isRed = false
        i += 1
      val result = ArrayBuffer.empty[Int]
      appendInOrder(root, result)
      result.toArray

  /** Inserción LLRB de referencia: recursiva, sin enlaces al padre. Devuelve la
    * raíz del subárbol, que puede ser roja; ennegrecer la raíz corresponde a la
    * inserción completa (`redBlackTreeSort` o la suite).
    */
  private[efficient_sort] def llrbInsert(node: RedBlackNode, value: Int): RedBlackNode =
    if node == null then new RedBlackNode(value)
    else
      if value < node.key then node.left = llrbInsert(node.left, value)
      else if value > node.key then node.right = llrbInsert(node.right, value)
      else node.count += 1
      var root = node
      if isRed(root.right) && !isRed(root.left) then root = rotateLeft(root)
      if isRed(root.left) && isRed(root.left.left) then root = rotateRight(root)
      if isRed(root.left) && isRed(root.right) then flipColors(root)
      root

  /** `isRed(null)` es falso y nunca se leen campos de `null`. */
  private def isRed(node: RedBlackNode): Boolean = node != null && node.isRed

  /** Rotación izquierda: el enlace rojo derecho sube y se convierte en el
    * izquierdo; el color se transfiere entre enlaces.
    */
  private def rotateLeft(node: RedBlackNode): RedBlackNode =
    val child = node.right
    node.right = child.left
    child.left = node
    child.isRed = node.isRed
    node.isRed = true
    child

  /** Rotación derecha: el enlace rojo izquierdo sube y se convierte en el
    * derecho.
    */
  private def rotateRight(node: RedBlackNode): RedBlackNode =
    val child = node.left
    node.left = child.right
    child.right = node
    child.isRed = node.isRed
    node.isRed = true
    child

  /** Cambio de colores: el nodo pasa a rojo y sus dos hijos rojos a negros. */
  private def flipColors(node: RedBlackNode): Unit =
    node.isRed = !node.isRed
    if node.left != null then node.left.isRed = !node.left.isRed
    if node.right != null then node.right.isRed = !node.right.isRed

  /** Emisión in-order: O(n), porque `+=` es O(1) amortizado y cada clave se
    * escribe `count` veces.
    */
  private[efficient_sort] def appendInOrder(
      node: RedBlackNode,
      result: ArrayBuffer[Int]
  ): Unit =
    if node != null then
      appendInOrder(node.left, result)
      var i = 0
      while i < node.count do
        result += node.key
        i += 1
      appendInOrder(node.right, result)

  /** Intercambio O(1) sobre el array mutable. */
  private def swap(arr: Array[Int], i: Int, j: Int): Unit =
    val temp = arr(i)
    arr(i) = arr(j)
    arr(j) = temp
