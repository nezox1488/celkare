package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLDebugMessageARBCallbackI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface GLDebugMessageARBCallbackI implements org.lwjgl.system.CallbackI$V {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE;

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.opengl.GLDebugMessageARBCallbackI.SIGNATURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void callback(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.opengl.GLDebugMessageARBCallbackI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void invoke(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5, long arg6);

}
