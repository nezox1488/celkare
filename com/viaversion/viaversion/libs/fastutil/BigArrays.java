package com.viaversion.viaversion.libs.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/BigArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BigArrays {

    // ========== ПОЛЯ ==========
    public static final int SEGMENT_SHIFT = 27;
    public static final int SEGMENT_SIZE = 134217728;
    public static final int SEGMENT_MASK = 134217727;
    private static final int SMALL = 7;
    private static final int MEDIUM = 40;

    // ========== МЕТОДЫ ==========

    protected BigArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int segment(long arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int displacement(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 134217727
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long start(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nearestSegmentStart(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long index(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void ensureFromTo(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Start index (", ") is negative", "Start index (" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Offset (", ") is negative", "Length (" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureLength(long arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Negative big-array size: ", "Big-array size too big: "
        // Числовые константы: 288230376017494016
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void inPlaceMerge(long arg0, long arg1, long arg2, com.viaversion.viaversion.libs.fastutil.longs.LongComparator arg3, com.viaversion.viaversion.libs.fastutil.BigSwapper arg4) {
        // Байткод инструкций: 170
        // Числовые константы: 2, 2, 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.LongComparator.compare, com.viaversion.viaversion.libs.fastutil.BigSwapper.swap, com.viaversion.viaversion.libs.fastutil.BigArrays.lowerBound, com.viaversion.viaversion.libs.fastutil.BigArrays.upperBound, com.viaversion.viaversion.libs.fastutil.BigArrays.inPlaceMerge и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long lowerBound(long arg0, long arg1, long arg2, com.viaversion.viaversion.libs.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 41
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long med3(long arg0, long arg1, long arg2, com.viaversion.viaversion.libs.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void mergeSort(long arg0, long arg1, com.viaversion.viaversion.libs.fastutil.longs.LongComparator arg2, com.viaversion.viaversion.libs.fastutil.BigSwapper arg3) {
        // Байткод инструкций: 81
        // Числовые константы: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.LongComparator.compare, com.viaversion.viaversion.libs.fastutil.BigSwapper.swap, com.viaversion.viaversion.libs.fastutil.BigArrays.mergeSort, com.viaversion.viaversion.libs.fastutil.BigArrays.inPlaceMerge и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long arg0, long arg1, com.viaversion.viaversion.libs.fastutil.longs.LongComparator arg2, com.viaversion.viaversion.libs.fastutil.BigSwapper arg3) {
        // Байткод инструкций: 316
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.LongComparator.compare, com.viaversion.viaversion.libs.fastutil.BigSwapper.swap, com.viaversion.viaversion.libs.fastutil.BigArrays.med3, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.BigArrays.vecSwap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long upperBound(long arg0, long arg1, long arg2, com.viaversion.viaversion.libs.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 41
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void vecSwap(com.viaversion.viaversion.libs.fastutil.BigSwapper arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigSwapper.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte get(byte[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void set(byte[][] arg0, long arg1, byte arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[][] reverse(byte[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void add(byte[][] arg0, long arg1, byte arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(byte[][] arg0, long arg1, byte arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(byte[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(byte[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(byte[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(byte[][] arg0, long arg1, byte[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(byte[][] arg0, long arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(byte[] arg0, int arg1, byte[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[][] wrap(byte[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.bytes.ByteBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.bytes.ByteBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] ensureCapacity(byte[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] forceCapacity(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] ensureCapacity(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] grow(byte[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] grow(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] trim(byte[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.bytes.ByteArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] setLength(byte[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] copy(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.bytes.ByteBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] copy(byte[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[B.clone, [B.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(byte[][] arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(byte[][] arg0, long arg1, long arg2, byte arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(byte[][] arg0, byte[][] arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(byte[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(byte[][] arg0, byte[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[][] shuffle(byte[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] shuffle(byte[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int get(int[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void set(int[][] arg0, long arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(java.util.concurrent.atomic.AtomicIntegerArray[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.util.concurrent.atomic.AtomicIntegerArray.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int get(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void set(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getAndSet(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.getAndSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getAndAdd(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.getAndAdd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int addAndGet(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.addAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getAndIncrement(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.getAndDecrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int incrementAndGet(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.incrementAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getAndDecrement(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.getAndDecrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int decrementAndGet(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.decrementAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean compareAndSet(java.util.concurrent.atomic.AtomicIntegerArray[] arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicIntegerArray.compareAndSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void swap(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int[][] reverse(int[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void add(int[][] arg0, long arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(int[][] arg0, long arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(int[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(int[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(int[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(int[][] arg0, long arg1, int[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(int[][] arg0, long arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(int[] arg0, int arg1, int[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int[][] wrap(int[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] ensureCapacity(int[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] forceCapacity(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] ensureCapacity(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] grow(int[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] grow(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] trim(int[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] setLength(int[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] copy(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.IntBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] copy(int[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[I.clone, [I.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(int[][] arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(int[][] arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(int[][] arg0, int[][] arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(int[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(int[][] arg0, int[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int[][] shuffle(int[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] shuffle(int[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long get(long[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void set(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(java.util.concurrent.atomic.AtomicLongArray[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.util.concurrent.atomic.AtomicLongArray.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long get(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void set(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long getAndSet(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.getAndSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getAndAdd(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.getAndAdd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long addAndGet(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.addAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getAndIncrement(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.getAndDecrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long incrementAndGet(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.incrementAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getAndDecrement(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.getAndDecrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long decrementAndGet(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.decrementAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean compareAndSet(java.util.concurrent.atomic.AtomicLongArray[] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.concurrent.atomic.AtomicLongArray.compareAndSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void swap(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long[][] reverse(long[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void add(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(long[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(long[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(long[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(long[][] arg0, long arg1, long[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(long[][] arg0, long arg1, long[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(long[] arg0, int arg1, long[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long[][] wrap(long[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.LongBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.longs.LongBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] ensureCapacity(long[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] forceCapacity(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] ensureCapacity(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] grow(long[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] grow(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] trim(long[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.longs.LongArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] setLength(long[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] copy(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.longs.LongBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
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
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(long[][] arg0, long[][] arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(long[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(long[][] arg0, long[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long[][] shuffle(long[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] shuffle(long[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double get(double[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void set(double[][] arg0, long arg1, double arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double[][] reverse(double[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void add(double[][] arg0, long arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(double[][] arg0, long arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(double[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(double[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(double[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(double[][] arg0, long arg1, double[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(double[][] arg0, long arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(double[] arg0, int arg1, double[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double[][] wrap(double[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.doubles.DoubleBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.doubles.DoubleBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] ensureCapacity(double[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] forceCapacity(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] ensureCapacity(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] grow(double[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] grow(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] trim(double[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.doubles.DoubleArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] setLength(double[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] copy(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.doubles.DoubleBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] copy(double[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[D.clone, [D.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(double[][] arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(double[][] arg0, long arg1, long arg2, double arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(double[][] arg0, double[][] arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Double.doubleToLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(double[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(double[][] arg0, double[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double[][] shuffle(double[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] shuffle(double[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean get(boolean[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void set(boolean[][] arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean[][] reverse(boolean[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long length(boolean[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(boolean[][] arg0, long arg1, boolean[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(boolean[][] arg0, long arg1, boolean[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(boolean[] arg0, int arg1, boolean[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean[][] wrap(boolean[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.booleans.BooleanBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.booleans.BooleanBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] ensureCapacity(boolean[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] forceCapacity(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] ensureCapacity(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] grow(boolean[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] grow(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] trim(boolean[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.booleans.BooleanArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] setLength(boolean[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] copy(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.booleans.BooleanBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] copy(boolean[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[Z.clone, [Z.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(boolean[][] arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(boolean[][] arg0, long arg1, long arg2, boolean arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(boolean[][] arg0, boolean[][] arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(boolean[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(boolean[][] arg0, boolean[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean[][] shuffle(boolean[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] shuffle(boolean[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short get(short[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void set(short[][] arg0, long arg1, short arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static short[][] reverse(short[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void add(short[][] arg0, long arg1, short arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(short[][] arg0, long arg1, short arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(short[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(short[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(short[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(short[][] arg0, long arg1, short[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(short[][] arg0, long arg1, short[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(short[] arg0, int arg1, short[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static short[][] wrap(short[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.shorts.ShortBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.shorts.ShortBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] ensureCapacity(short[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] forceCapacity(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] ensureCapacity(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] grow(short[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] grow(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] trim(short[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.shorts.ShortArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] setLength(short[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] copy(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.shorts.ShortBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] copy(short[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[S.clone, [S.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(short[][] arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(short[][] arg0, long arg1, long arg2, short arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(short[][] arg0, short[][] arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(short[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(short[][] arg0, short[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static short[][] shuffle(short[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] shuffle(short[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char get(char[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static void set(char[][] arg0, long arg1, char arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char[][] reverse(char[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void add(char[][] arg0, long arg1, char arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(char[][] arg0, long arg1, char arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(char[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(char[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(char[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(char[][] arg0, long arg1, char[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(char[][] arg0, long arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(char[] arg0, int arg1, char[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char[][] wrap(char[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.chars.CharBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.chars.CharBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] ensureCapacity(char[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] forceCapacity(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] ensureCapacity(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] grow(char[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] grow(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] trim(char[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.chars.CharArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] setLength(char[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] copy(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.chars.CharBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] copy(char[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[C.clone, [C.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(char[][] arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(char[][] arg0, long arg1, long arg2, char arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(char[][] arg0, char[][] arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(char[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(char[][] arg0, char[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char[][] shuffle(char[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] shuffle(char[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float get(float[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void set(float[][] arg0, long arg1, float arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float[][] reverse(float[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void add(float[][] arg0, long arg1, float arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(float[][] arg0, long arg1, float arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(float[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(float[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(float[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(float[][] arg0, long arg1, float[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(float[][] arg0, long arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(float[] arg0, int arg1, float[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float[][] wrap(float[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.floats.FloatBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.floats.FloatBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] ensureCapacity(float[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] forceCapacity(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.BigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] ensureCapacity(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] grow(float[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] grow(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] trim(float[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.floats.FloatArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] setLength(float[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] copy(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.floats.FloatBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] copy(float[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[F.clone, [F.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(float[][] arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(float[][] arg0, long arg1, long arg2, float arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(float[][] arg0, float[][] arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Float.floatToIntBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(float[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(float[][] arg0, float[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float[][] shuffle(float[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] shuffle(float[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object get(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void set(java.lang.Object[][] arg0, long arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object[][] reverse(java.lang.Object[][] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long length(java.lang.Object[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(java.lang.Object[][] arg0, long arg1, java.lang.Object[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 169
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(java.lang.Object[][] arg0, long arg1, java.lang.Object[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 55
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(java.lang.Object[] arg0, int arg1, java.lang.Object[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 60
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object[][] wrap(java.lang.Object[] arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 134217728
        // Вызовы методов: java.lang.Object.getClass, java.lang.reflect.Array.newInstance, com.viaversion.viaversion.libs.fastutil.objects.ObjectBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.start, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] ensureCapacity(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] forceCapacity(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 127
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, java.lang.Object.getClass, java.lang.Class.getComponentType, java.lang.reflect.Array.newInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] ensureCapacity(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] grow(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] grow(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] trim(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureLength, com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] setLength(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.trim, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] copy(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectBigArrays.newBigArray, com.viaversion.viaversion.libs.fastutil.BigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] copy(java.lang.Object[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[Ljava.lang.Object;.clone, [Ljava.lang.Object;.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(java.lang.Object[][] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(java.lang.Object[][] arg0, long arg1, long arg2, java.lang.Object arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo, com.viaversion.viaversion.libs.fastutil.BigArrays.segment, com.viaversion.viaversion.libs.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(java.lang.Object[][] arg0, java.lang.Object[][] arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Objects.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(java.lang.Object[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.BigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureSameLength(java.lang.Object[][] arg0, java.lang.Object[][] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Array size mismatch: ", " != "
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object[][] shuffle(java.lang.Object[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] shuffle(java.lang.Object[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, java.util.Random.nextLong, com.viaversion.viaversion.libs.fastutil.BigArrays.get, com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void main(java.lang.String[] arg0) {
        // Байткод инструкций: 204
        // Строковые константы: "Single loop: ", "ms", "Double loop: " и еще 3
        // Вызовы методов: java.lang.Integer.parseInt, com.viaversion.viaversion.libs.fastutil.ints.IntBigArrays.newBigArray, java.lang.System.currentTimeMillis, com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.BigArrays.get и другие...
        // Доступ к полям: java.lang.System.err, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
