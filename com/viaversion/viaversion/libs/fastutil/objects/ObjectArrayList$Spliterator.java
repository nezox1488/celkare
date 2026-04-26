package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectArrayList$Spliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ObjectArrayList$Spliterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator {

    // ========== ПОЛЯ ==========
    boolean hasSplit;
    int pos;
    int max;
    static final boolean $assertionsDisabled;
    final com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList this$0;

    // ========== МЕТОДЫ ==========

    public ObjectArrayList$Spliterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ObjectArrayList$Spliterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 40
        // Строковые константы: "pos ", " must be <= max "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.$assertionsDisabled, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getWorkingMax() {
        // Байткод инструкций: 12
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.getWorkingMax
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.getWorkingMax, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.getWorkingMax, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.getWorkingMax и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.getWorkingMax, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
