# Efficient Sort — Scala

Implementación de la especificación [08_Efficient_Sort](../../../../docs/core/algorithms/08_Efficient_Sort.md) en **Scala**, con un enfoque manual y minimalista.

**ES:** El módulo implementa los cuatro algoritmos de ordenamiento eficiente de la especificación —**Quick Sort** (Hoare, pivote central), **Merge Sort** (top-down estable), **Heap Sort** (max-heap plano) y **ordenamiento por árbol rojo-negro LLRB 2-3** con nodo propio y contador de multiplicidad— sobre `Array[Int]`, sin delegar el ordenamiento en `sorted`, `sortBy`, `sortWith` ni en ninguna estructura balanceada de la biblioteca estándar. Las pruebas unitarias se ejecutan con **sbt** y **ScalaTest**.

**EN:** The module implements the specification's four efficient sorting algorithms —**Quick Sort** (Hoare, middle pivot), **Merge Sort** (top-down, stable), **Heap Sort** (flat max-heap), and **LLRB 2-3 red-black tree sort** with its own node and multiplicity counter— over `Array[Int]`, without delegating sorting to `sorted`, `sortBy`, `sortWith`, or any standard-library balanced structure. Unit tests run with **sbt** and **ScalaTest**.

---

## 📂 Archivos y estructura / Files & Structure

| Archivo / Directory | Propósito / Purpose |
|---|---|
| `src/main/scala/efficient_sort/EfficientSort.scala` | Único archivo fuente: el objeto `EfficientSort` con las cuatro operaciones y sus ayudas internas, más el nodo propio `RedBlackNode`. / Single source file: the `EfficientSort` object with the four operations and their internal helpers, plus the module's own `RedBlackNode`. |
| `src/test/scala/efficient_sort/EfficientSortTests.scala` | Suite ScalaTest (`AnyFunSuite`) con 134 pruebas: orden y propiedad para los cuatro algoritmos, invariantes del heap tras construir y tras cada extracción, invariantes rojo-negro tras cada inserción completa. / ScalaTest suite (`AnyFunSuite`) with 134 tests: order and ownership for the four algorithms, heap invariants after building and after each extraction, red-black invariants after every completed insertion. |
| `build.sbt` | Configuración del proyecto sbt, versión de Scala y dependencia de ScalaTest en el ámbito `Test`. / sbt project configuration, Scala version and ScalaTest dependency scoped to `Test`. |
| `project/build.properties` | Declaración de la versión de sbt (`1.10.1`). / sbt version declaration (`1.10.1`). |
| `.gitignore` | Artefactos generados excluidos (`target/`, `.bsp/`, `.scala-build/`, `.metals/`, `.idea/`). / Ignored generated artifacts. |

> **Nota de desviación respecto a la ubicación esperada / Deviation note from expected location:**
> La especificación sugiere `src/efficient_sort.ext`, `test/efficient_sort_test.ext` y `test/run_tests.ext`. En Scala se adopta el layout estándar de sbt: fuente bajo `src/main/scala/efficient_sort/` y pruebas bajo `src/test/scala/efficient_sort/`, sin un ejecutable `run_tests`, porque `sbt test` descubre y ejecuta las suites de ScalaTest por sí solo y propaga el fallo al proceso. La separación `src/` / `test/` que exige el criterio de aceptación se conserva mediante los dos árboles de sbt.

---

## 🛠️ Enfoque y construcción / Approach & Build

**ES:** El proyecto se creó manualmente, sin generadores de andamiaje: el layout de carpetas, `build.sbt`, `project/build.properties` y `.gitignore` se escribieron a mano siguiendo las convenciones de sbt para Scala 3. Todo el código vive en el paquete `efficient_sort`. La única dependencia externa es ScalaTest, limitada al ámbito `Test`; la biblioteca estándar solo aporta `scala.collection.mutable.ArrayBuffer` como salida de emisión in-order del árbol, cuyo `+=` es $O(1)$ amortizado para que la emisión sea lineal.

**EN:** The project was created by hand, without scaffolding generators: the folder layout, `build.sbt`, `project/build.properties`, and `.gitignore` were written manually following sbt conventions for Scala 3. All code lives in the `efficient_sort` package. The only external dependency is ScalaTest, restricted to the `Test` scope; the standard library contributes only `scala.collection.mutable.ArrayBuffer` as the tree's in-order emission output, whose `+=` is amortised $O(1)$ so emission stays linear.

### Inicialización / Initialization

```bash
mkdir -p scala/core/algorithms/efficient_sort/src/main/scala/efficient_sort
mkdir -p scala/core/algorithms/efficient_sort/src/test/scala/efficient_sort
mkdir -p scala/core/algorithms/efficient_sort/project
cd scala/core/algorithms/efficient_sort
```

**ES:** No se ejecutó ningún comando de generación de proyecto (`sbt new`, plantillas de Metals, etc.): solo se crearon las carpetas y se escribieron los archivos de configuración y de código. Los comandos por lenguaje de la guía de inicialización no se invocaron porque el módulo es un proyecto sbt mínimo escrito a mano.

**EN:** No project-generation command was run (`sbt new`, Metals templates, etc.): only the folders were created and the configuration and source files were written. The language-specific commands from the initialisation guide were not invoked because the module is a minimal, hand-written sbt project.

---

## 📄 Configuración clave / Key Configuration

### `build.sbt`

```scala
ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "3.9.0"

lazy val root = (project in file("."))
  .settings(
    name := "efficient_sort",
    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.19" % Test
  )
```

| Elemento / Setting | Propósito / Purpose |
|---|---|
| `scalaVersion := "3.9.0"` | Fija el compilador Scala 3, cuya sintaxis de indentación y `private[pkg]` usan el código y la suite. / Sets the Scala 3 compiler, whose indentation syntax and `private[pkg]` are used by the code and the suite. |
| `name := "efficient_sort"` | Nombre del módulo y del proyecto sbt. / Module and sbt project name. |
| `libraryDependencies += "org.scalatest" ... % Test` | ScalaTest 3.2.19 solo para pruebas; no entra en el artefacto principal. / ScalaTest 3.2.19 for tests only; it is not part of the main artifact. |

### `project/build.properties`

```text
sbt.version=1.10.1
```

**ES:** No hay otras dependencias ni plugins. El proyecto no configura flags de compilación adicionales: compila con los valores por defecto de sbt y Scala 3.

**EN:** There are no other dependencies or plugins. The project sets no extra compiler flags: it compiles with sbt and Scala 3 defaults.

---

## 🚀 Compilación y ejecución / Build & Run

```bash
cd scala/core/algorithms/efficient_sort
sbt -batch -no-colors clean compile test
```

**ES:** El módulo es una biblioteca: no hay ejecutable ni `main`. La compilación produce `target/scala-3.9.0/classes` y la suite se ejecuta en el mismo comando.

**EN:** The module is a library: there is no executable and no `main`. Compilation produces `target/scala-3.9.0/classes` and the suite runs within the same command.

**Salida real / Actual output:**

```text
[info] welcome to sbt 1.10.1 (Ubuntu Java 25.0.5.1)
[info] loading project definition from ~/programming_languages/scala/core/algorithms/efficient_sort/project
[info] loading settings for project root from build.sbt ...
[info] set current project to efficient_sort (in build file:~/programming_languages/scala/core/algorithms/efficient_sort/)
[info] Executing in batch mode. For better performance use sbt's shell
[success] Total time: 0 s, completed Dec 17, 2026, 12:34:26 PM
[info] compiling 1 Scala source to ~/programming_languages/scala/core/algorithms/efficient_sort/target/scala-3.9.0/classes ...
[info] done compiling
[success] Total time: 3 s, completed Dec 17, 2026, 12:34:29 PM
[info] compiling 1 Scala source to ~/programming_languages/scala/core/algorithms/efficient_sort/target/scala-3.9.0/test-classes ...
[info] done compiling
[info] EfficientSortTests:
[info] - quickSort sorts unordered sequence
[info] - quickSort sorts sequence with duplicates
[info] - quickSort sorts all equal
[info] - quickSort sorts ascending
[info] - quickSort sorts reverse-ordered sequence
[info] - quickSort sorts odd sized sequence
[info] - quickSort sorts even sized sequence
[info] - quickSort sorts sequence with negatives
[info] - quickSort sorts two elements descending
[info] - quickSort sorts two elements ascending
[info] - quickSort sorts two equal elements
[info] - quickSort sorts repeated negatives
[info] - quickSort sorts single element
[info] - quickSort sorts empty sequence
[info] - quickSort returns absent for absent input
[info] - quickSort distinguishes absent from empty, [0] and [-1]
[info] - heapSort sorts unordered sequence
[info] - heapSort sorts sequence with duplicates
[info] - heapSort sorts all equal
[info] - heapSort sorts ascending
[info] - heapSort sorts reverse-ordered sequence
[info] - heapSort sorts odd sized sequence
[info] - heapSort sorts even sized sequence
[info] - heapSort sorts sequence with negatives
[info] - heapSort sorts two elements descending
[info] - heapSort sorts two elements ascending
[info] - heapSort sorts two equal elements
[info] - heapSort sorts repeated negatives
[info] - heapSort sorts single element
[info] - heapSort sorts empty sequence
[info] - heapSort returns absent for absent input
[info] - heapSort distinguishes absent from empty, [0] and [-1]
[info] - mergeSort sorts unordered sequence
[info] - mergeSort sorts sequence with duplicates
[info] - mergeSort sorts all equal
[info] - mergeSort sorts ascending
[info] - mergeSort sorts reverse-ordered sequence
[info] - mergeSort sorts odd sized sequence
[info] - mergeSort sorts even sized sequence
[info] - mergeSort sorts sequence with negatives
[info] - mergeSort sorts two elements descending
[info] - mergeSort sorts two elements ascending
[info] - mergeSort sorts two equal elements
[info] - mergeSort sorts repeated negatives
[info] - mergeSort sorts single element
[info] - mergeSort sorts empty sequence
[info] - mergeSort returns absent for absent input
[info] - mergeSort distinguishes absent from empty, [0] and [-1]
[info] - redBlackTreeSort sorts unordered sequence
[info] - redBlackTreeSort sorts sequence with duplicates
[info] - redBlackTreeSort sorts all equal
[info] - redBlackTreeSort sorts ascending
[info] - redBlackTreeSort sorts reverse-ordered sequence
[info] - redBlackTreeSort sorts odd sized sequence
[info] - redBlackTreeSort sorts even sized sequence
[info] - redBlackTreeSort sorts sequence with negatives
[info] - redBlackTreeSort sorts two elements descending
[info] - redBlackTreeSort sorts two elements ascending
[info] - redBlackTreeSort sorts two equal elements
[info] - redBlackTreeSort sorts repeated negatives
[info] - redBlackTreeSort sorts single element
[info] - redBlackTreeSort sorts empty sequence
[info] - redBlackTreeSort returns absent for absent input
[info] - redBlackTreeSort distinguishes absent from empty, [0] and [-1]
[info] - quickSort keeps identity of the input for unordered sequence
[info] - quickSort keeps identity of the input for sequence with duplicates
[info] - quickSort keeps identity of the input for all equal
[info] - quickSort keeps identity of the input for ascending
[info] - quickSort keeps identity of the input for reverse-ordered sequence
[info] - quickSort keeps identity of the input for odd sized sequence
[info] - quickSort keeps identity of the input for even sized sequence
[info] - quickSort keeps identity of the input for sequence with negatives
[info] - quickSort keeps identity of the input for two elements descending
[info] - quickSort keeps identity of the input for two elements ascending
[info] - quickSort keeps identity of the input for two equal elements
[info] - quickSort keeps identity of the input for repeated negatives
[info] - quickSort keeps identity of the input for single element
[info] - quickSort keeps identity of the input for empty sequence
[info] - heapSort keeps identity of the input for unordered sequence
[info] - heapSort keeps identity of the input for sequence with duplicates
[info] - heapSort keeps identity of the input for all equal
[info] - heapSort keeps identity of the input for ascending
[info] - heapSort keeps identity of the input for reverse-ordered sequence
[info] - heapSort keeps identity of the input for odd sized sequence
[info] - heapSort keeps identity of the input for even sized sequence
[info] - heapSort keeps identity of the input for sequence with negatives
[info] - heapSort keeps identity of the input for two elements descending
[info] - heapSort keeps identity of the input for two elements ascending
[info] - heapSort keeps identity of the input for two equal elements
[info] - heapSort keeps identity of the input for repeated negatives
[info] - heapSort keeps identity of the input for single element
[info] - heapSort keeps identity of the input for empty sequence
[info] - mergeSort preserves input and returns a new array for unordered sequence
[info] - mergeSort preserves input and returns a new array for sequence with duplicates
[info] - mergeSort preserves input and returns a new array for all equal
[info] - mergeSort preserves input and returns a new array for ascending
[info] - mergeSort preserves input and returns a new array for reverse-ordered sequence
[info] - mergeSort preserves input and returns a new array for odd sized sequence
[info] - mergeSort preserves input and returns a new array for even sized sequence
[info] - mergeSort preserves input and returns a new array for sequence with negatives
[info] - mergeSort preserves input and returns a new array for two elements descending
[info] - mergeSort preserves input and returns a new array for two elements ascending
[info] - mergeSort preserves input and returns a new array for two equal elements
[info] - mergeSort preserves input and returns a new array for repeated negatives
[info] - mergeSort preserves input and returns a new array for single element
[info] - mergeSort preserves input and returns a new array for empty sequence
[info] - redBlackTreeSort preserves input and returns a new array for unordered sequence
[info] - redBlackTreeSort preserves input and returns a new array for sequence with duplicates
[info] - redBlackTreeSort preserves input and returns a new array for all equal
[info] - redBlackTreeSort preserves input and returns a new array for ascending
[info] - redBlackTreeSort preserves input and returns a new array for reverse-ordered sequence
[info] - redBlackTreeSort preserves input and returns a new array for odd sized sequence
[info] - redBlackTreeSort preserves input and returns a new array for even sized sequence
[info] - redBlackTreeSort preserves input and returns a new array for sequence with negatives
[info] - redBlackTreeSort preserves input and returns a new array for two elements descending
[info] - redBlackTreeSort preserves input and returns a new array for two elements ascending
[info] - redBlackTreeSort preserves input and returns a new array for two equal elements
[info] - redBlackTreeSort preserves input and returns a new array for repeated negatives
[info] - redBlackTreeSort preserves input and returns a new array for single element
[info] - redBlackTreeSort preserves input and returns a new array for empty sequence
[info] - heap build and extraction invariants hold for unordered even size
[info] - heap build and extraction invariants hold for duplicates even size
[info] - heap build and extraction invariants hold for ascending odd size
[info] - heap build and extraction invariants hold for odd size with left child only
[info] - heap build and extraction invariants hold for even size
[info] - heap build and extraction invariants hold for negatives odd size
[info] - heap build and extraction invariants hold for all equal
[info] - red-black invariants hold after each insertion for left rotation [1, 2]
[info] - red-black invariants hold after each insertion for right rotation and colors [3, 2, 1]
[info] - red-black invariants hold after each insertion for combined rotations [3, 1, 2]
[info] - red-black invariants hold after each insertion for propagation ascending
[info] - red-black invariants hold after each insertion for propagation descending
[info] - red-black invariants hold after each insertion for counters [2, 2, 1, 3, 2]
[info] - appendInOrder on an absent tree emits nothing
[info] Run completed in 217 milliseconds.
[info] Total number of tests run: 134
[info] Suites: completed 1, aborted 0
[info] Tests: succeeded 134, failed 0, canceled 0, ignored 0, pending 0
[info] All tests passed.
[success] Total time: 2 s, completed Dec 17, 2026, 12:34:31 PM
```

**ES:** Salida copiada de la última ejecución real: 134 pruebas, 0 fallos, compilación sin *warnings*.

**EN:** Output copied from the last real run: 134 tests, 0 failures, compilation with no warnings.

---

## 🧠 Algoritmos y operaciones / Algorithms & Operations

| Operación / Operation | Entrada → salida / Input → output | Complejidad / Complexity | Notas / Notes |
|---|---|---|---|
| `quickSort(arr)` | `Array[Int] → Array[Int]` | $O(n \log n)$ promedio, $O(n^2)$ peor; pila $O(\log n)$ | Hoare con pivote en el índice central; **in-place**, devuelve el mismo array (`eq`). Recurre sobre la partición menor e itera la mayor. Duplicados e igualdad no detienen los índices. / Hoare with middle-index pivot; **in-place**, returns the same array (`eq`). Recurses on the smaller partition, iterates the larger. Duplicates and equality never stall the scans. |
| `mergeSort(arr)` | `Array[Int] → Array[Int]` | $O(n \log n)$ siempre; $O(n)$ memoria auxiliar | Top-down, **estable** (en empate gana la izquierda); devuelve siempre un array nuevo, incluso para 0 o 1 elemento, y nunca muta la entrada. / Top-down, **stable** (left wins ties); always returns a new array, even for 0 or 1 element, and never mutates the input. |
| `heapSort(arr)` | `Array[Int] → Array[Int]` | $O(n \log n)$ peor; $O(1)$ memoria auxiliar | Max-heap **plano** sobre el propio array; construcción bottom-up $O(n)$ y `siftDown` iterativo $O(\log n)$; **in-place**, devuelve el mismo array. / **Flat** max-heap over the array itself; $O(n)$ bottom-up build and $O(\log n)$ iterative `siftDown`; **in-place**, returns the same array. |
| `redBlackTreeSort(arr)` | `Array[Int] → Array[Int]` | Construir $O(n \log(d+1))$ con `d` claves distintas; emitir $\Theta(n)$; árbol y salida $O(n)$ | Inserta cada valor en un LLRB 2-3 con contador por clave y emite in-order; devuelve un array nuevo y no toca la entrada. / Inserts every value into a counted LLRB 2-3 and emits in-order; returns a new array and leaves the input untouched. |

### Quick Sort: separar antes de ordenar / Quick Sort: separate before sorting

**ES:** El pivote no conoce la posición final de ningún elemento: solo permite separar. `partition` mantiene una región izquierda con valores `<=` el pivote, una derecha con valores `>=` y una región pendiente entre los índices `i` y `j`. Los dos recorridos se detienen en elementos que están en el lado equivocado y los intercambian; después **ambos índices avanzan**, también en igualdad, lo que impide que los duplicados bloqueen el proceso. Cuando se cruzan, `j` es la frontera devuelta y no queda región pendiente. El pivote es `arr(low + (high - low) / 2)` y no se mueve durante la partición; por eso la frontera no es su posición final y el pseudocódigo particiona `[low, p]` y `[p+1, high]` sin excluir el pivote.

**EN:** The pivot does not know any element's final position: it only separates. `partition` keeps a left region of values `<=` the pivot, a right region of values `>=` it, and a pending region between indices `i` and `j`. Both scans stop on wrongly placed items and swap them; then **both indices advance**, even on equality, which is what keeps duplicates from stalling the process. When they cross, `j` is the returned boundary and no pending region remains. The pivot is `arr(low + (high - low) / 2)` and never moves during partitioning; that is why the boundary is not its final slot and the pseudocode partitions `[low, p]` and `[p+1, high]` without excluding the pivot.

**ES:** Ejemplo razonado con `[2, 3, 1]`: el índice central es `1` y el pivote vale `3`; el recorrido izquierdo se detiene de inmediato (el extremo es `3`, no menor) y el derecho también, porque el extremo derecho es `1`. Se intercambian y el array queda `[1, 3, 2]` con `i = 2`, `j = 1`. Al cruzarse, la frontera es `p = 1` y las partes son `[1]` (trivial) y `[3, 2]`, que se ordena a `[2, 3]`. No hace falta fusionar: todo lo izquierdo es `<=` todo lo derecho. La invariante es «todo lo izquierdo de `p` es `<=` todo lo derecho»; la terminación la da que cada subproblema es estrictamente menor, y el coste es una partición $O(n)$ por nivel con unos $\log_2 n$ niveles cuando los tamaños son comparables. Aquí no se acumula la pila: `quickSortHelp` itera el bucle `while lo < hi` y solo recurre sobre la partición más pequeña, de modo que la profundidad máxima es $O(\log n)$ aunque una partición repetidamente desequilibrada haga $O(n^2)$ el tiempo total.

**EN:** Worked example with `[2, 3, 1]`: the middle index is `1` and its pivot value is `3`; the left scan stops at once (the first item is `3`, not smaller) and the right scan stops too, because the last item is `1`. They are swapped, leaving `[1, 3, 2]` with `i = 2`, `j = 1`. On crossing, the boundary is `p = 1` and the parts are `[1]` (trivial) and `[3, 2]`, which sorts to `[2, 3]`. No merge is needed: everything on the left is `<=` everything on the right. The invariant is “everything left of `p` is `<=` everything right of it”; termination follows because every subproblem is strictly smaller, and the cost is one $O(n)$ partition per level over about $\log_2 n$ levels when splits are comparable. The stack does not accumulate here: `quickSortHelp` loops over `while lo < hi` and recurses only into the smaller partition, so maximum depth is $O(\log n)$ even when a repeatedly unbalanced split makes total time $O(n^2)$.

### Merge Sort: ordenar antes de unir / Merge Sort: sort before joining

**ES:** Merge no adivina un pivote: divide por tamaño hasta llegar a piezas trivialmente ordenadas y resuelve el problema de **unir dos secuencias ya ordenadas**. Entre las dos cabezas, la menor es el mínimo global pendiente, porque cada cabeza es el mínimo de su propia parte. La invariante de `merge` es que lo ya escrito está ordenado y contiene exactamente los elementos consumidos; elegir la menor cabeza la conserva, y agotar ambas partes prueba orden y multiplicidad. La comparación `left(i) <= right(j)` prefiere la izquierda en el empate, que es lo que hace **estable** al algoritmo.

**EN:** Merge guesses no pivot: it divides by size until the pieces are trivially sorted, then solves **joining two already sorted sequences**. Of the two heads, the smaller is the global pending minimum, because each head is the minimum of its own part. `merge`'s invariant is that what is already written is ordered and contains exactly the consumed items; picking the smaller head preserves it, and exhausting both parts proves order and multiplicity. The `left(i) <= right(j)` comparison prefers the left on ties, which is what makes the algorithm **stable**.

**ES:** Ejemplo razonado con `[4, 1, 3, 2]`: se divide en `[4, 1]` y `[3, 2]`, cada mitad se convierte en `[1, 4]` y `[2, 3]` (caso base de tamaño 1 más fusión), y la fusión final elige `1`, `2`, `3`, `4`. Cada nivel recorre $O(n)$ valores y la división por mitades da $O(\log n)$ niveles sea cual sea el orden inicial, de ahí $O(n \log n)$ en todos los casos. El array auxiliar `result` evita desplazar repetidamente elementos pendientes, a cambio de memoria lineal $O(n)$. En esta implementación el caso base devuelve `arr.clone()`, de modo que la entrada nunca se comparte ni se modifica, tal como exige el contrato incluso para cero o un elemento.

**EN:** Worked example with `[4, 1, 3, 2]`: it splits into `[4, 1]` and `[3, 2]`, each half becomes `[1, 4]` and `[2, 3]` (size-1 base case plus merge), and the final merge picks `1`, `2`, `3`, `4`. Every level scans $O(n)$ values and halving gives $O(\log n)$ levels regardless of the initial order, hence $O(n \log n)$ in all cases. The auxiliary `result` array avoids repeatedly shifting pending items, at the cost of $O(n)$ linear memory. In this implementation the base case returns `arr.clone()`, so the input is never shared nor modified, as the contract requires even for zero or one element.

### Heap Sort: conservar solo el orden necesario / Heap Sort: retain only the needed order

**ES:** Una cola FIFO atiende por llegada; una cola de prioridad atiende por prioridad. El heap es la base de la segunda idea: no ordena todos los valores entre sí, solo garantiza que cada padre de un max-heap sea `>=` sus hijos, y por transitividad la raíz es un máximo global. Los hermanos no tienen orden obligatorio. El árbol es **completo**, lo que permite guardar los nodos implícitamente en el array, sin objetos `Node`, con hijos `2i + 1` y `2i + 2`. Ese es el «heap plano» que la especificación prefiere y que aquí se implementa sobre el propio `Array[Int]`.

**EN:** A FIFO queue serves by arrival; a priority queue serves by priority. A heap underpins the second idea: it does not order all values against one another, only ensures each max-heap parent is `>=` its children, and by transitivity the root is a global maximum. Siblings need no particular order. The tree is **complete**, which lets nodes be stored implicitly in the array, with no `Node` objects, at child indices `2i + 1` and `2i + 2`. This is the “flat heap” the specification prefers, implemented here over the `Array[Int]` itself.

**ES:** `siftDown` recibe subárboles hijos que ya son heaps; si el padre es menor que el **mayor** de sus hijos, intercambiarlos arregla ese nivel y deja un posible defecto solo más abajo. Elegir el hijo menor no garantizaría la reparación. Es iterativo (`current` desciende), así que usa $O(1)$ memoria y $O(\log n)$ pasos. `heapBuild` empieza en el último padre (`n / 2 - 1` hacia atrás), para que los hijos estén listos cuando se necesiten; cerca de la mitad de los nodos son hojas, un cuarto solo baja un nivel, etc., y la suma ponderada por altura queda en $O(n)$.

**EN:** `siftDown` receives child subtrees that are already heaps; if the parent is smaller than its **larger** child, swapping them repairs that level and leaves any defect only below. Choosing the smaller child would not guarantee the repair. It is iterative (`current` descends), so it uses $O(1)$ memory and $O(\log n)$ steps. `heapBuild` starts at the last parent (`n / 2 - 1` backwards), so children are ready when needed; roughly half the nodes are leaves, a quarter can descend only one level, and so on, leaving the height-weighted sum at $O(n)$.

**ES:** Ejemplo razonado con `[2, 1, 3]`: `heapBuild` empieza en el padre del índice `0`, compara con el mayor hijo (`3`) y lo sube, quedando `[3, 1, 2]`. La extracción intercambia la raíz con el último elemento activo y reduce el heap a `[0, 2)`: queda `[2, 1 | 3]`, y `siftDown(arr, 2, 0)` no cambia nada porque solo queda un padre sin hijos. Otra extracción deja `[1 | 2, 3]`. La invariante de la fase de extracción es «prefijo que es heap, sufijo ordenado, todo valor del prefijo `<=` todo valor del sufijo», y es lo que la suite comprueba tras cada extracción. Cada extracción cuesta $O(\log n)$ y hay $O(n)$, de ahí $O(n \log n)$ en el peor caso; no se usa in-order, porque el heap `[3, 1, 2]` daría `1, 3, 2`.

**EN:** Worked example with `[2, 1, 3]`: `heapBuild` starts at index `0`'s parent role, compares against the larger child (`3`) and lifts it, yielding `[3, 1, 2]`. Extraction swaps the root with the last active item and shrinks the heap to `[0, 2)`: `[2, 1 | 3]`, and `siftDown(arr, 2, 0)` changes nothing because only one childless parent remains. Another extraction leaves `[1 | 2, 3]`. The extraction-phase invariant is “heap prefix, sorted suffix, every prefix value `<=` every suffix value”, and that is what the suite checks after each extraction. Each extraction costs $O(\log n)$ and there are $O(n)$ of them, hence $O(n \log n)$ worst case; in-order is not used, because heap `[3, 1, 2]` would yield `1, 3, 2`.

### Rojo-negro LLRB: ordenar enlaces sin formar una cadena / Red-black LLRB: order links without forming a chain

**ES:** Un ABB sí impone orden entre subárboles: todas las claves izquierdas son menores y todas las derechas mayores. Insertar una secuencia creciente en un ABB sin balance puede formar una cadena y costar $O(n^2)$ en total. El rojo-negro añade reglas que acotan la altura: caminos con la misma altura negra y sin dos rojos consecutivos, de modo que un camino tiene como mucho el doble de pasos que su altura negra y la altura queda en $O(\log(d+1))$ con `d` claves distintas. LLRB 2-3 interpreta un enlace rojo izquierdo como la unión de dos nodos binarios en un nodo lógico de dos claves; los enlaces negros separan esos nodos lógicos. Insertar en rojo conserva la altura negra aunque cree temporalmente un enlace derecho rojo o dos rojos seguidos: la rotación izquierda normaliza el enlace derecho, la rotación derecha reorganiza dos rojos izquierdos consecutivos y el cambio de colores divide un nodo lógico temporal de tres claves y propaga la reparación hacia arriba. Al cerrar cada inserción completa se pinta negra la raíz.

**EN:** A BST does order its subtrees: every left key is smaller, every right key larger. Inserting an increasing sequence into an unbalanced BST can build a chain and cost $O(n^2)$ overall. Red-black rules bound height: paths share the same black height and never chain two reds, so a path has at most twice its black height in steps and height stays at $O(\log(d+1))$ with `d` distinct keys. LLRB 2-3 reads a red left link as joining two binary nodes into a logical two-key node; black links separate those logical nodes. Inserting red preserves black height even though it may temporarily create a red right link or consecutive reds: left rotation normalises the right link, right rotation reorganises two consecutive left reds, and colour flipping splits a temporary three-key logical node while propagating repair upward. Each completed insertion blackens the root.

**ES:** El nodo propio del módulo, `RedBlackNode`, guarda `key: Int` (inmutable), `count: Int` (multiplicidad positiva, no tamaño de subárbol), `isRed: Boolean` (color del enlace **entrante**, no un estado del nodo) y los dos hijos `left`/`right`, que son `null` en ausencia. No hay enlace al padre: la inserción es recursiva y devuelve la raíz del subárbol, y el color se transfiere en cada rotación. `count` permite conservar duplicados con un solo nodo por clave: reinsertar `2` incrementa su contador en vez de crear otro nodo, y la emisión in-order escribe la clave `count` veces.

**EN:** The module's own `RedBlackNode` holds `key: Int` (immutable), `count: Int` (positive multiplicity, not subtree size), `isRed: Boolean` (colour of the **incoming** link, not a node state), and the `left`/`right` children, which are `null` when absent. There is no parent link: insertion is recursive and returns the subtree root, and colour is transferred on each rotation. `count` preserves duplicates with one node per key: re-inserting `2` increments its counter instead of creating another node, and in-order emission writes the key `count` times.

**ES:** Ejemplo razonado insertando `1`, `2`, `3`. Insertar `1` crea un nodo rojo que la inserción completa pinta negro. Insertar `2` cuelga un hijo derecho rojo; la condición `isRed(right) && !isRed(left)` dispara `rotateLeft`, que deja raíz `2` negra con hijo izquierdo `1` rojo. Insertar `3` cuelga `3` como hijo derecho rojo de `2`; `rotateLeft` deja raíz `3` con hijo izquierdo `2` rojo, y entonces `rotateRight` reorganiza y `flipColors` reparte los colores; el resultado final es raíz `2` negra con dos hijos negros `1` y `3`, ya equilibrado. Una rotación preserva el orden porque las claves mantienen la misma secuencia in-order aunque cambien de padre; in-order emite subárbol izquierdo, clave repetida según contador y subárbol derecho, lo que por inducción prueba salida ordenada y multiplicidad completa. Construir cuesta $O(n \log(d+1))$ y emitir $\Theta(n)$ —$O(1)$ amortizado por `+=`, nunca concatenando listas—, no $O(\log n)$.

**EN:** Worked example inserting `1`, `2`, `3`. Inserting `1` creates a red node that the completed insertion blackens. Inserting `2` hangs a red right child; the `isRed(right) && !isRed(left)` condition triggers `rotateLeft`, leaving black root `2` with red left child `1`. Inserting `3` hangs `3` as a red right child of `2`; `rotateLeft` leaves root `3` with red left child `2`, then `rotateRight` reorganises and `flipColors` spreads the colours; the final result is black root `2` with two black children `1` and `3`, already balanced. Rotation preserves order because keys keep the same in-order sequence even when parents change; in-order emits left subtree, key repeated by count, then right subtree, which by induction proves sorted output and full multiplicity. Construction costs $O(n \log(d+1))$ and emission $\Theta(n)$ —$O(1)$ amortised per `+=`, never concatenating lists—, not $O(\log n)$.

### Qué significa «eficiente» aquí / What “efficient” means here

**ES:** En el modelo de solo comparaciones, `n` valores distintos pueden llegar en `n!` órdenes y distinguirlos exige al menos $\log_2(n!) = \Omega(n \log n)$ comparaciones en el peor caso. Merge, heap y árbol balanceado alcanzan ese orden asintótico; Quick lo alcanza en promedio, no en todo caso, porque un pivote en el índice medio no es la mediana de los valores. El módulo no promete que un algoritmo gane siempre en tiempo real: acceso, copias y asignaciones importan, y por eso la tabla de operaciones declara la memoria auxiliar de cada uno.

**EN:** Under comparison-only sorting, `n` distinct values can arrive in `n!` orders and distinguishing them needs at least $\log_2(n!) = \Omega(n \log n)$ worst-case comparisons. Merge, heap, and balanced-tree sorting attain that asymptotic order; Quick does so on average, not in every case, because a middle-index pivot is not the value median. The module does not promise that one algorithm always wins in wall-clock time: access, copies, and allocation matter, which is why the operations table declares each one's auxiliary memory.

---

## 🧩 Decisiones de diseño / Design decisions

| Decisión / Decision | Alternativa considerada / Alternative | Razón / Reason |
|---|---|---|
| Quick y heap **in-place** devolviendo el mismo `Array[Int]` (`eq`) | Copiar la entrada y ordenar la copia | Es la variante V1 que la especificación denomina de referencia para estos dos algoritmos; el llamador que necesite conservar la entrada puede clonarla, y el ahorro es $O(n)$ de memoria en ambos. La suite verifica la identidad con `eq`, no solo la igualdad de contenido. / This is the V1 variant the specification calls the reference for these two algorithms; a caller needing to keep the input can clone it, and the saving is $O(n)$ memory in both. The suite checks identity with `eq`, not just content equality. |
| Merge y rojo-negro devuelven **siempre** un array nuevo, incluso para 0 o 1 elemento | Devolver el mismo array en el caso base para ahorrar una copia | La especificación exige explícitamente no modificar la entrada ni compartir el contenedor cuando es mutable, también en los casos triviales. El coste es una copia $O(n)$ que ya forma parte del $O(n)$ auxiliar prometido. / The specification explicitly forbids modifying the input or sharing the container when it is mutable, trivial cases included. The cost is an $O(n)$ copy already covered by the promised $O(n)$ auxiliary bound. |
| Heap **plano** sobre el propio array | Nodos `Node` enlazados con hijos por referencia | El heap completo admite representación implícita con hijos `2i + 1`/`2i + 2`, que da acceso $O(1)$ y $O(1)$ de memoria auxiliar. Una lista enlazada degradaría el algoritmo a $O(n^2 \log n)$, lo que el contrato prohíbe. / A complete heap admits implicit representation with children `2i + 1`/`2i + 2`, giving $O(1)$ access and $O(1)$ auxiliary memory. A linked list would degrade the algorithm to $O(n^2 \log n)$, which the contract forbids. |
| Nodo propio `RedBlackNode` con `isRed: Boolean` | Enumeración `color` con `RED`/`BLACK`, o nodo tomado de los módulos 06/07 | En LLRB el color describe el **enlace entrante**, no un estado independiente del nodo; un booleano expresa exactamente eso y evita una rama muerta. La especificación exige un nodo propio y prohíbe asumir un nodo de biblioteca. / In LLRB the colour describes the **incoming link**, not an independent node state; a boolean expresses exactly that and leaves no unreachable case. The specification requires an own node and forbids assuming a library node. |
| `count` por clave en lugar de un nodo por aparición | Insertar un nodo nuevo en cada duplicado | Un nodo por clave mantiene $O(d)$ nodos con `d` distintas, conserva todas las repeticiones al emitir y hace que reinsertar sea $O(1)$ adicional. Un nodo por aparición multiplicaría la memoria y rompería la cota de altura respecto de `d`. / One node per key keeps $O(d)$ nodes with `d` distinct values, preserves every repetition on emission, and makes re-insertion an extra $O(1)$. One node per occurrence would multiply memory and break the height bound in terms of `d`. |
| Recurrir solo sobre la partición menor en Quick | Recurrir sobre ambas partes | Acota la pila a $O(\log n)$ sin cambiar el tiempo. No corrige por sí solo las particiones costosas, pero elimina el riesgo de desbordar la pila en entradas que producen una partición de tamaño `n - 1`. / Bounds the stack to $O(\log n)$ without changing time. It does not fix expensive partitions by itself, but removes the risk of stack overflow on inputs that yield an `n - 1` split. |
| Suite única (`AnyFunSuite`) con grupos generados por bucles | Un archivo de suite por algoritmo | La suite es un único grupo lógico por artefacto: los casos de la especificación se comparten entre las cuatro operaciones del mismo contrato de ordenamiento, y solo las invariantes de heap y árbol tienen grupos propios. Un archivo por algoritmo duplicaría los datos y rompería la trazabilidad `caso → prueba`. / The suite is one logical group per artifact: specification cases are shared by the four operations of the same sorting contract, and only heap and tree invariants have their own groups. One file per algorithm would duplicate data and break `case → test` traceability. |

---

## 🔀 Adaptaciones idiomáticas / Idiomatic adaptations

| Especificación / Specification | Adaptación / Adaptation | Justificación / Justification |
|---|---|---|
| `absent` como ausencia conceptual | `null` nativo de Scala para `Array[Int]`, devuelto tal cual: `null → null` | Scala sobre JVM representa la ausencia de una referencia con `null`, y `Array[Int]` es una referencia que admite ese valor. Es un falso nativo que codifica ausencia —no un estado booleano de éxito— y se distingue de `Array.empty[Int]` (`!= null` con longitud 0) y de `Array(0)` y `Array(-1)`. No se introduce `Option`: la Fase 1 lo reserva para la Fase 4 y aquí no hay restricción del lenguaje que lo exija. / Scala on the JVM represents a missing reference with `null`, and `Array[Int]` is a reference that admits it. It is a native false encoding absence —not a boolean success status— and is distinguished from `Array.empty[Int]` (`!= null`, length 0) and from `Array(0)` and `Array(-1)`. `Option` is not introduced: Phase 1 reserves it for Phase 4 and no language restriction requires it here. |
| `quick_sort`, `merge_sort`, `heap_sort`, `red_black_tree_sort` | `quickSort`, `mergeSort`, `heapSort`, `redBlackTreeSort` | La convención de nombres de Scala es `camelCase` para métodos; los nombres siguen siendo reconocibles en la traza `caso → prueba` de la cobertura. / Scala's naming convention is `camelCase` for methods; the names stay recognisable in the coverage `case → test` map. |
| Nodo con campo `color: RED/BLACK` | `RedBlackNode` con `isRed: Boolean` | El color en LLRB es el del enlace entrante; un booleano evita representar un tercer estado imposible y hace que `isRed(null) == false` sea verificable sin centinelas. / LLRB colour is the incoming link's; a boolean avoids an impossible third state and makes `isRed(null) == false` checkable without sentinels. |
| `NIL` como hoja conceptual negra | `null` en `left`/`right` y comprobación previa con `isRed` | Los tipos opcionales del lenguaje pueden ser primitivas, y `null` es la representación directa de un hijo ausente; `isRed` corta antes de leer campos, de modo que nunca se accede a un `null`. / The language's optional types may be primitives, and `null` directly represents a missing child; `isRed` short-circuits before reading fields, so a `null` is never dereferenced. |
| `sift_down(arr, n, root)` con `0 <= root < n <= size(arr)` | `private[efficient_sort] def siftDown`, que no muta nada si la precondición no se cumple | La especificación pide proteger límites antes de indexar o restar uno a un tamaño. Aquí la guarda es explícita (`n <= arr.length && root >= 0 && root < n`), y la llamada inválida deja el array intacto en lugar de lanzar una excepción. / The specification asks to guard bounds before indexing or subtracting one from a size. Here the guard is explicit (`n <= arr.length && root >= 0 && root < n`) and an invalid call leaves the array untouched instead of throwing. |
| Superficie de prueba: «Vía A» o «Vía B» | **Vía A**: `heapBuild`, `siftDown`, `llrbInsert` y `appendInOrder` son `private[efficient_sort]`, y la suite —en el mismo paquete— inspecciona los campos de `RedBlackNode` | Scala permite visibilidad de paquete, que es exactamente el caso de Vía A previsto por la especificación. No se añade API pública de dominio ni se amplía el contrato, y la comprobación de invariantes vive en `src/test/`, nunca en un `isValid()` opaco dentro de `src/`. / Scala supports package visibility, which is exactly the Path A case the specification foresees. No public domain API is added and the contract is not widened, and invariant checking lives in `src/test/`, never in an opaque `isValid()` inside `src/`. |
| `copy_sequence(arr)` del pseudocódigo | `arr.clone()` en el caso base de Merge y el `toArray` del `ArrayBuffer` de salida en rojo-negro | Los valores son `Int` primitivos, así que copiar el contenedor basta y no hace falta copia profunda; `clone()` sobre un array de primitivos es la copia de contenedor $O(n)$ directa. / Values are primitive `Int`, so copying the container suffices and no deep copy is needed; `clone()` on a primitive array is the idiomatic $O(n)$ container copy. |
| Un archivo `src/efficient_sort.ext` y `test/run_tests.ext` | `src/main/scala/efficient_sort/EfficientSort.scala` y `src/test/scala/efficient_sort/EfficientSortTests.scala`, sin `run_tests` | Layout estándar de sbt, con descubrimiento y ejecución de suites por `sbt test` y propagación del fallo al proceso. Es la misma adaptación de las bases del lenguaje y conserva la separación `src/` / `test/`. / Standard sbt layout, with suite discovery and execution by `sbt test` and failure propagation to the process. It is the same adaptation as the language references and keeps the `src/` / `test/` split. |
| `Slicing` de subsecuencias en Merge | `arr.slice(begin, end)` con extremo final **exclusivo** | Coincide con el `slice(arr, begin, end)` del pseudocódigo, que ya declara el extremo final exclusivo; `slice(0, mid)` y `slice(mid, length)` dividen por mitades exactas. / It matches the pseudocode's `slice(arr, begin, end)`, which already declares an exclusive end; `slice(0, mid)` and `slice(mid, length)` split into exact halves. |

---

## 🚨 Indicadores de fallo / Failure indicators

| Operación / Operation | Situación de fallo / Failure situation | Indicador / Indicator | Ejemplo / Example |
|---|---|---|---|
| `quickSort(arr)` | Entrada ausente | `null` devuelto sin tocar nada | `EfficientSort.quickSort(null) == null` |
| `mergeSort(arr)` | Entrada ausente | `null` devuelto sin excepción de validación | `EfficientSort.mergeSort(null) == null` |
| `heapSort(arr)` | Entrada ausente | `null` devuelto sin excepción de validación | `EfficientSort.heapSort(null) == null` |
| `redBlackTreeSort(arr)` | Entrada ausente | `null` devuelto sin excepción de validación | `EfficientSort.redBlackTreeSort(null) == null` |
| `siftDown(arr, n, root)` (superficie de prueba) | Precondición `0 <= root < n <= arr.length` incumplida, o `arr` ausente | No muta el array y no lanza excepción; la llamada es inocua | `EfficientSort.siftDown(Array(1), 0, 0)` deja `Array(1)` |
| `appendInOrder(node, result)` (superficie de prueba) | Árbol ausente | No emite nada: `result` queda vacío | `EfficientSort.appendInOrder(null, buf)` deja `buf.isEmpty` |
| Entrada ausente / Absent input | `null` frente a `[]`, `[0]` y `[-1]` | `null` (ausencia nativa), distinto de vacío presente | `sort(null) == null`, `sort(Array.empty[Int]) != null` |

**ES:** No hay excepciones de validación ni códigos numéricos o booleanos de éxito: el éxito devuelve la colección ordenada. Las cuatro operaciones del contrato comparten el mismo indicador de ausencia, y la suite lo comprueba por separado de `[]`, `[0]` y `[-1]` para que ningún falso nativo se confunda con un resultado válido.

**EN:** There are no validation exceptions or numeric or boolean success codes: success returns the sorted collection. The four contract operations share the same absence indicator, and the suite checks it separately from `[]`, `[0]`, and `[-1]` so that no native false is confused with a valid result.

---

## ✅ Cobertura de pruebas / Test coverage

| Caso de la especificación / Specification case | Cubierto / Covered | Prueba / Test | Notas / Notes |
|---|---|:--:|---|
| Secuencia desordenada / Unordered sequence (`[12, 11, 13, 5, 6, 7]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts unordered sequence`) | Los cuatro algoritmos comparten el caso: valor esperado, longitud, orden y frecuencias. / All four algorithms share the case: expected value, length, order, and frequencies. |
| Secuencia con duplicados / Sequence with duplicates (`[4, 10, 3, 5, 1, 4]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts sequence with duplicates`) | Verifica que el `4` repetido aparece dos veces. / Checks the repeated `4` appears twice. |
| Todos iguales / All equal (`[5, 5, 5]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts all equal`) | Cubre la igualdad frente al pivote en Quick. / Covers equality against the pivot in Quick. |
| Ascendente / Ascending (`[1, 2, 3, 4, 5]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts ascending`) | Entrada ya ordenada, que en Quick fuerza particiones desequilibradas con pivote central. / Already-sorted input, which forces unbalanced splits in Quick with a middle pivot. |
| Secuencia ordenada inversamente / Reverse-ordered sequence (`[9, 8, 7, 6, 5, 4]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts reverse-ordered sequence`) | Caso desfavorable de Quick y del ABB sin balance. / Unfavourable case for Quick and for an unbalanced BST. |
| Secuencia de tamaño impar y par / Odd and even sized sequences (`[3, 1, 2]`, `[4, 2, 1, 3]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts odd sized sequence`, `... even sized sequence`) | Tamaño impar y par en dos pruebas separadas. / Odd and even sizes in two separate tests. |
| Secuencia con negativos / Sequence with negatives (`[0, -5, 7, -2, 3]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts sequence with negatives`) | Confirma que el dominio incluye negativos y el `0` real. / Confirms the domain includes negatives and a real `0`. |
| Dos elementos / Two elements (`[2, 1]`, `[1, 2]`, `[1, 1]`) | Sí / Yes | `EfficientSortTests.scala:78` (`... two elements descending`, `... two elements ascending`, `... two equal elements`) | Tres pruebas, una por variante. / Three tests, one per variant. |
| Negativos repetidos / Repeated negatives (`[-1, 0, -1]`) | Sí / Yes | `EfficientSortTests.scala:78` (`<algoritmo> sorts repeated negatives`) | Un `-1` repetido no puede confundirse con ausencia. / A repeated `-1` cannot be confused with absence. |
| Un solo elemento y vacía / Single element and empty (`[1]`, `[]`) | Sí / Yes | `EfficientSortTests.scala:78` (`... single element`, `... empty sequence`) | Dos pruebas; la vacía exige salida presente de longitud 0. / Two tests; the empty one requires a present zero-length output. |
| Entrada ausente, si es representable / Absent input, if representable | Sí / Yes | `EfficientSortTests.scala:85` (`<algoritmo> returns absent for absent input`) y `EfficientSortTests.scala:88` (`... distinguishes absent from empty, [0] and [-1]`) | `null → null` más la distinción explícita frente a presente vacío, `[0]` y `[-1]`. / `null → null` plus explicit distinction from present empty, `[0]`, and `[-1]`. |
| Propiedad in-place (Quick, Heap) | Sí / Yes | `EfficientSortTests.scala:98` (`<algoritmo> keeps identity of the input for <caso>`) | 14 pruebas por algoritmo; `result eq copy` más contenido ordenado. / 14 tests per algorithm; `result eq copy` plus sorted content. |
| Propiedad por copia (Merge, rojo-negro) | Sí / Yes | `EfficientSortTests.scala:106` (`<algoritmo> preserves input and returns a new array for <caso>`) | 14 pruebas por algoritmo; `!(result eq copy)` y entrada sin cambios, también para vacío y singleton. / 14 tests per algorithm; `!(result eq copy)` and input unchanged, empty and singleton included. |
| Invariantes del heap tras construir y tras cada extracción | Sí / Yes | `EfficientSortTests.scala:130` (`heap build and extraction invariants hold for <caso>`) | 7 casos; padre `>=` hijos, frecuencias, sufijo ordenado y prefijo `<=` sufijo en cada paso; usa tamaño impar con solo hijo izquierdo. / 7 cases; parent `>=` children, frequencies, sorted suffix, prefix `<=` suffix at every step; uses an odd size with a left child only. |
| Invariantes rojo-negro tras cada inserción completa | Sí / Yes | `EfficientSortTests.scala:188` (`red-black invariants hold after each insertion for <caso>`) | 6 casos de referencia `[1, 2]`, `[3, 2, 1]`, `[3, 1, 2]`, propagación ascendente y descendente y contadores; orden ABB con límites de ancestros, raíz negra, sin rojo-rojo, sin enlace rojo derecho, igual altura negra y suma de contadores. / 6 reference cases; BST order with ancestor bounds, black root, no red-red, no red right link, equal black height, and count sum. |
| Emisión in-order sobre árbol ausente | Sí / Yes | `EfficientSortTests.scala:198` (`appendInOrder on an absent tree emits nothing`) | La emisión sobre `null` no escribe nada. / Emission over `null` writes nothing. |

**ES:** Mapa `unidad/variante → casos aplicables → grupo lógico → archivo/suite → runner`, según la organización ya existente (no se rediseña):

- **Quick Sort `quickSort` (in-place) →** 14 casos de ordenación + ausente/distinción + 14 de identidad → grupo lógico «casos compartidos del contrato de ordenamiento» y «propiedad in-place» → `EfficientSortTests.scala` (`EfficientSortTests`) → `sbt test` (ScalaTest `AnyFunSuite`).
- **Heap Sort `heapSort` (in-place, heap plano) →** los mismos casos compartidos + 7 de invariantes de heap → los grupos anteriores más «invariantes de heap» → misma suite → mismo runner.
- **Merge Sort `mergeSort` (copia, estable) →** casos compartidos + 14 de propiedad por copia → «casos compartidos» y «propiedad por copia» → misma suite → mismo runner.
- **Rojo-negro `redBlackTreeSort` (copia) →** casos compartidos + 14 de propiedad por copia + 6 de invariantes del árbol + 1 de emisión sobre `null` → «casos compartidos», «propiedad por copia» e «invariantes rojo-negro» → misma suite → mismo runner.

**EN:** `unit/variant → applicable cases → logical group → file/suite → runner` map, following the existing organisation (not redesigned):

- **Quick Sort `quickSort` (in-place) →** 14 sorting cases + absent/distinction + 14 identity ones → “shared sorting-contract cases” and “in-place ownership” groups → `EfficientSortTests.scala` (`EfficientSortTests`) → `sbt test` (ScalaTest `AnyFunSuite`).
- **Heap Sort `heapSort` (in-place, flat heap) →** the same shared cases + 7 heap-invariant ones → the previous groups plus “heap invariants” → same suite → same runner.
- **Merge Sort `mergeSort` (copying, stable) →** shared cases + 14 copying-ownership ones → “shared cases” and “copying ownership” → same suite → same runner.
- **Red-black `redBlackTreeSort` (copying) →** shared cases + 14 copying-ownership ones + 6 tree-invariant ones + 1 emission-over-`null` → “shared cases”, “copying ownership”, and “red-black invariants” → same suite → same runner.

**ES:** El caso «secuencia desordenada» y sus compañeros se comparten entre los cuatro algoritmos porque pertenecen al **mismo contrato** (orden ascendente conservando repeticiones); los casos de invariantes solo se aplican a la variante que los tiene. Son 134 pruebas de framework para 11 casos de la especificación más 2 escenarios de propiedad y 2 grupos de invariantes: los contadores no tienen por qué coincidir, porque un caso produce una prueba por algoritmo y porque identidad y propiedad se enumeran por caso.

**EN:** The “unordered sequence” case and its companions are shared across the four algorithms because they belong to the **same contract** (ascending order preserving repetitions); invariant cases apply only to the variant that has them. The 134 framework tests cover 11 specification cases plus 2 ownership scenarios and 2 invariant groups: counts need not match, because one case yields one test per algorithm and because identity and ownership are enumerated per case.

---

## ⚠️ Limitaciones conocidas / Known limitations

| Limitación / Limitation | Impacto / Impact | Alternativa o plan / Workaround or plan |
|---|---|---|
| Dominio restringido a `Int` y a `Array[Int]` | No admite claves genéricas ni otras secuencias indexables | Es el dominio que fija la especificación; la parametrización genérica corresponde a fases posteriores. / It is the domain the specification fixes; generic parametrisation belongs to later phases. |
| Quick Sort recursivo/a la medida con pivote determinista en el índice central | Una entrada adversa sigue costando $O(n^2)$ en tiempo | Es el peor caso admitido por el contrato; la recursión sobre la parte menor acota la pila, no el tiempo. Un pivote aleatorio o mediana-de-tres cambiaría el contrato acordado. / It is the worst case the contract admits; recursing on the smaller part bounds the stack, not the time. A random pivot or median-of-three would change the agreed contract. |
| `llrbInsert` y `appendInOrder` son recursivos | La profundidad depende de la altura $O(\log(d+1))$ del árbol; con árboles enormes el límite de pila de la JVM podría alcanzarse | La altura acotada es precisamente lo que el balance garantiza; no hay versión iterativa en Fase 1. / The bounded height is exactly what balancing guarantees; there is no iterative version in Phase 1. |
| Sin búsqueda, borrado ni cola de prioridad | El módulo no expone esas operaciones sobre el árbol ni sobre el heap | La especificación solo exige las cuatro operaciones de ordenamiento; la cola de prioridad completa pertenece a `structures/`. / The specification only requires the four sorting operations; the full priority queue belongs to `structures/`. |
| `null` como indicador de ausencia | Los compiladores modernos de Scala no lo advierten en tipos de referencia | Es la representación de ausencia sancionada en Fase 1, verificada por la suite; `Option` se reserva para la Fase 4. / It is the absence representation sanctioned in Phase 1 and checked by the suite; `Option` is reserved for Phase 4. |

---

## 📝 Notas de implementación / Implementation Notes

- **ES:** Recursión e iteración. `quickSortHelp` es un bucle `while` que recurre solo sobre la partición menor, así que la pila es $O(\log n)$; `siftDown` es completamente iterativo ($O(1)$ memoria); `mergeSort`, `llrbInsert` y `appendInOrder` son recursivos. Scala no garantiza optimización de llamada final, y aquí no se necesita: `llrbInsert` y `appendInOrder` no son recursivos finales, pero su profundidad está acotada por la altura $O(\log(d+1))$ del árbol balanceado, no por `n`.
- **EN:** Recursion and iteration. `quickSortHelp` is a `while` loop that recurses only into the smaller partition, so the stack is $O(\log n)$; `siftDown` is fully iterative ($O(1)$ memory); `mergeSort`, `llrbInsert`, and `appendInOrder` are recursive. Scala does not guarantee tail-call optimisation, and none is needed here: `llrbInsert` and `appendInOrder` are not tail-recursive, but their depth is bounded by the balanced tree's $O(\log(d+1))$ height, not by `n`.
- **ES:** Mutabilidad y propiedad. Los arrays de Scala son mutables y se pasan por referencia. Quick y heap ordenan el propio array y devuelven la misma referencia; merge y rojo-negro nunca escriben en la entrada: el caso base de merge clona y `redBlackTreeSort` construye un array nuevo desde `ArrayBuffer`. Los valores son `Int` primitivos, de modo que copiar el contenedor basta y no hay objetos que clonar.
- **EN:** Mutability and ownership. Scala arrays are mutable and passed by reference. Quick and heap sort the array itself and return the same reference; merge and red-black never write to the input: merge's base case clones and `redBlackTreeSort` builds a new array from the `ArrayBuffer`. Values are primitive `Int`, so copying the container suffices and there are no objects to clone.
- **ES:** Manejo de ausencia y errores. `null` se comprueba **antes** de leer tamaño o contenido en las cuatro operaciones; no hay excepciones de validación ni códigos de éxito. `isRed(null)` es falso y la guarda de `siftDown` evita indexar fuera de rango sin lanzar, por lo que ningún falso nativo se confunde con un resultado válido.
- **EN:** Absence and error handling. `null` is checked **before** reading size or content in all four operations; there are no validation exceptions or success codes. `isRed(null)` is false and `siftDown`'s guard avoids out-of-range indexing without throwing, so no native false is confused with a valid result.
- **ES:** Ayudas internas de inspección (Vía A). `heapBuild`, `siftDown`, `llrbInsert` y `appendInOrder` son `private[efficient_sort]`, y `RedBlackNode` también es privado al paquete con sus campos legibles. La suite está en el mismo paquete y de ahí obtiene la observabilidad de invariantes tras cada paso; no se añadió API pública ni `isValid()` en `src/`. `partition`, `merge`, `swap`, `rotateLeft`, `rotateRight`, `flipColors` e `isRed` son `private` al objeto porque la suite no los necesita.
- **EN:** Internal inspection helpers (Path A). `heapBuild`, `siftDown`, `llrbInsert`, and `appendInOrder` are `private[efficient_sort]`, and `RedBlackNode` is likewise package-private with readable fields. The suite sits in the same package and obtains invariant observability after each step from them; no public API or `isValid()` was added in `src/`. `partition`, `merge`, `swap`, `rotateLeft`, `rotateRight`, `flipColors`, and `isRed` are `private` to the object because the suite does not need them.
- **ES:** Memoria. Quick y heap usan $O(\log n)$ de pila y $O(1)$ auxiliar; merge usa $O(n)$ de buffer de fusión más $O(n)$ de copias acumuladas por nivel; el árbol reserva $O(d)$ nodos y la emisión $O(n)$ de `ArrayBuffer`, que crece amortizado. No se libera memoria manualmente: la JVM la gestiona.
- **EN:** Memory. Quick and heap use $O(\log n)$ stack and $O(1)$ auxiliary space; merge uses an $O(n)$ merge buffer plus $O(n)$ cumulative copies per level; the tree allocates $O(d)$ nodes and emission an $O(n)$ `ArrayBuffer` that grows amortised. Memory is not released manually: the JVM manages it.
- **ES:** Organización de la suite. Un único `AnyFunSuite` con grupos generados por bucles sobre datos declarados (`sortCases`, `heapCases`, `treeCases`), de modo que cada prueba parte de un clon aislado y no comparte estado con las demás. `sbt test` descubre la suite y devuelve un código de salida distinto de cero si alguna prueba falla.
- **EN:** Suite organisation. A single `AnyFunSuite` with groups generated by loops over declared data (`sortCases`, `heapCases`, `treeCases`), so every test starts from an isolated clone and shares no state with the others. `sbt test` discovers the suite and exits non-zero if any test fails.

---

## 🔍 Checklist de validación / Validation checklist

- [x] **ES:** La suite nativa se ejecutó y su salida real está copiada en este README. / **EN:** The native suite ran and its real output is copied in this README.
- [x] **ES:** _Algoritmos y operaciones_ incluye explicación teórica (idea, invariantes, terminación, coste) y ejemplo razonado cuando el módulo pertenece a Core. / **EN:** _Algorithms & Operations_ includes theoretical explanation (idea, invariants, termination, cost) and a worked example for Core modules.
- [x] **ES:** Cada caso de la especificación tiene su fila en _Cobertura de pruebas_ (o `Omitido` con razón). / **EN:** Every specification case has its row in _Test coverage_ (or `Omitted` with a reason).
- [x] **ES:** Cada desviación del pseudocódigo, representación (incluyendo `Option`/`Maybe` por restricción para `absent`) o ubicación esperada está en _Adaptaciones idiomáticas_. / **EN:** Every deviation from pseudocode, representation (including `Option`/`Maybe` by restriction for `absent`), or expected location is in _Idiomatic adaptations_.
- [x] **ES:** Cada operación con fallo posible y coste real/mutabilidad está en _Indicadores de fallo_ y _Algoritmos y operaciones_. / **EN:** Every fallible operation and actual cost/mutability is in _Failure indicators_ and _Algorithms & Operations_.
- [x] **ES:** No hay rutas absolutas del autor, credenciales ni salidas inventadas. / **EN:** No author absolute paths, credentials, or invented outputs.
- [x] **ES:** Los enlaces relativos resuelven dentro del repositorio y el documento es bilingüe. / **EN:** Relative links resolve inside the repository and the document is bilingual.
- [x] **ES:** Ninguna sección repite en bloque lo que ya dice la especificación. / **EN:** No section copies the specification verbatim.

---

## 📚 Referencias / References

| Tipo / Kind | Referencia / Reference |
|---|---|
| Especificación / Specification | [`08_Efficient_Sort.md`](../../../../docs/core/algorithms/08_Efficient_Sort.md) |
| Guía por familias / Family guide | [`08_Efficient_Sort.md`](../../../../docs/implementations/08_Efficient_Sort.md) |
| Primera base del lenguaje / First language reference | `data_structures_basics` — [`../data_structures_basics/`](../data_structures_basics/) |
| Segunda base del lenguaje / Second language reference | `numbers` — [`../../foundations/numbers/`](../../foundations/numbers/) |
| Guía de inicialización / Initialisation guide | [`00_Project_Initialization_Guide.md`](../../../../docs/core/00_Project_Initialization_Guide.md) |
| Adaptaciones idiomáticas / Idiomatic adaptations | [`AGENT_Template.md`](../../../../docs/AGENT_Template.md) |
| Validación de la documentación / Documentation validation | [`WORKFLOW.md`](../../../../docs/WORKFLOW.md) |
| Documentación oficial del lenguaje / Language official docs | [Scala 3 Documentation](https://docs.scala-lang.org/) |

**ES:** De la primera base se toma la forma del README (secciones bilingües, tabla de archivos, nota de desviación de layout, tabla `caso → prueba` con referencias `archivo:línea`, cierre común) y la separación `src/` / `test/` de sbt. De la segunda base se toma el patrón de documentar el caso de ausencia de forma explícita en _Indicadores de fallo_ y _Notas de implementación_, y el uso de tablas de complejidad con memoria auxiliar declarada. Ninguna de las dos se copia en contenido, tipos, dominio ni agrupamiento: aquí manda la especificación 08.

**EN:** From the first reference comes the README form (bilingual sections, file table, layout-deviation note, `case → test` table with `file:line` references, common footer) and sbt's `src/` / `test/` split. From the second comes the pattern of documenting the absence case explicitly under _Failure indicators_ and _Implementation Notes_, and of using complexity tables with declared auxiliary memory. Neither is copied in content, types, domain, or grouping: specification 08 governs here.

---

## 🌐 Otras implementaciones / Other implementations

Este proyecto también está implementado en otros lenguajes. Explora el [repositorio principal](https://github.com/yorche3/programming_languages) para ver todas las versiones.

**EN:** This project is also implemented in other languages. Explore the [main repository](https://github.com/yorche3/programming_languages) to see all versions.

---

*[← Volver a Algoritmos Puros](../README.md)*

*🌐 [github.com/yorche3/programming_languages](https://github.com/yorche3/programming_languages) · [GitHub Pages](https://yorche3.github.io/programming_languages/)*
