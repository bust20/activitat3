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
        }

        void heapify() {

            this.heapSize = elements.length;

            for (int i = (heapSize / 2) - 1; i >= 0; i--) {
                //comprobar si tiene hijos mas grandes
                siftDown(i);
            }
        }

        void siftDown(int i) {


            if () {
                // No existen hijos

            } else if () {
                //Existen los 2 hijos

                //cual es el hijo mayor

                //hace falta swap?

            } else if () {
                //Existe solo hijo izquierdo

                //hace flata swap?

            }


            if (this.comparator.compare(elements[2 * i + 1], elements[i]) > 0) {
                swap(i, (2 * i + 1));
            } else if (this.comparator.compare(elements[2 * i + 2], elements[i]) > 0) {
                swap(i, (2 * i + 2));
            } else {

            }

        }

        void swap(int i, int j) {
            E change = elements[i];
            elements[i] = elements[j];
            elements[j] = change;
        }

    }
}