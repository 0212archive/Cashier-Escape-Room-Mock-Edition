package toko.sort;

import java.util.Comparator;

/** Algoritma pengurutan buatan sendiri. */
public final class Sorter {
    private Sorter() {}

    /** Merge sort; seharusnya stabil. */
    @SuppressWarnings("unchecked")
    public static <T> void mergeSort(T[] a, Comparator<? super T> c) {
        if (a.length < 2) return;
        T[] tmp = (T[]) new Object[a.length];
        merge(a, tmp, 0, a.length - 1, c);
    }

    private static <T> void merge(T[] a, T[] tmp, int lo, int hi, Comparator<? super T> c) {
        if (lo >= hi) return;
        int mid = (lo + hi) >>> 1;
        merge(a, tmp, lo, mid, c);
        merge(a, tmp, mid + 1, hi, c);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            if (c.compare(a[i], a[j]) < 0) tmp[k++] = a[i++];
            else tmp[k++] = a[j++];
        }
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        for (k = lo; k <= hi; k++) a[k] = tmp[k];
    }

    public static <T> void quickSort(T[] a, Comparator<? super T> c) {
        quick(a, 0, a.length - 1, c);
    }

    private static <T> void quick(T[] a, int lo, int hi, Comparator<? super T> c) {
        if (lo >= hi) return;
        T pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (c.compare(a[j], pivot) < 0) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        quick(a, lo, i - 1, c);
        quick(a, i + 1, hi - 1, c);
    }

    /** Legacy: dipertahankan untuk kompatibilitas. */
    public static <T> void bubbleSort(T[] a, Comparator<? super T> c) {
        for (int pass = 0; pass < a.length - 1; pass++) {
            for (int i = 0; i < a.length - 1 - pass; i++) {
                if (c.compare(a[i], a[i + 1]) > 0) swap(a, i, i + 1);
            }
        }
    }

    private static <T> void swap(T[] a, int i, int j) {
        T t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
