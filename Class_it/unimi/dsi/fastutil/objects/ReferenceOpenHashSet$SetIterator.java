package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ReferenceOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ReferenceOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.objects.ReferenceArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ReferenceOpenHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 74
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceArrayList.set, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ReferenceOpenHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet arg0, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
