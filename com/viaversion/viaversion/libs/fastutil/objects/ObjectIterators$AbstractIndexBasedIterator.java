package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectIterators$AbstractIndexBasedIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ObjectIterators$AbstractIndexBasedIterator extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectIterator {

    // ========== ПОЛЯ ==========
    protected final int minPos;
    protected int pos;
    protected int lastReturned;

    // ========== МЕТОДЫ ==========

    protected ObjectIterators$AbstractIndexBasedIterator(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectIterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.minPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object get(int arg0);

    protected abstract void remove(int arg0);

    protected abstract int getMaxPos();

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.get
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.remove
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.lastReturned, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.get, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
