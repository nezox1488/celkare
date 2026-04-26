package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LongArrays {

    // ========== ПОЛЯ ==========
    public static final long[] EMPTY_ARRAY;
    public static final long[] DEFAULT_EMPTY_ARRAY;
    private static final int QUICKSORT_NO_REC = 16;
    private static final int PARALLEL_QUICKSORT_NO_FORK = 8192;
    private static final int QUICKSORT_MEDIAN_OF_9 = 128;
    private static final int MERGESORT_NO_REC = 16;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 8;
    private static final int RADIXSORT_NO_REC = 1024;
    private static final int PARALLEL_RADIXSORT_NO_FORK = 1024;
    protected static final it.unimi.dsi.fastutil.longs.LongArrays$Segment POISON_PILL;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;

    // ========== МЕТОДЫ ==========

    private LongArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long[] forceCapacity(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] ensureCapacity(long[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] ensureCapacity(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] grow(long[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] grow(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] trim(long[] arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] setLength(long[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.trim, it.unimi.dsi.fastutil.longs.LongArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] copy(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] copy(long[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: [J.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(long[] arg0, long arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(long[] arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(long[] arg0, long[] arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void ensureFromTo(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(long[] arg0, long[] arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(long[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(long[] arg0, int arg1, int arg2, int arg3, it.unimi.dsi.fastutil.longs.LongComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 215
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.selectionSort, it.unimi.dsi.fastutil.longs.LongArrays.med3, it.unimi.dsi.fastutil.longs.LongComparator.compare, it.unimi.dsi.fastutil.longs.LongArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[] arg0, it.unimi.dsi.fastutil.longs.LongComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.longs.LongArrays$ForkJoinQuickSortComp.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(long[] arg0, it.unimi.dsi.fastutil.longs.LongComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(long[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Long.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 54
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 52
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 206
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.selectionSort, it.unimi.dsi.fastutil.longs.LongArrays.med3, java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.longs.LongArrays$ForkJoinQuickSort.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(long[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3Indirect(int[] arg0, long[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.Long.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void insertionSortIndirect(int[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 56
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 219
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.insertionSortIndirect, it.unimi.dsi.fastutil.longs.LongArrays.med3Indirect, java.lang.Long.compare, it.unimi.dsi.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, long[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSortIndirect, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.longs.LongArrays$ForkJoinQuickSortIndirect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, long[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.parallelQuickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, long[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.stabilize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(long[] arg0, long[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Long.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void swap(long[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void swap(long[] arg0, long[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(long[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Long.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 246
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.selectionSort, it.unimi.dsi.fastutil.longs.LongArrays.med3, java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[] arg0, long[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureSameLength, it.unimi.dsi.fastutil.longs.LongArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(long[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.longs.LongArrays$ForkJoinQuickSort2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(long[] arg0, long[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureSameLength, it.unimi.dsi.fastutil.longs.LongArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(long[] arg0, int arg1, int arg2, long[] arg3) {
        // Байткод инструкций: 93
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.insertionSort, it.unimi.dsi.fastutil.longs.LongArrays.mergeSort, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: [J.clone, it.unimi.dsi.fastutil.longs.LongArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(long[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3, long[] arg4) {
        // Байткод инструкций: 98
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.insertionSort, it.unimi.dsi.fastutil.longs.LongArrays.mergeSort, it.unimi.dsi.fastutil.longs.LongComparator.compare, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: [J.clone, it.unimi.dsi.fastutil.longs.LongArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(long[] arg0, it.unimi.dsi.fastutil.longs.LongComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int binarySearch(long[] arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(long[] arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(long[] arg0, int arg1, int arg2, long arg3, it.unimi.dsi.fastutil.longs.LongComparator arg4) {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(long[] arg0, long arg1, it.unimi.dsi.fastutil.longs.LongComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void radixSort(long[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 268
        // Числовые константы: 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 102
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.longs.LongArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.atomic.AtomicInteger.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(long[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, long[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, long[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 400
        // Числовые константы: 255, 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.insertionSortIndirect, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, long[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 117
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.radixSortIndirect, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.longs.LongArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.atomic.AtomicInteger.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, long[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.parallelRadixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[] arg0, long[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureSameLength, it.unimi.dsi.fastutil.longs.LongArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 303
        // Числовые константы: 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.selectionSort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(long[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 117
        // Строковые константы: "Array size mismatch."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.quickSort, java.lang.IllegalArgumentException.<init>, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.longs.LongArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(long[] arg0, long[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureSameLength, it.unimi.dsi.fastutil.longs.LongArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSortIndirect(int[] arg0, long[] arg1, long[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 73
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, long[] arg1, long[] arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureSameLength, it.unimi.dsi.fastutil.longs.LongArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, long[] arg1, long[] arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 414
        // Числовые константы: 255, 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.insertionSortIndirect, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(long[][] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 104
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[][] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[][] arg0, int arg1, int arg2) {
        // Байткод инструкций: 371
        // Строковые константы: "The array of index ", " has not the same length of th..."
        // Числовые константы: 255, 255, 255
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.selectionSort, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long[] shuffle(long[] arg0, int arg1, int arg2, java.util.Random arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] shuffle(long[] arg0, java.util.Random arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] reverse(long[] arg0) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] reverse(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$2(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, long[] arg3, long[] arg4) throws java.lang.Exception {
        // Байткод инструкций: 278
        // Числовые константы: 255, 255, 255
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, it.unimi.dsi.fastutil.longs.LongArrays.quickSort, java.util.concurrent.atomic.AtomicInteger.incrementAndGet и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrays.POISON_PILL, it.unimi.dsi.fastutil.longs.LongArrays$Segment.offset, it.unimi.dsi.fastutil.longs.LongArrays$Segment.length, it.unimi.dsi.fastutil.longs.LongArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSortIndirect$1(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, long[] arg3, int[] arg4, boolean arg5, int[] arg6) throws java.lang.Exception {
        // Байткод инструкций: 362
        // Числовые константы: 255, 255, 255, 255
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, java.lang.System.arraycopy, it.unimi.dsi.fastutil.longs.LongArrays.radixSortIndirect и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrays.POISON_PILL, it.unimi.dsi.fastutil.longs.LongArrays$Segment.offset, it.unimi.dsi.fastutil.longs.LongArrays$Segment.length, it.unimi.dsi.fastutil.longs.LongArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$0(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, long[] arg3) throws java.lang.Exception {
        // Байткод инструкций: 246
        // Числовые константы: 255, 255, 255
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, it.unimi.dsi.fastutil.longs.LongArrays.quickSort, java.util.concurrent.atomic.AtomicInteger.incrementAndGet и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrays.POISON_PILL, it.unimi.dsi.fastutil.longs.LongArrays$Segment.offset, it.unimi.dsi.fastutil.longs.LongArrays$Segment.length, it.unimi.dsi.fastutil.longs.LongArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(long[] arg0, int arg1, int arg2, int arg3, it.unimi.dsi.fastutil.longs.LongComparator arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(long[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(int[] arg0, long[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.med3Indirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(long[] arg0, long[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$400(long[] arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(long[] arg0, long[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
