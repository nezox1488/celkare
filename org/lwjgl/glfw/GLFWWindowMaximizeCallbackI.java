package org.lwjgl.glfw;

// Декомпилировано с демаппингом из: org/lwjgl/glfw/GLFWWindowMaximizeCallbackI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface GLFWWindowMaximizeCallbackI implements org.lwjgl.system.CallbackI$V {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE = "(pi)v";

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Строковые константы: "(pi)v"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void callback(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.glfw.GLFWWindowMaximizeCallbackI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void invoke(long arg0, boolean arg1);

}
