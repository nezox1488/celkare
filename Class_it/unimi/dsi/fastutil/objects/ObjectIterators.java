package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectIterators.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ObjectIterators {

    // ========== ПОЛЯ ==========
    public static final it.unimi.dsi.fastutil.objects.ObjectIterators$EmptyIterator EMPTY_ITERATOR;

    // ========== МЕТОДЫ ==========

    private ObjectIterators() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.objects.ObjectIterator emptyIterator() {
        // Байткод инструкций: 2
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators.EMPTY_ITERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectListIterator singleton(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$SingletonIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectListIterator wrap(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectListIterator wrap(java.lang.Object[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.<init>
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators.unwrap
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int unwrap(java.util.Iterator arg0, it.unimi.dsi.fastutil.objects.ObjectCollection arg1, int arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long unwrap(java.util.Iterator arg0, it.unimi.dsi.fastutil.objects.ObjectCollection arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ObjectCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int pour(java.util.Iterator arg0, it.unimi.dsi.fastutil.objects.ObjectCollection arg1, int arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int pour(java.util.Iterator arg0, it.unimi.dsi.fastutil.objects.ObjectCollection arg1) {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators.pour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectList pour(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectIterators.pour, it.unimi.dsi.fastutil.objects.ObjectArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectList pour(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators.pour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectIterator asObjectIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectListIterator asObjectIterator(java.util.ListIterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$ListIteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean any(it.unimi.dsi.fastutil.objects.ObjectIterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean all(it.unimi.dsi.fastutil.objects.ObjectIterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(it.unimi.dsi.fastutil.objects.ObjectIterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectIterator concat(it.unimi.dsi.fastutil.objects.ObjectIterator[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectIterator concat(it.unimi.dsi.fastutil.objects.ObjectIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectIterator unmodifiable(it.unimi.dsi.fastutil.objects.ObjectIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$UnmodifiableIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator unmodifiable(it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$UnmodifiableBidirectionalIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectListIterator unmodifiable(it.unimi.dsi.fastutil.objects.ObjectListIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$UnmodifiableListIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
