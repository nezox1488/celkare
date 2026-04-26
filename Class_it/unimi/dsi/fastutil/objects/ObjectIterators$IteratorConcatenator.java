package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.objects.ObjectIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.objects.ObjectIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public ObjectIterators$IteratorConcatenator(it.unimi.dsi.fastutil.objects.ObjectIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ObjectIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterator.skip, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.objects.ObjectIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
