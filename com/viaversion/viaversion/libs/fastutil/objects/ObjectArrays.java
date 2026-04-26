package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ObjectArrays {

    // ========== ПОЛЯ ==========
    public static final java.lang.Object[] EMPTY_ARRAY;
    public static final java.lang.Object[] DEFAULT_EMPTY_ARRAY;
    private static final int QUICKSORT_NO_REC = 16;
    private static final int PARALLEL_QUICKSORT_NO_FORK = 8192;
    private static final int QUICKSORT_MEDIAN_OF_9 = 128;
    private static final int MERGESORT_NO_REC = 16;
    public static final com.viaversion.viaversion.libs.fastutil.Hash$Strategy HASH_STRATEGY;

    // ========== МЕТОДЫ ==========

    private ObjectArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object[] newArray(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getComponentType, java.lang.reflect.Array.newInstance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] forceCapacity(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] ensureCapacity(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] ensureCapacity(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] grow(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] grow(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] trim(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] setLength(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.trim, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] copy(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] copy(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: [Ljava.lang.Object;.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(java.lang.Object[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(java.lang.Object[] arg0, int arg1, int arg2, java.lang.Object arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Objects.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void ensureFromTo(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(java.lang.Object[] arg0, java.lang.Object[] arg1) {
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

    public static void swap(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(java.lang.Object[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(java.lang.Object[] arg0, int arg1, int arg2, int arg3, java.util.Comparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.Comparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.Comparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Comparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 215
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.selectionSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3, java.util.Comparator.compare, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays$ForkJoinQuickSortComp.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(java.lang.Object[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 208
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.selectionSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3, java.lang.Comparable.compareTo, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays$ForkJoinQuickSort.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3Indirect(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 61
        // Вызовы методов: java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void insertionSortIndirect(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 221
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.insertionSortIndirect, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3Indirect, java.lang.Comparable.compareTo, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSortIndirect, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays$ForkJoinQuickSortIndirect.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.parallelQuickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.stabilize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 100
        // Вызовы методов: java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void swap(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void swap(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 250
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.selectionSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3, java.lang.Comparable.compareTo, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureSameLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays$ForkJoinQuickSort2.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureSameLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.unstableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unstableSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.unstableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 102
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.insertionSort, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.mergeSort, java.lang.Comparable.compareTo, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 105
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.insertionSort, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.mergeSort, java.util.Comparator.compare, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.sort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.stableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Arrays.sort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stableSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.stableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int binarySearch(java.lang.Object[] arg0, int arg1, int arg2, java.lang.Object arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Comparable.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(java.lang.Object[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(java.lang.Object[] arg0, int arg1, int arg2, java.lang.Object arg3, java.util.Comparator arg4) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.Comparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(java.lang.Object[] arg0, java.lang.Object arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Object[] shuffle(java.lang.Object[] arg0, int arg1, int arg2, java.util.Random arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] shuffle(java.lang.Object[] arg0, java.util.Random arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] reverse(java.lang.Object[] arg0) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] reverse(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(java.lang.Object[] arg0, int arg1, int arg2, int arg3, java.util.Comparator arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(java.lang.Object[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3Indirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$400(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
