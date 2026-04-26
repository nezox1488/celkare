package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.objects.ObjectArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ObjectOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectArrayList.set, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet arg0, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
