package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/Callback.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Callback implements org.lwjgl.system.Pointer, org.lwjgl.system.NativeResource {

    // ========== ПОЛЯ ==========
    private static final boolean DEBUG_ALLOCATOR;
    private static final long VOID;
    private static final long BOOLEAN;
    private static final long BYTE;
    private static final long SHORT;
    private static final long INT;
    private static final long LONG;
    private static final long FLOAT;
    private static final long DOUBLE;
    private static final long PTR;
    private long address;

    // ========== МЕТОДЫ ==========

    protected Callback(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.lwjgl.system.Callback.create
        // Доступ к полям: org.lwjgl.system.Callback.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Callback(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, org.lwjgl.system.Checks.check
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Callback.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long address() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.Callback.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.Callback.address, org.lwjgl.system.Callback.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native long getNativeCallbacks(java.lang.reflect.Method[] arg0, long arg1);

    public static java.lang.String __stdcall(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "_s"
        // Вызовы методов: org.lwjgl.system.Platform.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.lwjgl.system.Platform.WINDOWS, org.lwjgl.system.Pointer.BITS32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long create(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Failed to create the DCCallbac..."
        // Числовые константы: 2
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.lwjgl.system.Callback.getNativeFunction, org.lwjgl.system.jni.JNINativeInterface.NewGlobalRef, org.lwjgl.system.dyncall.DynCallback.dcbNewCallback
        // Доступ к полям: org.lwjgl.system.Callback.DEBUG_ALLOCATOR, org.lwjgl.system.Callback.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getNativeFunction(char arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.lwjgl.system.Callback.VOID, org.lwjgl.system.Callback.BOOLEAN, org.lwjgl.system.Callback.BYTE, org.lwjgl.system.Callback.SHORT, org.lwjgl.system.Callback.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.system.CallbackI get(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbGetUserData, org.lwjgl.system.MemoryUtil.memGlobalRefToObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.CallbackI getSafe(long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Callback.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void free(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbGetUserData, org.lwjgl.system.jni.JNINativeInterface.DeleteGlobalRef, org.lwjgl.system.MemoryManage$DebugAllocator.untrack, org.lwjgl.system.dyncall.DynCallback.dcbFreeCallback
        // Доступ к полям: org.lwjgl.system.Callback.DEBUG_ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Callback.address
        // Доступ к полям: org.lwjgl.system.Callback.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Доступ к полям: org.lwjgl.system.Callback.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "%s pointer [0x%X]"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.Long.valueOf, java.lang.String.format
        // Доступ к полям: org.lwjgl.system.Callback.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
