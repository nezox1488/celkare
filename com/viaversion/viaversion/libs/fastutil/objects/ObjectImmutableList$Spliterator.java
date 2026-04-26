package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectImmutableList$Spliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ObjectImmutableList$Spliterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator {

    // ========== ПОЛЯ ==========
    int pos;
    int max;
    static final boolean $assertionsDisabled;
    final com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList this$0;

    // ========== МЕТОДЫ ==========

    public ObjectImmutableList$Spliterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList.access$000, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ObjectImmutableList$Spliterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "pos ", " must be <= max "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.$assertionsDisabled, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 7
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList.access$000, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList.access$000, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.SafeMath.safeLongToInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
