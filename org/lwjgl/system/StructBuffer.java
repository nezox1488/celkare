package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/StructBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class StructBuffer extends org.lwjgl.system.CustomBuffer implements java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    protected StructBuffer(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.CustomBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected StructBuffer(long arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.CustomBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int sizeof() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.Struct.sizeof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.lwjgl.system.Struct get() {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.StructBuffer.nextGetIndex, org.lwjgl.system.Struct.wrap
        // Доступ к полям: org.lwjgl.system.StructBuffer.address, org.lwjgl.system.StructBuffer.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.StructBuffer get(org.lwjgl.system.Struct arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.Struct.sizeof, org.lwjgl.system.StructBuffer.nextGetIndex, java.lang.Integer.toUnsignedLong, org.lwjgl.system.Struct.address
        // Доступ к полям: org.lwjgl.system.StructBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.StructBuffer put(org.lwjgl.system.Struct arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.Struct.sizeof, org.lwjgl.system.Struct.address, org.lwjgl.system.StructBuffer.nextPutIndex, java.lang.Integer.toUnsignedLong
        // Доступ к полям: org.lwjgl.system.StructBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.Struct get(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.StructBuffer.check, org.lwjgl.system.Struct.wrap
        // Доступ к полям: org.lwjgl.system.StructBuffer.address, org.lwjgl.system.StructBuffer.limit, org.lwjgl.system.StructBuffer.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.StructBuffer get(int arg0, org.lwjgl.system.Struct arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.Struct.sizeof, org.lwjgl.system.Checks.check, org.lwjgl.system.Struct.address, org.lwjgl.system.MemoryUtil.memCopy
        // Доступ к полям: org.lwjgl.system.StructBuffer.address, org.lwjgl.system.StructBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.StructBuffer put(int arg0, org.lwjgl.system.Struct arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.Struct.sizeof, org.lwjgl.system.Struct.address, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memCopy
        // Доступ к полям: org.lwjgl.system.StructBuffer.address, org.lwjgl.system.StructBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.StructBuffer$StructIterator.<init>
        // Доступ к полям: org.lwjgl.system.StructBuffer.address, org.lwjgl.system.StructBuffer.container, org.lwjgl.system.StructBuffer.position, org.lwjgl.system.StructBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.Struct.wrap, java.util.function.Consumer.accept
        // Доступ к полям: org.lwjgl.system.StructBuffer.position, org.lwjgl.system.StructBuffer.limit, org.lwjgl.system.StructBuffer.address, org.lwjgl.system.StructBuffer.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.StructBuffer.getElementFactory, org.lwjgl.system.StructBuffer$StructSpliterator.<init>
        // Доступ к полям: org.lwjgl.system.StructBuffer.address, org.lwjgl.system.StructBuffer.container, org.lwjgl.system.StructBuffer.position, org.lwjgl.system.StructBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream stream() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.StructBuffer.spliterator, java.util.stream.StreamSupport.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream parallelStream() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.StructBuffer.spliterator, java.util.stream.StreamSupport.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract org.lwjgl.system.Struct getElementFactory();

    private static int check(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
