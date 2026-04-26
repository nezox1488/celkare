package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class DoubleArrays {

    // ========== ПОЛЯ ==========
    public static final double[] EMPTY_ARRAY;
    public static final double[] DEFAULT_EMPTY_ARRAY;
    private static final int QUICKSORT_NO_REC = 16;
    private static final int PARALLEL_QUICKSORT_NO_FORK = 8192;
    private static final int QUICKSORT_MEDIAN_OF_9 = 128;
    private static final int MERGESORT_NO_REC = 16;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 8;
    private static final int RADIXSORT_NO_REC = 1024;
    private static final int PARALLEL_RADIXSORT_NO_FORK = 1024;
    protected static final it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment POISON_PILL;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;

    // ========== МЕТОДЫ ==========

    private DoubleArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double[] forceCapacity(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] ensureCapacity(double[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] ensureCapacity(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] grow(double[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] grow(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] trim(double[] arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] setLength(double[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.trim, it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] copy(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] copy(double[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: [D.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(double[] arg0, double arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(double[] arg0, int arg1, int arg2, double arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(double[] arg0, double[] arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void ensureFromTo(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(double[] arg0, double[] arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(double[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(double[] arg0, int arg1, int arg2, int arg3, it.unimi.dsi.fastutil.doubles.DoubleComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(double[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(double[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3) {
        // Байткод инструкций: 215
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleArrays.med3, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare, it.unimi.dsi.fastutil.doubles.DoubleArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[] arg0, it.unimi.dsi.fastutil.doubles.DoubleComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(double[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays$ForkJoinQuickSortComp.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(double[] arg0, it.unimi.dsi.fastutil.doubles.DoubleComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(double[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 206
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleArrays.med3, java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays$ForkJoinQuickSort.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(double[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3Indirect(int[] arg0, double[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void insertionSortIndirect(int[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 219
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.insertionSortIndirect, it.unimi.dsi.fastutil.doubles.DoubleArrays.med3Indirect, java.lang.Double.compare, it.unimi.dsi.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, double[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSortIndirect, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays$ForkJoinQuickSortIndirect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, double[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.parallelQuickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, double[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.stabilize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(double[] arg0, double[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void swap(double[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void swap(double[] arg0, double[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(double[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 246
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleArrays.med3, java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[] arg0, double[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureSameLength, it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(double[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays$ForkJoinQuickSort2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(double[] arg0, double[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureSameLength, it.unimi.dsi.fastutil.doubles.DoubleArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(double[] arg0, int arg1, int arg2, double[] arg3) {
        // Байткод инструкций: 93
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.insertionSort, it.unimi.dsi.fastutil.doubles.DoubleArrays.mergeSort, java.lang.Double.compare, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: [D.clone, it.unimi.dsi.fastutil.doubles.DoubleArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(double[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(double[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3, double[] arg4) {
        // Байткод инструкций: 98
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.insertionSort, it.unimi.dsi.fastutil.doubles.DoubleArrays.mergeSort, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(double[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: [D.clone, it.unimi.dsi.fastutil.doubles.DoubleArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(double[] arg0, it.unimi.dsi.fastutil.doubles.DoubleComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int binarySearch(double[] arg0, int arg1, int arg2, double arg3) {
        // Байткод инструкций: 45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(double[] arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(double[] arg0, int arg1, int arg2, double arg3, it.unimi.dsi.fastutil.doubles.DoubleComparator arg4) {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(double[] arg0, double arg1, it.unimi.dsi.fastutil.doubles.DoubleComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final long fixDouble(double arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void radixSort(double[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 271
        // Числовые константы: 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort, it.unimi.dsi.fastutil.doubles.DoubleArrays.fixDouble и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 102
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.atomic.AtomicInteger.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(double[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, double[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, double[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 404
        // Числовые константы: 255, 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.insertionSortIndirect, it.unimi.dsi.fastutil.doubles.DoubleArrays.fixDouble, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, double[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 117
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.radixSortIndirect, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.atomic.AtomicInteger.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, double[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.parallelRadixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[] arg0, double[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureSameLength, it.unimi.dsi.fastutil.doubles.DoubleArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 306
        // Числовые константы: 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleArrays.fixDouble и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(double[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 117
        // Строковые константы: "Array size mismatch."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort, java.lang.IllegalArgumentException.<init>, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(double[] arg0, double[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureSameLength, it.unimi.dsi.fastutil.doubles.DoubleArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSortIndirect(int[] arg0, double[] arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, double[] arg1, double[] arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureSameLength, it.unimi.dsi.fastutil.doubles.DoubleArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, double[] arg1, double[] arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 418
        // Числовые константы: 255, 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.insertionSortIndirect, it.unimi.dsi.fastutil.doubles.DoubleArrays.fixDouble, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(double[][] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 104
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[][] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[][] arg0, int arg1, int arg2) {
        // Байткод инструкций: 374
        // Строковые константы: "The array of index ", " has not the same length of th..."
        // Числовые константы: 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.selectionSort, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double[] shuffle(double[] arg0, int arg1, int arg2, java.util.Random arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] shuffle(double[] arg0, java.util.Random arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] reverse(double[] arg0) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] reverse(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$2(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, double[] arg3, double[] arg4) throws java.lang.Exception {
        // Байткод инструкций: 281
        // Числовые константы: 255, 255, 255
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, it.unimi.dsi.fastutil.doubles.DoubleArrays.fixDouble, it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.POISON_PILL, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.offset, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.length, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSortIndirect$1(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, double[] arg3, int[] arg4, boolean arg5, int[] arg6) throws java.lang.Exception {
        // Байткод инструкций: 366
        // Числовые константы: 255, 255, 255, 255
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, it.unimi.dsi.fastutil.doubles.DoubleArrays.fixDouble, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.POISON_PILL, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.offset, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.length, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$0(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, double[] arg3) throws java.lang.Exception {
        // Байткод инструкций: 249
        // Числовые константы: 255, 255, 255
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, it.unimi.dsi.fastutil.doubles.DoubleArrays.fixDouble, it.unimi.dsi.fastutil.doubles.DoubleArrays.quickSort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.POISON_PILL, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.offset, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.length, it.unimi.dsi.fastutil.doubles.DoubleArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(double[] arg0, int arg1, int arg2, int arg3, it.unimi.dsi.fastutil.doubles.DoubleComparator arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(double[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(int[] arg0, double[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.med3Indirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(double[] arg0, double[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$400(double[] arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(double[] arg0, double[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
