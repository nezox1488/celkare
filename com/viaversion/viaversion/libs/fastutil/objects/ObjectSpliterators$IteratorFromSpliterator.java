package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectSpliterators$IteratorFromSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ObjectSpliterators$IteratorFromSpliterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator, java.util.function.Consumer {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator spliterator;
    private java.lang.Object holder;
    private boolean hasPeeked;

    // ========== МЕТОДЫ ==========

    ObjectSpliterators$IteratorFromSpliterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.holder, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accept(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.tryAdvance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.tryAdvance, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.holder, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.function.Consumer.accept, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.forEachRemaining
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.holder, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.skip
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
