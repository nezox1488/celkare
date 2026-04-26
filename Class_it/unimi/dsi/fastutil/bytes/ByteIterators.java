package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteIterators.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ByteIterators {

    // ========== ПОЛЯ ==========
    public static final it.unimi.dsi.fastutil.bytes.ByteIterators$EmptyIterator EMPTY_ITERATOR;

    // ========== МЕТОДЫ ==========

    private ByteIterators() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.bytes.ByteListIterator singleton(byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$SingletonIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteListIterator wrap(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, it.unimi.dsi.fastutil.bytes.ByteIterators$ArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteListIterator wrap(byte[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$ArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int unwrap(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 54
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int unwrap(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, byte[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte[] unwrap(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, int arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] unwrap(it.unimi.dsi.fastutil.bytes.ByteIterator arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int unwrap(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, it.unimi.dsi.fastutil.bytes.ByteCollection arg1, int arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long unwrap(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, it.unimi.dsi.fastutil.bytes.ByteCollection arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int pour(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, it.unimi.dsi.fastutil.bytes.ByteCollection arg1, int arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "The maximum number of elements...", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int pour(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, it.unimi.dsi.fastutil.bytes.ByteCollection arg1) {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.pour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteList pour(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayList.<init>, it.unimi.dsi.fastutil.bytes.ByteIterators.pour, it.unimi.dsi.fastutil.bytes.ByteArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteList pour(it.unimi.dsi.fastutil.bytes.ByteIterator arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.pour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterator asByteIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteListIterator asByteIterator(java.util.ListIterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$ListIteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean any(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, java.util.function.IntPredicate arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean all(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, java.util.function.IntPredicate arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, java.util.function.IntPredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, java.util.function.IntPredicate arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, java.util.function.IntPredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteListIterator fromTo(byte arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterator concat(it.unimi.dsi.fastutil.bytes.ByteIterator[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterator concat(it.unimi.dsi.fastutil.bytes.ByteIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterator unmodifiable(it.unimi.dsi.fastutil.bytes.ByteIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$UnmodifiableIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteBidirectionalIterator unmodifiable(it.unimi.dsi.fastutil.bytes.ByteBidirectionalIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$UnmodifiableBidirectionalIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteListIterator unmodifiable(it.unimi.dsi.fastutil.bytes.ByteListIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$UnmodifiableListIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
