package org.lwjgl.system.jemalloc;

// Декомпилировано с демаппингом из: org/lwjgl/system/jemalloc/ExtentAllocI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ExtentAllocI implements org.lwjgl.system.CallbackI$P {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SIGNATURE = "(ppppppi)p";

    // ========== МЕТОДЫ ==========

    public java.lang.String getSignature() {
        // Байткод инструкций: 2
        // Строковые константы: "(ppppppi)p"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long callback(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.dyncall.DynCallback.dcbArgPointer, org.lwjgl.system.dyncall.DynCallback.dcbArgInt, org.lwjgl.system.jemalloc.ExtentAllocI.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public abstract long invoke(long arg0, long arg1, long arg2, long arg3, long arg4, long arg5, int arg6);

}
