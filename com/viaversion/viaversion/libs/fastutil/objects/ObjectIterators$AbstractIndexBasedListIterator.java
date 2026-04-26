package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectIterators$AbstractIndexBasedListIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ObjectIterators$AbstractIndexBasedListIterator extends com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator {

    // ========== МЕТОДЫ ==========

    protected ObjectIterators$AbstractIndexBasedListIterator(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void add(int arg0, java.lang.Object arg1);

    protected abstract void set(int arg0, java.lang.Object arg1);

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.minPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.hasPrevious, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.get
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.add
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.set
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int back(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.minPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
