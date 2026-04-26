package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectBigArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ObjectBigArrays {

    // ========== ПОЛЯ ==========
    public static final java.lang.Object[][] EMPTY_BIG_ARRAY;
    public static final java.lang.Object[][] DEFAULT_EMPTY_BIG_ARRAY;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;
    private static final int SMALL = 7;
    private static final int MEDIUM = 40;

    // ========== МЕТОДЫ ==========

    private ObjectBigArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object get(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void set(java.lang.Object[][] arg0, long arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(java.lang.Object[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(java.lang.Object[][] arg0, long arg1, java.lang.Object[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 155
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(java.lang.Object[][] arg0, long arg1, java.lang.Object[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(java.lang.Object[] arg0, int arg1, java.lang.Object[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 53
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object[][] newBigArray(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getComponentType, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object[][] newBigArray(java.lang.Class arg0, long arg1) {
        // Байткод инструкций: 81
        // Числовые константы: 134217727, 134217727, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, java.lang.reflect.Array.newInstance, java.lang.Class.getComponentType и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] newBigArray(long arg0) {
        // Байткод инструкций: 67
        // Числовые константы: 134217727, 134217727, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] wrap(java.lang.Object[] arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 134217728
        // Вызовы методов: java.lang.Object.getClass, java.lang.reflect.Array.newInstance, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.BigArrays.start, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] ensureCapacity(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] forceCapacity(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 127
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, java.lang.Object.getClass, java.lang.Class.getComponentType, java.lang.reflect.Array.newInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] ensureCapacity(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] grow(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] grow(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.objects.ObjectBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] trim(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.objects.ObjectArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] setLength(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.trim, it.unimi.dsi.fastutil.objects.ObjectBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] copy(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(java.lang.Object[][] arg0, java.lang.Object[][] arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.util.Objects.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(java.lang.Object[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void vecSwap(java.lang.Object[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(java.lang.Object[][] arg0, long arg1, long arg2, long arg3, java.util.Comparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.util.Comparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(java.lang.Object[][] arg0, long arg1, long arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.util.Comparator.compare, it.unimi.dsi.fastutil.objects.ObjectBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[][] arg0, long arg1, long arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 247
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.selectionSort, it.unimi.dsi.fastutil.objects.ObjectBigArrays.med3, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.util.Comparator.compare, it.unimi.dsi.fastutil.objects.ObjectBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(java.lang.Object[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.lang.Comparable.compareTo, it.unimi.dsi.fastutil.objects.ObjectBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[][] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 240
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.selectionSort, it.unimi.dsi.fastutil.objects.ObjectBigArrays.med3, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.lang.Comparable.compareTo, it.unimi.dsi.fastutil.objects.ObjectBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(java.lang.Object[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long binarySearch(java.lang.Object[][] arg0, long arg1, long arg2, java.lang.Object arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.lang.Comparable.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(java.lang.Object[][] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(java.lang.Object[][] arg0, long arg1, long arg2, java.lang.Object arg3, java.util.Comparator arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.util.Comparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(java.lang.Object[][] arg0, java.lang.Object arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.Object[][] shuffle(java.lang.Object[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] shuffle(java.lang.Object[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.util.Random.nextLong, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
