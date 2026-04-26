package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ReferenceOpenHashBigSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ReferenceOpenHashBigSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    int base;
    int displ;
    long last;
    long field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.objects.ReferenceArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet this$0;

    // ========== МЕТОДЫ ==========

    private ReferenceOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.base, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 106
        // Числовые константы: -9223372036854775808, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.c, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void shiftKeys(long arg0) {
        // Байткод инструкций: 98
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 61
        // Числовые константы: -1, -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceArrayList.set, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ReferenceOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet arg0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
