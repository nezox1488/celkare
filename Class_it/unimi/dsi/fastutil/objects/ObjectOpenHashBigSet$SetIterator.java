package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectOpenHashBigSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectOpenHashBigSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    int base;
    int displ;
    long last;
    long field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.objects.ObjectArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet this$0;

    // ========== МЕТОДЫ ==========

    private ObjectOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.base, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 105
        // Числовые константы: -9223372036854775808, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.c, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void shiftKeys(long arg0) {
        // Байткод инструкций: 97
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectArrayList.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 61
        // Числовые константы: -1, -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectArrayList.set, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet arg0, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
