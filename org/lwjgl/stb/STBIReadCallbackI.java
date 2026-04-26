package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBIReadCallbackI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface STBIReadCallbackI implements org.lwjgl.system.CallbackI$I {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE = "(ppi)i";

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Строковые константы: "(ppi)i"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int callback(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.stb.STBIReadCallbackI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int invoke(long arg0, long arg1, int arg2);

}
