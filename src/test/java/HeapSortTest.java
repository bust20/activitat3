import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class HeapSortTest {

    // ---------------------------------------------------------------
    // Utilidades
    // ---------------------------------------------------------------

    /** Crea un BinaryHeap sobre el array dado, con heapSize fijado a mano. */
    private static HeapSort.BinaryHeap<Integer> heapOf(Integer[] elements, int heapSize) {
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());
        heap.heapSize = heapSize;
        return heap;
    }

    /** Comprueba que las primeras 'size' posiciones cumplen la propiedad de max-heap. */
    private static boolean isMaxHeap(Integer[] elements, int size) {
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (elements[parent] < elements[i]) {
                return false;
            }
        }
        return true;
    }

    // ---------------------------------------------------------------
    // swap
    // ---------------------------------------------------------------

    @Test
    void swapExchangesTwoPositions() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.swap(0, 1);

        assertArrayEquals(new Integer[]{2, 1, 3, 4, 5}, elements);
    }

    @Test
    void swapFirstAndLast() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, 5);

        heap.swap(0, 4);

        assertArrayEquals(new Integer[]{5, 2, 3, 4, 1}, elements);
    }

    @Test
    void swapSamePositionDoesNothing() {
        Integer[] elements = {1, 2, 3};
        var heap = heapOf(elements, 3);

        heap.swap(1, 1);

        assertArrayEquals(new Integer[]{1, 2, 3}, elements);
    }

    // ---------------------------------------------------------------
    // siftDown
    // ---------------------------------------------------------------

    @Test
    void siftDownOnLeafDoesNothing() {
        Integer[] elements = {5, 4, 3, 1, 2};
        var heap = heapOf(elements, 5);

        heap.siftDown(4);   // hoja: sin hijos

        assertArrayEquals(new Integer[]{5, 4, 3, 1, 2}, elements);
    }

    @Test
    void siftDownDoesNothingWhenAlreadyInPlace() {
        Integer[] elements = {5, 4, 3, 1, 2};
        var heap = heapOf(elements, 5);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{5, 4, 3, 1, 2}, elements);
    }

    @Test
    void siftDownSwapsWithLargerChildWhenBothExist() {
        // hijos de la raíz: 3 y 9 -> debe cambiar con el 9 (derecho)
        Integer[] elements = {1, 3, 9};
        var heap = heapOf(elements, 3);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{9, 3, 1}, elements);
    }

    @Test
    void siftDownSwapsWithLeftChildWhenItIsLarger() {
        Integer[] elements = {1, 9, 3};
        var heap = heapOf(elements, 3);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{9, 1, 3}, elements);
    }

    @Test
    void siftDownWithOnlyLeftChild() {
        // heapSize = 2: el nodo 0 solo tiene hijo izquierdo
        Integer[] elements = {1, 5};
        var heap = heapOf(elements, 2);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{5, 1}, elements);
    }

    @Test
    void siftDownWithOnlyLeftChildAlreadyInPlace() {
        Integer[] elements = {5, 1};
        var heap = heapOf(elements, 2);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{5, 1}, elements);
    }

    @Test
    void siftDownSinksSeveralLevels() {
        // El 1 baja dos niveles: [1,5,3,4,2] -> [5,1,3,4,2] -> [5,4,3,1,2]
        Integer[] elements = {1, 5, 3, 4, 2};
        var heap = heapOf(elements, 5);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{5, 4, 3, 1, 2}, elements);
    }

    @Test
    void siftDownFromInnerNode() {
        // Nodo 1 (valor 2) con hijos 4 y 5 -> cambia con el 5
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, 5);

        heap.siftDown(1);

        assertArrayEquals(new Integer[]{1, 5, 3, 4, 2}, elements);
    }

    @Test
    void siftDownRespectsHeapSize() {
        // Con heapSize = 3 solo cuentan las posiciones 0..2; 100 y 50 no se tocan
        Integer[] elements = {1, 9, 2, 100, 50};
        var heap = heapOf(elements, 3);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{9, 1, 2, 100, 50}, elements);
    }

    @Test
    void siftDownWithEqualElementsDoesNotSwap() {
        Integer[] elements = {2, 2, 2};
        var heap = heapOf(elements, 3);

        heap.siftDown(0);

        assertArrayEquals(new Integer[]{2, 2, 2}, elements);
    }

    // ---------------------------------------------------------------
    // heapify
    // ---------------------------------------------------------------

    @Test
    void heapifySetsHeapSizeToArrayLength() {
        Integer[] elements = {8, 9, 12, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.heapify();

        assertEquals(5, heap.heapSize);
    }

    @Test
    void heapifyExampleFromAssignment() {
        // Ejemplo del enunciado: [8, 9, 12, 3, 7] -> [12, 9, 8, 3, 7]
        Integer[] elements = {8, 9, 12, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.heapify();

        assertArrayEquals(new Integer[]{12, 9, 8, 3, 7}, elements);
    }

    @Test
    void heapifyAscendingArray() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.heapify();

        assertArrayEquals(new Integer[]{5, 4, 3, 1, 2}, elements);
    }

    @Test
    void heapifyAlreadyAHeapDoesNotChangeIt() {
        Integer[] elements = {16, 14, 10, 8, 7, 9, 3, 2, 4, 1};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.heapify();

        assertArrayEquals(new Integer[]{16, 14, 10, 8, 7, 9, 3, 2, 4, 1}, elements);
    }

    @Test
    void heapifyEmptyArray() {
        Integer[] elements = {};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.heapify();

        assertEquals(0, heap.heapSize);
        assertArrayEquals(new Integer[]{}, elements);
    }

    @Test
    void heapifySingleElement() {
        Integer[] elements = {7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.heapify();

        assertEquals(1, heap.heapSize);
        assertArrayEquals(new Integer[]{7}, elements);
    }

    @Test
    void heapifyProducesMaxHeapOnRandomArrays() {
        Random random = new Random(42);
        for (int size = 0; size <= 60; size++) {
            Integer[] elements = new Integer[size];
            for (int i = 0; i < size; i++) {
                elements[i] = random.nextInt(100);
            }
            Integer[] original = elements.clone();
            var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

            heap.heapify();

            assertTrue(isMaxHeap(elements, size), "No es max-heap para tamaño " + size);
            // Mismos elementos, solo reorganizados
            Arrays.sort(original);
            Integer[] sortedResult = elements.clone();
            Arrays.sort(sortedResult);
            assertArrayEquals(original, sortedResult);
        }
    }

    // ---------------------------------------------------------------
    // heapSort (método de BinaryHeap)
    // ---------------------------------------------------------------

    @Test
    void heapSortSortsTheArray() {
        Integer[] elements = {8, 9, 12, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        heap.heapSort();

        assertArrayEquals(new Integer[]{3, 7, 8, 9, 12}, elements);
    }

    @Test
    void heapSortEmptyArrayDoesNotFail() {
        Integer[] elements = {};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());

        assertDoesNotThrow(heap::heapSort);
        assertArrayEquals(new Integer[]{}, elements);
    }

    // ---------------------------------------------------------------
    // HeapSort.sort (con y sin comparador)
    // ---------------------------------------------------------------

    @Test
    void sortEmptyArray() {
        Integer[] elements = {};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{}, elements);
    }

    @Test
    void sortSingleElement() {
        Integer[] elements = {42};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{42}, elements);
    }

    @Test
    void sortTwoElementsUnordered() {
        Integer[] elements = {2, 1};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{1, 2}, elements);
    }

    @Test
    void sortTwoElementsOrdered() {
        Integer[] elements = {1, 2};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{1, 2}, elements);
    }

    @Test
    void sortThreeElements() {
        Integer[] elements = {3, 1, 2};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{1, 2, 3}, elements);
    }

    @Test
    void sortAlreadySortedArray() {
        Integer[] elements = {1, 2, 3, 4, 5};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, elements);
    }

    @Test
    void sortReverseSortedArray() {
        Integer[] elements = {5, 4, 3, 2, 1};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, elements);
    }

    @Test
    void sortWithDuplicates() {
        Integer[] elements = {4, 2, 4, 1, 2, 3, 3, 1};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{1, 1, 2, 2, 3, 3, 4, 4}, elements);
    }

    @Test
    void sortAllEqualElements() {
        Integer[] elements = {7, 7, 7, 7, 7};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{7, 7, 7, 7, 7}, elements);
    }

    @Test
    void sortNegativeNumbers() {
        Integer[] elements = {3, -1, 0, -5, 2};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{-5, -1, 0, 2, 3}, elements);
    }

    @Test
    void sortAssignmentExample() {
        Integer[] elements = {8, 9, 12, 3, 7};

        HeapSort.sort(elements);

        assertArrayEquals(new Integer[]{3, 7, 8, 9, 12}, elements);
    }

    @Test
    void sortStrings() {
        String[] elements = {"pera", "manzana", "kiwi", "banana", "cereza"};

        HeapSort.sort(elements);

        assertArrayEquals(new String[]{"banana", "cereza", "kiwi", "manzana", "pera"}, elements);
    }

    @Test
    void sortWithReverseComparator() {
        Integer[] elements = {3, 1, 4, 1, 5, 9, 2, 6};

        HeapSort.sort(elements, Comparator.reverseOrder());

        assertArrayEquals(new Integer[]{9, 6, 5, 4, 3, 2, 1, 1}, elements);
    }

    @Test
    void sortWithCustomComparatorByLength() {
        String[] elements = {"ccc", "a", "dddd", "bb"};

        HeapSort.sort(elements, Comparator.comparingInt(String::length));

        assertArrayEquals(new String[]{"a", "bb", "ccc", "dddd"}, elements);
    }

    @Test
    void sortModifiesTheSameArray() {
        Integer[] elements = {3, 2, 1};
        Integer[] sameReference = elements;

        HeapSort.sort(elements);

        assertSame(sameReference, elements);
        assertArrayEquals(new Integer[]{1, 2, 3}, sameReference);
    }

    @Test
    void sortMatchesArraysSortOnRandomArrays() {
        Random random = new Random(1234);
        for (int size = 0; size <= 200; size++) {
            Integer[] elements = new Integer[size];
            for (int i = 0; i < size; i++) {
                elements[i] = random.nextInt(50) - 25;   // con duplicados y negativos
            }
            Integer[] expected = elements.clone();
            Arrays.sort(expected);

            HeapSort.sort(elements);

            assertArrayEquals(expected, elements, "Falla con tamaño " + size);
        }
    }

    @Test
    void sortLargeRandomArrayWithComparator() {
        Random random = new Random(99);
        Integer[] elements = new Integer[5000];
        for (int i = 0; i < elements.length; i++) {
            elements[i] = random.nextInt();
        }
        Integer[] expected = elements.clone();
        Arrays.sort(expected, Comparator.reverseOrder());

        HeapSort.sort(elements, Comparator.reverseOrder());

        assertArrayEquals(expected, elements);
    }
}
