package org.lwjgl.system.jemalloc;

// Декомпилировано с демаппингом из: org/lwjgl/system/jemalloc/ExtentDestroyI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ExtentDestroyI implements org.lwjgl.system.CallbackI$Z {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE = "(pppBi)B";

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Строковые константы: "(pppBi)B"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean callback(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.dyncall.DynCallback.dcbArgBool, org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.system.jemalloc.ExtentDestroyI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean invoke(long arg0, long arg1, long arg2, boolean arg3, int arg4);

}
