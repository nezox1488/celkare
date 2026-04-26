package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/StructBuffer$StructIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class StructBuffer$StructIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private long address;
    private java.nio.ByteBuffer container;
    private org.lwjgl.system.Struct factory;
    private int index;
    private int fence;

    // ========== МЕТОДЫ ==========

    StructBuffer$StructIterator(long arg0, java.nio.ByteBuffer arg1, org.lwjgl.system.Struct arg2, int arg3, int arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructIterator.address, org.lwjgl.system.StructBuffer$StructIterator.container, org.lwjgl.system.StructBuffer$StructIterator.factory, org.lwjgl.system.StructBuffer$StructIterator.index, org.lwjgl.system.StructBuffer$StructIterator.fence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructIterator.index, org.lwjgl.system.StructBuffer$StructIterator.fence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.lwjgl.system.Struct next() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.NoSuchElementException.<init>, org.lwjgl.system.Struct.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.StructBuffer$StructIterator.fence, org.lwjgl.system.StructBuffer$StructIterator.index, org.lwjgl.system.StructBuffer$StructIterator.factory, org.lwjgl.system.StructBuffer$StructIterator.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.Struct.wrap, java.util.function.Consumer.accept
        // Доступ к полям: org.lwjgl.system.StructBuffer$StructIterator.index, org.lwjgl.system.StructBuffer$StructIterator.fence, org.lwjgl.system.StructBuffer$StructIterator.factory, org.lwjgl.system.StructBuffer$StructIterator.address, org.lwjgl.system.StructBuffer$StructIterator.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.StructBuffer$StructIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
