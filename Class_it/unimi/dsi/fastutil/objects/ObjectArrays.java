package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectArrays.class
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
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;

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
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] forceCapacity(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] ensureCapacity(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] ensureCapacity(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] grow(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] grow(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, it.unimi.dsi.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] trim(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] setLength(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.trim, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] copy(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectArrays.newArray, java.lang.System.arraycopy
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureFromTo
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
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureOffsetLength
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

    public static void swap(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(java.lang.Object[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.swap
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.selectionSort, it.unimi.dsi.fastutil.objects.ObjectArrays.med3, java.util.Comparator.compare, it.unimi.dsi.fastutil.objects.ObjectArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays$ForkJoinQuickSortComp.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.parallelQuickSort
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.selectionSort, it.unimi.dsi.fastutil.objects.ObjectArrays.med3, java.lang.Comparable.compareTo, it.unimi.dsi.fastutil.objects.ObjectArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays$ForkJoinQuickSort.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.parallelQuickSort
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.insertionSortIndirect, it.unimi.dsi.fastutil.objects.ObjectArrays.med3Indirect, java.lang.Comparable.compareTo, it.unimi.dsi.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.quickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.quickSortIndirect, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays$ForkJoinQuickSortIndirect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.parallelQuickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 48
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.stabilize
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.swap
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.selectionSort, it.unimi.dsi.fastutil.objects.ObjectArrays.med3, java.lang.Comparable.compareTo, it.unimi.dsi.fastutil.objects.ObjectArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureSameLength, it.unimi.dsi.fastutil.objects.ObjectArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays$ForkJoinQuickSort2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureSameLength, it.unimi.dsi.fastutil.objects.ObjectArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 95
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.insertionSort, it.unimi.dsi.fastutil.objects.ObjectArrays.mergeSort, java.lang.Comparable.compareTo, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: [Ljava.lang.Object;.clone, it.unimi.dsi.fastutil.objects.ObjectArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 98
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.insertionSort, it.unimi.dsi.fastutil.objects.ObjectArrays.mergeSort, java.util.Comparator.compare, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: [Ljava.lang.Object;.clone, it.unimi.dsi.fastutil.objects.ObjectArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.mergeSort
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.binarySearch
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.binarySearch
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(java.lang.Object[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(int[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.med3Indirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$400(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
