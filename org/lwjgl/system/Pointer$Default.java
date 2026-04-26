package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/Pointer$Default.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Pointer$Default implements org.lwjgl.system.Pointer {

    // ========== ПОЛЯ ==========
    protected static final sun.misc.Unsafe UNSAFE;
    protected static final long ADDRESS;
    protected static final long BUFFER_CONTAINER;
    protected static final long BUFFER_MARK;
    protected static final long BUFFER_POSITION;
    protected static final long BUFFER_LIMIT;
    protected static final long BUFFER_CAPACITY;
    protected long address;

    // ========== МЕТОДЫ ==========

    protected Pointer$Default(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Pointer$Default.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long address() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.Pointer$Default.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Pointer.address
        // Доступ к полям: org.lwjgl.system.Pointer$Default.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Доступ к полям: org.lwjgl.system.Pointer$Default.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "%s pointer [0x%X]"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.Long.valueOf, java.lang.String.format
        // Доступ к полям: org.lwjgl.system.Pointer$Default.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.CustomBuffer wrap(java.lang.Class arg0, long arg1, int arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.putLong, sun.misc.Unsafe.putInt
        // Доступ к полям: org.lwjgl.system.Pointer$Default.UNSAFE, org.lwjgl.system.Pointer$Default.ADDRESS, org.lwjgl.system.Pointer$Default.BUFFER_MARK, org.lwjgl.system.Pointer$Default.BUFFER_LIMIT, org.lwjgl.system.Pointer$Default.BUFFER_CAPACITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.CustomBuffer wrap(java.lang.Class arg0, long arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.putLong, sun.misc.Unsafe.putInt, sun.misc.Unsafe.putObject
        // Доступ к полям: org.lwjgl.system.Pointer$Default.UNSAFE, org.lwjgl.system.Pointer$Default.ADDRESS, org.lwjgl.system.Pointer$Default.BUFFER_MARK, org.lwjgl.system.Pointer$Default.BUFFER_LIMIT, org.lwjgl.system.Pointer$Default.BUFFER_CAPACITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
