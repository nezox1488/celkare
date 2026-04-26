package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/CustomBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class CustomBuffer extends org.lwjgl.system.Pointer$Default {

    // ========== ПОЛЯ ==========
    protected java.nio.ByteBuffer container;
    protected int mark;
    protected int position;
    protected int limit;
    protected int capacity;

    // ========== МЕТОДЫ ==========

    protected CustomBuffer(long arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Pointer$Default.<init>
        // Доступ к полям: org.lwjgl.system.CustomBuffer.container, org.lwjgl.system.CustomBuffer.mark, org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.limit, org.lwjgl.system.CustomBuffer.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int sizeof();

    public long address0() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.CustomBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long address() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.CustomBuffer.sizeof
        // Доступ к полям: org.lwjgl.system.CustomBuffer.address, org.lwjgl.system.CustomBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long address(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.CustomBuffer.sizeof
        // Доступ к полям: org.lwjgl.system.CustomBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemFree
        // Доступ к полям: org.lwjgl.system.CustomBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.CustomBuffer.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int position() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.lwjgl.system.CustomBuffer position(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.CustomBuffer.self
        // Доступ к полям: org.lwjgl.system.CustomBuffer.limit, org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int limit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.CustomBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.lwjgl.system.CustomBuffer limit(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.CustomBuffer.self
        // Доступ к полям: org.lwjgl.system.CustomBuffer.capacity, org.lwjgl.system.CustomBuffer.limit, org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer mark() {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.CustomBuffer.self
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer reset() {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.InvalidMarkException.<init>, org.lwjgl.system.CustomBuffer.self
        // Доступ к полям: org.lwjgl.system.CustomBuffer.mark, org.lwjgl.system.CustomBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer clear() {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.CustomBuffer.self
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.capacity, org.lwjgl.system.CustomBuffer.limit, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer flip() {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.CustomBuffer.self
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.limit, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer rewind() {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.CustomBuffer.self
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int remaining() {
        // Байткод инструкций: 6
        // Доступ к полям: org.lwjgl.system.CustomBuffer.limit, org.lwjgl.system.CustomBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasRemaining() {
        // Байткод инструкций: 11
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.lwjgl.system.CustomBuffer slice() {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Object.getClass, sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, java.lang.Integer.toUnsignedLong, org.lwjgl.system.CustomBuffer.sizeof и другие...
        // Доступ к полям: org.lwjgl.system.CustomBuffer.UNSAFE, org.lwjgl.system.CustomBuffer.ADDRESS, org.lwjgl.system.CustomBuffer.address, org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.BUFFER_MARK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer slice(int arg0, int arg1) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Object.getClass, sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, java.lang.Integer.toUnsignedLong и другие...
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.limit, org.lwjgl.system.CustomBuffer.capacity, org.lwjgl.system.CustomBuffer.UNSAFE, org.lwjgl.system.CustomBuffer.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer duplicate() {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.getClass, sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.putLong, sun.misc.Unsafe.putInt и другие...
        // Доступ к полям: org.lwjgl.system.CustomBuffer.UNSAFE, org.lwjgl.system.CustomBuffer.ADDRESS, org.lwjgl.system.CustomBuffer.address, org.lwjgl.system.CustomBuffer.BUFFER_MARK, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer put(org.lwjgl.system.CustomBuffer arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.CustomBuffer.remaining, java.nio.BufferOverflowException.<init>, org.lwjgl.system.CustomBuffer.address, java.lang.Integer.toUnsignedLong
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.CustomBuffer compact() {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.CustomBuffer.address, org.lwjgl.system.CustomBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.CustomBuffer.sizeof, org.lwjgl.system.MemoryUtil.memCopy
        // Доступ к полям: org.lwjgl.system.CustomBuffer.address, org.lwjgl.system.CustomBuffer.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "[pos=", " lim=", " cap=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, org.lwjgl.system.CustomBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract org.lwjgl.system.CustomBuffer self();

    protected final int nextGetIndex() {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.BufferUnderflowException.<init>
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int nextPutIndex() {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.BufferOverflowException.<init>
        // Доступ к полям: org.lwjgl.system.CustomBuffer.position, org.lwjgl.system.CustomBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
