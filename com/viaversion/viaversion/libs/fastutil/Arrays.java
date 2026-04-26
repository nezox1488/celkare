package com.viaversion.viaversion.libs.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/Arrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Arrays {

    // ========== ПОЛЯ ==========
    public static final int MAX_ARRAY_SIZE = 2147483639;
    private static final int MERGESORT_NO_REC = 16;
    private static final int QUICKSORT_NO_REC = 16;
    private static final int PARALLEL_QUICKSORT_NO_FORK = 8192;
    private static final int QUICKSORT_MEDIAN_OF_9 = 128;

    // ========== МЕТОДЫ ==========

    private Arrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureFromTo(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Start index (", ") is negative", "Start index (" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 61
        // Строковые константы: "Offset (", ") is negative", "Length (" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void inPlaceMerge(int arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3, com.viaversion.viaversion.libs.fastutil.Swapper arg4) {
        // Байткод инструкций: 143
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare, com.viaversion.viaversion.libs.fastutil.Swapper.swap, com.viaversion.viaversion.libs.fastutil.Arrays.lowerBound, com.viaversion.viaversion.libs.fastutil.Arrays.upperBound, com.viaversion.viaversion.libs.fastutil.Arrays.inPlaceMerge и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lowerBound(int arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int upperBound(int arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int med3(int arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.util.concurrent.ForkJoinPool getPool() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.ForkJoinTask.getPool, java.util.concurrent.ForkJoinPool.commonPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void mergeSort(int arg0, int arg1, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg2, com.viaversion.viaversion.libs.fastutil.Swapper arg3) {
        // Байткод инструкций: 72
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare, com.viaversion.viaversion.libs.fastutil.Swapper.swap, com.viaversion.viaversion.libs.fastutil.Arrays.mergeSort, com.viaversion.viaversion.libs.fastutil.Arrays.inPlaceMerge и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void swap(com.viaversion.viaversion.libs.fastutil.Swapper arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Swapper.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parallelQuickSort(int arg0, int arg1, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg2, com.viaversion.viaversion.libs.fastutil.Swapper arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.getPool, java.util.concurrent.ForkJoinPool.getParallelism, com.viaversion.viaversion.libs.fastutil.Arrays.quickSort, com.viaversion.viaversion.libs.fastutil.Arrays$ForkJoinGenericQuickSort.<init>, java.util.concurrent.ForkJoinPool.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(int arg0, int arg1, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg2, com.viaversion.viaversion.libs.fastutil.Swapper arg3) {
        // Байткод инструкций: 268
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparator.compare, com.viaversion.viaversion.libs.fastutil.Swapper.swap, com.viaversion.viaversion.libs.fastutil.Arrays.med3, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.Arrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$000(int arg0, int arg1, int arg2, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.med3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
