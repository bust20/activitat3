import java.util.Comparator;

public class HeapSort {

    public static <E> void sort(E[] elements, Comparator<? super E> cmp) {
        new BinaryHeap<>(elements, cmp).heapSort();
    }

    public static <E extends Comparable<? super E>> void sort(E[] elements) {
        sort(elements, Comparator.naturalOrder());
    }


    static class BinaryHeap<E> {
        final E[] elements;
        final Comparator<? super E> comparator;
        int heapSize;

        BinaryHeap(E[] elements, Comparator<? super E> comparator) {
            this.elements = elements;
            this.comparator = comparator;
            this.heapSize = 0;
        }

        //punto de entrada
        void heapSort() {
            heapify();

            while (heapSize > 1) {
                //cambiar la raiz por el ultimo elemento
                swap(0, heapSize - 1);
                //reordenar el array con -1 de longitud
                heapSize--;
                siftDown(0);
            }
        }

        void heapify() {

            this.heapSize = elements.length;

            for (int i = (heapSize / 2) - 1; i >= 0; i--) {
                //comprobar si tiene hijos mas grandes
                siftDown(i);
            }
        }

        void siftDown(int i) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest;


            if (left >= this.heapSize) {
                // No existen hijos
                return;
            }

            if (right < this.heapSize) {
                //Existen los 2 hijos
                //cual es el hijo mayor
                largest = comparator.compare(elements[right], elements[left]) > 0 ? right : left;

            } else {
                //Existe solo hijo izquierdo
                largest = left;
            }

            //hace flata swap?
            if (comparator.compare(elements[largest], elements[i]) > 0) {
                swap(i, largest);
                //compruebo si del swap hacia abajo se cumplen las condiciones
                siftDown(largest);
            }

        }

        void swap(int i, int j) {
            E change = elements[i];
            elements[i] = elements[j];
            elements[j] = change;
        }

    }
}