package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectSpliterators$AbstractIndexBasedSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ObjectSpliterators$AbstractIndexBasedSpliterator extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSpliterator {

    // ========== ПОЛЯ ==========
    protected int pos;

    // ========== МЕТОДЫ ==========

    protected ObjectSpliterators$AbstractIndexBasedSpliterator(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object get(int arg0);

    protected abstract int getMaxPos();

    protected abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator makeForSplit(int arg0, int arg1);

    protected int computeSplitPoint() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void splitPointCheck(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "splitPoint ", " outside of range of current p...", " and range end "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.get, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.get, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.getMaxPos и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.computeSplitPoint, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.splitPointCheck, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.makeForSplit
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
