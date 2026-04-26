package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/Struct.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Struct extends org.lwjgl.system.Pointer$Default {

    // ========== ПОЛЯ ==========
    protected static final int DEFAULT_PACK_ALIGNMENT;
    protected static final int DEFAULT_ALIGN_AS = 0;
    private static final long CONTAINER;
    private java.nio.ByteBuffer container;

    // ========== МЕТОДЫ ==========

    protected Struct(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.Pointer$Default.<init>
        // Доступ к полям: org.lwjgl.system.Struct.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int sizeof();

    public void clear() {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Struct.address, org.lwjgl.system.Struct.sizeof, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void free() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.Struct.address, org.lwjgl.system.MemoryUtil.nmemFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isNull(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Struct.checkMemberOffset, org.lwjgl.system.Struct.address, org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static org.lwjgl.system.Struct wrap(java.lang.Class arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.putLong
        // Доступ к полям: org.lwjgl.system.Struct.UNSAFE, org.lwjgl.system.Struct.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct wrap(java.lang.Class arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.putLong, sun.misc.Unsafe.putObject
        // Доступ к полям: org.lwjgl.system.Struct.UNSAFE, org.lwjgl.system.Struct.ADDRESS, org.lwjgl.system.Struct.CONTAINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.lwjgl.system.Struct wrap(long arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.getClass, sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, java.lang.Integer.toUnsignedLong, org.lwjgl.system.Struct.sizeof
        // Доступ к полям: org.lwjgl.system.Struct.UNSAFE, org.lwjgl.system.Struct.ADDRESS, org.lwjgl.system.Struct.CONTAINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkMemberOffset(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Invalid member offset."
        // Вызовы методов: org.lwjgl.system.Struct.sizeof, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.lwjgl.system.Struct.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static java.nio.ByteBuffer __checkContainer(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.check
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long getBytes(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected static long __checkMalloc(int arg0, int arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "Invalid number of elements", "The request allocation is too ..."
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG, org.lwjgl.system.Struct.BITS32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected static java.nio.ByteBuffer __create(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.Struct.getBytes, org.lwjgl.system.APIUtil.apiCheckAllocation, java.nio.ByteBuffer.allocateDirect, java.nio.ByteOrder.nativeOrder, java.nio.ByteBuffer.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Member __padding(int arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Struct.__member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Member __member(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.Struct.__member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Member __member(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Struct.__member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Member __member(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.Struct$Member.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Member __array(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Struct.__array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Member __array(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Struct$Member.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Member __array(int arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Struct$Member.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Layout __union(org.lwjgl.system.Struct$Member[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Struct.__union
        // Доступ к полям: org.lwjgl.system.Struct.DEFAULT_PACK_ALIGNMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Layout __union(int arg0, int arg1, org.lwjgl.system.Struct$Member[] arg2) {
        // Байткод инструкций: 72
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Math.max, org.lwjgl.system.Struct$Member.getAlignment, java.util.List.add, org.lwjgl.system.Struct.addNestedMembers и другие...
        // Доступ к полям: org.lwjgl.system.Struct$Member.size, org.lwjgl.system.Struct$Member.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Layout __struct(org.lwjgl.system.Struct$Member[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Struct.__struct
        // Доступ к полям: org.lwjgl.system.Struct.DEFAULT_PACK_ALIGNMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.lwjgl.system.Struct$Layout __struct(int arg0, int arg1, org.lwjgl.system.Struct$Member[] arg2) {
        // Байткод инструкций: 82
        // Вызовы методов: java.util.ArrayList.<init>, org.lwjgl.system.Struct$Member.getAlignment, org.lwjgl.system.Struct.align, java.lang.Math.max, java.util.List.add и другие...
        // Доступ к полям: org.lwjgl.system.Struct$Member.offset, org.lwjgl.system.Struct$Member.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addNestedMembers(org.lwjgl.system.Struct$Member arg0, java.util.List arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.lwjgl.system.Struct$Layout.members, org.lwjgl.system.Struct$Member.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int align(int arg0, int arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
