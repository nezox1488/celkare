package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class IntArrays {

    // ========== ПОЛЯ ==========
    public static final int[] EMPTY_ARRAY;
    public static final int[] DEFAULT_EMPTY_ARRAY;
    private static final int QUICKSORT_NO_REC = 16;
    private static final int PARALLEL_QUICKSORT_NO_FORK = 8192;
    private static final int QUICKSORT_MEDIAN_OF_9 = 128;
    private static final int MERGESORT_NO_REC = 16;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 4;
    private static final int RADIXSORT_NO_REC = 1024;
    private static final int PARALLEL_RADIXSORT_NO_FORK = 1024;
    static final int RADIX_SORT_MIN_THRESHOLD = 2000;
    protected static final com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment POISON_PILL;
    public static final com.viaversion.viaversion.libs.fastutil.Hash$Strategy HASH_STRATEGY;

    // ========== МЕТОДЫ ==========

    private IntArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int[] forceCapacity(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] ensureCapacity(int[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] ensureCapacity(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] grow(int[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] grow(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] trim(int[] arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] setLength(int[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.trim, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] copy(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] copy(int[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: [I.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(int[] arg0, int arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(int[] arg0, int[] arg1) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void ensureFromTo(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(int[] arg0, int[] arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.concurrent.ForkJoinPool getPool() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.ForkJoinTask.getPool, java.util.concurrent.ForkJoinPool.commonPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void swap(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(int[] arg0, int arg1, int arg2, int arg3, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 215
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.selectionSort, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3, com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(int[] arg0, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$ForkJoinQuickSortComp.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(int[] arg0, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Integer.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 53
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 51
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 206
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.selectionSort, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3, java.lang.Integer.compare, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$ForkJoinQuickSort.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3Indirect(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.Integer.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void insertionSortIndirect(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 55
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 219
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.insertionSortIndirect, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3Indirect, java.lang.Integer.compare, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSortIndirect, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$ForkJoinQuickSortIndirect.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelQuickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.stabilize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Integer.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void swap(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void swap(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.Integer.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 246
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.selectionSort, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3, java.lang.Integer.compare, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(int[] arg0, int[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureSameLength, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$ForkJoinQuickSort2.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(int[] arg0, int[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureSameLength, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSort, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.unstableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(int[] arg0, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.unstableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(int[] arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 98
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.insertionSort, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.mergeSort, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3, int[] arg4) {
        // Байткод инструкций: 105
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.insertionSort, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.mergeSort, com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(int[] arg0, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.unstableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.stableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(int[] arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(int[] arg0, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.stableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int binarySearch(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 43
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(int[] arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(int[] arg0, int arg1, int arg2, int arg3, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg4) {
        // Байткод инструкций: 46
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(int[] arg0, int arg1, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void radixSort(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 262
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 103
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort, java.util.concurrent.LinkedBlockingQueue.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, int[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, int[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 392
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.insertionSortIndirect, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, int[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 118
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSortIndirect, java.util.concurrent.LinkedBlockingQueue.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, int[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelRadixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(int[] arg0, int[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureSameLength, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 297
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.selectionSort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 118
        // Строковые константы: "Array size mismatch."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort, java.lang.IllegalArgumentException.<init>, java.util.concurrent.LinkedBlockingQueue.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(int[] arg0, int[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureSameLength, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSortIndirect(int[] arg0, int[] arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 70
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, int[] arg1, int[] arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureSameLength, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, int[] arg1, int[] arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 406
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.insertionSortIndirect, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(int[][] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 102
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(int[][] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(int[][] arg0, int arg1, int arg2) {
        // Байткод инструкций: 365
        // Строковые константы: "The array of index ", " has not the same length of th..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.selectionSort, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int[] shuffle(int[] arg0, int arg1, int arg2, java.util.Random arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] shuffle(int[] arg0, java.util.Random arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] reverse(int[] arg0) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] reverse(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$2(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, int[] arg3, int[] arg4) throws java.lang.Exception {
        // Байткод инструкций: 272
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort, java.util.concurrent.atomic.AtomicInteger.incrementAndGet и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.POISON_PILL, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.offset, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.length, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSortIndirect$1(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, int[] arg3, int[] arg4, boolean arg5, int[] arg6) throws java.lang.Exception {
        // Байткод инструкций: 354
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, java.lang.System.arraycopy, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.radixSortIndirect и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.POISON_PILL, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.offset, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.length, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$0(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, int[] arg3) throws java.lang.Exception {
        // Байткод инструкций: 240
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.quickSort, java.util.concurrent.atomic.AtomicInteger.incrementAndGet и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.POISON_PILL, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.offset, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.length, com.viaversion.viaversion.libs.fastutil.ints.IntArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(int[] arg0, int arg1, int arg2, int arg3, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3Indirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$400(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
