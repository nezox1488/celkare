package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class IntOpenHashSet$SetIterator implements com.viaversion.viaversion.libs.fastutil.ints.IntIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    com.viaversion.viaversion.libs.fastutil.ints.IntArrayList wrapped;
    final com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private IntOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.last, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.getInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.c, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.shiftKeys, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.getInt, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.remove и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.last, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 84
        // Числовые константы: -2147483648
        // Вызовы методов: java.util.function.IntConsumer.accept, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.getInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet arg0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
