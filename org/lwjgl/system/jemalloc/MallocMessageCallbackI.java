package org.lwjgl.system.jemalloc;

// Декомпилировано с демаппингом из: org/lwjgl/system/jemalloc/MallocMessageCallbackI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MallocMessageCallbackI implements org.lwjgl.system.CallbackI$V {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE = "(pp)v";

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Строковые константы: "(pp)v"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void callback(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.jemalloc.MallocMessageCallbackI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void invoke(long arg0, long arg1);

}
