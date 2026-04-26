package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectIterators$IteratorConcatenator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    final com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public ObjectIterators$IteratorConcatenator(com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.remove
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 64
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.skip и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
