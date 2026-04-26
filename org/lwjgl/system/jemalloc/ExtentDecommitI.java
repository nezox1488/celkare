package org.lwjgl.system.jemalloc;

// Декомпилировано с демаппингом из: org/lwjgl/system/jemalloc/ExtentDecommitI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ExtentDecommitI implements org.lwjgl.system.CallbackI$Z {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE = "(pppppi)B";

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Строковые константы: "(pppppi)B"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean callback(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.system.jemalloc.ExtentDecommitI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean invoke(long arg0, long arg1, long arg2, long arg3, long arg4, int arg5);

}
