package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectSpliterators$SingletonSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectSpliterators$SingletonSpliterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator {

    // ========== ПОЛЯ ==========
    private final java.lang.Object element;
    private final java.util.Comparator comparator;
    private boolean consumed;
    private static final int CHARACTERISTICS = 17493;

    // ========== МЕТОДЫ ==========

    public ObjectSpliterators$SingletonSpliterator(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectSpliterators$SingletonSpliterator(java.lang.Object arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.consumed, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.element, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.consumed, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.consumed, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SingletonSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
