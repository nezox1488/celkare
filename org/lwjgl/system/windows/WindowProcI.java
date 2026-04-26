package org.lwjgl.system.windows;

// Декомпилировано с демаппингом из: org/lwjgl/system/windows/WindowProcI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface WindowProcI implements org.lwjgl.system.CallbackI$P {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE;

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.windows.WindowProcI.SIGNATURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long callback(long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.system.windows.WindowProcI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public abstract long invoke(long arg0, int arg1, long arg2, long arg3);

}
