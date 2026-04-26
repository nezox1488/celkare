package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CharArrays {

    // ========== ПОЛЯ ==========
    public static final char[] EMPTY_ARRAY;
    public static final char[] DEFAULT_EMPTY_ARRAY;
    private static final int QUICKSORT_NO_REC = 16;
    private static final int PARALLEL_QUICKSORT_NO_FORK = 8192;
    private static final int QUICKSORT_MEDIAN_OF_9 = 128;
    private static final int MERGESORT_NO_REC = 16;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 2;
    private static final int RADIXSORT_NO_REC = 1024;
    private static final int PARALLEL_RADIXSORT_NO_FORK = 1024;
    protected static final it.unimi.dsi.fastutil.chars.CharArrays$Segment POISON_PILL;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;

    // ========== МЕТОДЫ ==========

    private CharArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char[] forceCapacity(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] ensureCapacity(char[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] ensureCapacity(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] grow(char[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] grow(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] trim(char[] arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] setLength(char[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.trim, it.unimi.dsi.fastutil.chars.CharArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] copy(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] copy(char[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: [C.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(char[] arg0, char arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(char[] arg0, int arg1, int arg2, char arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(char[] arg0, char[] arg1) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void ensureFromTo(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(char[] arg0, char[] arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(char[] arg0, int arg1, int arg2, int arg3, it.unimi.dsi.fastutil.chars.CharComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3) {
        // Байткод инструкций: 215
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.selectionSort, it.unimi.dsi.fastutil.chars.CharArrays.med3, it.unimi.dsi.fastutil.chars.CharComparator.compare, it.unimi.dsi.fastutil.chars.CharArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[] arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.chars.CharArrays$ForkJoinQuickSortComp.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(char[] arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Character.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void selectionSort(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 53
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSort(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 51
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 206
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.selectionSort, it.unimi.dsi.fastutil.chars.CharArrays.med3, java.lang.Character.compare, it.unimi.dsi.fastutil.chars.CharArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.chars.CharArrays$ForkJoinQuickSort.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3Indirect(int[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.Character.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void insertionSortIndirect(int[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 55
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 219
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.insertionSortIndirect, it.unimi.dsi.fastutil.chars.CharArrays.med3Indirect, java.lang.Character.compare, it.unimi.dsi.fastutil.ints.IntArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSortIndirect(int[] arg0, char[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSortIndirect, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.chars.CharArrays$ForkJoinQuickSortIndirect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSortIndirect(int[] arg0, char[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.parallelQuickSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 48
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stabilize(int[] arg0, char[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.stabilize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int med3(char[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Character.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void swap(char[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void swap(char[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(char[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.Character.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 246
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.selectionSort, it.unimi.dsi.fastutil.chars.CharArrays.med3, java.lang.Character.compare, it.unimi.dsi.fastutil.chars.CharArrays.swap, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[] arg0, char[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureSameLength, it.unimi.dsi.fastutil.chars.CharArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(char[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, java.util.concurrent.ForkJoinPool.<init>, it.unimi.dsi.fastutil.chars.CharArrays$ForkJoinQuickSort2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(char[] arg0, char[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureSameLength, it.unimi.dsi.fastutil.chars.CharArrays.parallelQuickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(char[] arg0, int arg1, int arg2, char[] arg3) {
        // Байткод инструкций: 91
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.insertionSort, it.unimi.dsi.fastutil.chars.CharArrays.mergeSort, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: [C.clone, it.unimi.dsi.fastutil.chars.CharArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3, char[] arg4) {
        // Байткод инструкций: 98
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.insertionSort, it.unimi.dsi.fastutil.chars.CharArrays.mergeSort, it.unimi.dsi.fastutil.chars.CharComparator.compare, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: [C.clone, it.unimi.dsi.fastutil.chars.CharArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mergeSort(char[] arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.mergeSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int binarySearch(char[] arg0, int arg1, int arg2, char arg3) {
        // Байткод инструкций: 43
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(char[] arg0, char arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(char[] arg0, int arg1, int arg2, char arg3, it.unimi.dsi.fastutil.chars.CharComparator arg4) {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binarySearch(char[] arg0, char arg1, it.unimi.dsi.fastutil.chars.CharComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void radixSort(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 254
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 102
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.chars.CharArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.atomic.AtomicInteger.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, char[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, char[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 384
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.insertionSortIndirect, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, char[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 117
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.radixSortIndirect, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.chars.CharArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.atomic.AtomicInteger.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSortIndirect(int[] arg0, char[] arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.parallelRadixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[] arg0, char[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureSameLength, it.unimi.dsi.fastutil.chars.CharArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 289
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.selectionSort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(char[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 117
        // Строковые константы: "Array size mismatch."
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.quickSort, java.lang.IllegalArgumentException.<init>, java.util.concurrent.LinkedBlockingQueue.<init>, it.unimi.dsi.fastutil.chars.CharArrays$Segment.<init>, java.util.concurrent.LinkedBlockingQueue.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelRadixSort(char[] arg0, char[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureSameLength, it.unimi.dsi.fastutil.chars.CharArrays.parallelRadixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertionSortIndirect(int[] arg0, char[] arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 70
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, char[] arg1, char[] arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureSameLength, it.unimi.dsi.fastutil.chars.CharArrays.radixSortIndirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSortIndirect(int[] arg0, char[] arg1, char[] arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 398
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.insertionSortIndirect, java.lang.System.arraycopy, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(char[][] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 102
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[][] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[][] arg0, int arg1, int arg2) {
        // Байткод инструкций: 357
        // Строковые константы: "The array of index ", " has not the same length of th..."
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.selectionSort, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char[] shuffle(char[] arg0, int arg1, int arg2, java.util.Random arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] shuffle(char[] arg0, java.util.Random arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] reverse(char[] arg0) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] reverse(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$2(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, char[] arg3, char[] arg4) throws java.lang.Exception {
        // Байткод инструкций: 272
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, it.unimi.dsi.fastutil.chars.CharArrays.quickSort, java.util.concurrent.atomic.AtomicInteger.incrementAndGet и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.POISON_PILL, it.unimi.dsi.fastutil.chars.CharArrays$Segment.offset, it.unimi.dsi.fastutil.chars.CharArrays$Segment.length, it.unimi.dsi.fastutil.chars.CharArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSortIndirect$1(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, char[] arg3, int[] arg4, boolean arg5, int[] arg6) throws java.lang.Exception {
        // Байткод инструкций: 346
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, java.lang.System.arraycopy, it.unimi.dsi.fastutil.chars.CharArrays.radixSortIndirect и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.POISON_PILL, it.unimi.dsi.fastutil.chars.CharArrays$Segment.offset, it.unimi.dsi.fastutil.chars.CharArrays$Segment.length, it.unimi.dsi.fastutil.chars.CharArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$parallelRadixSort$0(java.util.concurrent.atomic.AtomicInteger arg0, int arg1, java.util.concurrent.LinkedBlockingQueue arg2, char[] arg3) throws java.lang.Exception {
        // Байткод инструкций: 232
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.LinkedBlockingQueue.add, java.util.concurrent.LinkedBlockingQueue.take, it.unimi.dsi.fastutil.chars.CharArrays.quickSort, java.util.concurrent.atomic.AtomicInteger.incrementAndGet и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.POISON_PILL, it.unimi.dsi.fastutil.chars.CharArrays$Segment.offset, it.unimi.dsi.fastutil.chars.CharArrays$Segment.length, it.unimi.dsi.fastutil.chars.CharArrays$Segment.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(char[] arg0, int arg1, int arg2, int arg3, it.unimi.dsi.fastutil.chars.CharComparator arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(int[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.med3Indirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(char[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$400(char[] arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(char[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
