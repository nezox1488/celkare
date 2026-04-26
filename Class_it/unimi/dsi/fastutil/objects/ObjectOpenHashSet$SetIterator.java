package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.objects.ObjectArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.ObjectOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ObjectOpenHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectArrayList.set, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectOpenHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectOpenHashSet arg0, it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
