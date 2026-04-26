package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ObjectOpenHashSet$SetIterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList wrapped;
    final com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ObjectOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.get и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.c, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.set, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.remove и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 84
        // Числовые константы: -2147483648
        // Вызовы методов: java.util.function.Consumer.accept, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.get и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet arg0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
