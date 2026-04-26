package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/StructBuffer$StructSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class StructBuffer$StructSpliterator implements java.util.Spliterator {

    // ========== ПОЛЯ ==========
    private long address;
    private java.nio.ByteBuffer container;
    private org.lwjgl.system.Struct factory;
    private int index;
    private int fence;

    // ========== МЕТОДЫ ==========

    StructBuffer$StructSpliterator(long arg0, java.nio.ByteBuffer arg1, org.lwjgl.system.Struct arg2, int arg3, int arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructSpliterator.address, org.lwjgl.system.StructBuffer$StructSpliterator.container, org.lwjgl.system.StructBuffer$StructSpliterator.factory, org.lwjgl.system.StructBuffer$StructSpliterator.index, org.lwjgl.system.StructBuffer$StructSpliterator.fence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.Struct.wrap, java.util.function.Consumer.accept
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructSpliterator.index, org.lwjgl.system.StructBuffer$StructSpliterator.fence, org.lwjgl.system.StructBuffer$StructSpliterator.factory, org.lwjgl.system.StructBuffer$StructSpliterator.address, org.lwjgl.system.StructBuffer$StructSpliterator.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.StructBuffer$StructSpliterator.<init>
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructSpliterator.index, org.lwjgl.system.StructBuffer$StructSpliterator.fence, org.lwjgl.system.StructBuffer$StructSpliterator.address, org.lwjgl.system.StructBuffer$StructSpliterator.container, org.lwjgl.system.StructBuffer$StructSpliterator.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 7
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructSpliterator.fence, org.lwjgl.system.StructBuffer$StructSpliterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.Struct.wrap, java.util.function.Consumer.accept
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructSpliterator.index, org.lwjgl.system.StructBuffer$StructSpliterator.fence, org.lwjgl.system.StructBuffer$StructSpliterator.factory, org.lwjgl.system.StructBuffer$StructSpliterator.address, org.lwjgl.system.StructBuffer$StructSpliterator.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
