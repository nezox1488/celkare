package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/KeyboardUtils$X11KeyboardUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class KeyboardUtils$X11KeyboardUtils extends com.sun.jna.platform.KeyboardUtils$NativeKeyboardUtils {

    // ========== МЕТОДЫ ==========

    private KeyboardUtils$X11KeyboardUtils() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.KeyboardUtils$NativeKeyboardUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int toKeySym(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Числовые константы: 65505, 65505, 65508, 65507, 65514 и еще 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isPressed(int arg0, int arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "Can't open X Display"
        // Вызовы методов: com.sun.jna.platform.unix.X11.XOpenDisplay, java.lang.Error.<init>, com.sun.jna.platform.unix.X11.XQueryKeymap, com.sun.jna.platform.KeyboardUtils$X11KeyboardUtils.toKeySym, com.sun.jna.platform.unix.X11.XKeycodeToKeysym и другие...
        // Доступ к полям: com.sun.jna.platform.unix.X11.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    KeyboardUtils$X11KeyboardUtils(com.sun.jna.platform.KeyboardUtils$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.KeyboardUtils$X11KeyboardUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
