package org.lwjgl.system.jemalloc;

// Декомпилировано с демаппингом из: org/lwjgl/system/jemalloc/ExtentMergeI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ExtentMergeI implements org.lwjgl.system.CallbackI$Z {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE = "(pppppBi)B";

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Строковые константы: "(pppppBi)B"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean callback(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.dyncall.DynCallback.dcbArgBool, org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.system.jemalloc.ExtentMergeI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean invoke(long arg0, long arg1, long arg2, long arg3, long arg4, boolean arg5, int arg6);

}
