package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectIterators$ArrayIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectIterators$ArrayIterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] array;
    private final int offset;
    private final int length;
    private int curr;

    // ========== МЕТОДЫ ==========

    public ObjectIterators$ArrayIterator(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
