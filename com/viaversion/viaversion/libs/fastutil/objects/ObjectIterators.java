package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectIterators.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ObjectIterators {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$EmptyIterator EMPTY_ITERATOR;

    // ========== МЕТОДЫ ==========

    private ObjectIterators() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator emptyIterator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.EMPTY_ITERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator singleton(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$SingletonIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator wrap(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator wrap(java.lang.Object[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int unwrap(java.util.Iterator arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 54
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int unwrap(java.util.Iterator arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Object[] unwrap(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] unwrap(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long unwrap(java.util.Iterator arg0, java.lang.Object[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 67
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.BigArrays.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long unwrap(java.util.Iterator arg0, java.lang.Object[][] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int unwrap(java.util.Iterator arg0, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg1, int arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Object[][] unwrapBig(java.util.Iterator arg0, long arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Числовые константы: 16
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectBigArrays.newBigArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[][] unwrapBig(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.unwrapBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long unwrap(java.util.Iterator arg0, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int pour(java.util.Iterator arg0, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg1, int arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int pour(java.util.Iterator arg0, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg1) {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.pour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectList pour(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.pour, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectList pour(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.pour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator asObjectIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator asObjectIterator(java.util.ListIterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ListIteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean any(java.util.Iterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean all(java.util.Iterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(java.util.Iterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator concat(com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator concat(com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator unmodifiable(com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$UnmodifiableIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectBidirectionalIterator unmodifiable(com.viaversion.viaversion.libs.fastutil.objects.ObjectBidirectionalIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$UnmodifiableBidirectionalIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator unmodifiable(com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$UnmodifiableListIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
