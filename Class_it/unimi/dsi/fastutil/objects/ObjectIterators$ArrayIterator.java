package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectIterators$ArrayIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectIterators$ArrayIterator implements it.unimi.dsi.fastutil.objects.ObjectListIterator {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] array;
    private final int offset;
    private final int length;
    private int curr;

    // ========== МЕТОДЫ ==========

    public ObjectIterators$ArrayIterator(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.array, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.offset, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.array, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.offset, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.array, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.offset, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int skip(int arg0) {
        // Байткод инструкций: 28
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.length, it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
