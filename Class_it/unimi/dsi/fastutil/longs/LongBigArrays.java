package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongBigArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LongBigArrays {

    // ========== ПОЛЯ ==========
    public static final long[][] EMPTY_BIG_ARRAY;
    public static final long[][] DEFAULT_EMPTY_BIG_ARRAY;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;
    private static final int SMALL = 7;
    private static final int MEDIUM = 40;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 8;

    // ========== МЕТОДЫ ==========

    private LongBigArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long get(long[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void set(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void add(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(long[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(long[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(long[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(long[][] arg0, long arg1, long[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 155
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(long[][] arg0, long arg1, long[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(long[] arg0, int arg1, long[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 53
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long[][] newBigArray(long arg0) {
        // Байткод инструкций: 67
        // Числовые константы: 134217727, 134217727, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] wrap(long[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.newBigArray, it.unimi.dsi.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] ensureCapacity(long[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] forceCapacity(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.longs.LongBigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] ensureCapacity(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] grow(long[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] grow(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.longs.LongBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] trim(long[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.longs.LongArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] setLength(long[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.trim, it.unimi.dsi.fastutil.longs.LongBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] copy(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongBigArrays.newBigArray, it.unimi.dsi.fastutil.longs.LongBigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] copy(long[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[J.clone, [J.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(long[][] arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(long[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(long[][] arg0, long[][] arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(long[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.longs.LongBigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void vecSwap(long[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(long[][] arg0, long arg1, long arg2, long arg3, it.unimi.dsi.fastutil.longs.LongComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(long[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongComparator.compare, it.unimi.dsi.fastutil.longs.LongBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 247
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.selectionSort, it.unimi.dsi.fastutil.longs.LongBigArrays.med3, it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongComparator.compare, it.unimi.dsi.fastutil.longs.LongBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(long[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, java.lang.Long.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[][] arg0, it.unimi.dsi.fastutil.longs.LongComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 238
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.selectionSort, it.unimi.dsi.fastutil.longs.LongBigArrays.med3, it.unimi.dsi.fastutil.longs.LongBigArrays.get, java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long binarySearch(long[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(long[][] arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(long[][] arg0, long arg1, long arg2, long arg3, it.unimi.dsi.fastutil.longs.LongComparator arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(long[][] arg0, long arg1, it.unimi.dsi.fastutil.longs.LongComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void radixSort(long[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 306
        // Числовые константы: 40, 255
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.longs.LongBigArrays.selectionSort, it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.bytes.ByteBigArrays.set, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(long[][] arg0, long[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongBigArrays.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[][] arg0, long[][] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(long[][] arg0, long[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 356
        // Строковые константы: "Array size mismatch."
        // Числовые константы: 40, 255
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.longs.LongBigArrays.selectionSort, it.unimi.dsi.fastutil.longs.LongBigArrays.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long[][] shuffle(long[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] shuffle(long[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.util.Random.nextLong, it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
