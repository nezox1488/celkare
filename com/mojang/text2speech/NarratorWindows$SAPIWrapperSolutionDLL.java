package com.mojang.text2speech;

// Декомпилировано с демаппингом из: com/mojang/text2speech/NarratorWindows$SAPIWrapperSolutionDLL.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class NarratorWindows$SAPIWrapperSolutionDLL {

    // ========== МЕТОДЫ ==========

    private NarratorWindows$SAPIWrapperSolutionDLL() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long init();

    public static native void uninit(long arg0);

    public static native void queue(long arg0, com.sun.jna.WString arg1, boolean arg2);

}
