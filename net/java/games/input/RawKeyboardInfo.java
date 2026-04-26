package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawKeyboardInfo.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class RawKeyboardInfo extends net.java.games.input.RawDeviceInfo {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.RawDevice device;
    private final int type;
    private final int sub_type;
    private final int keyboard_mode;
    private final int num_function_keys;
    private final int num_indicators;
    private final int num_keys_total;

    // ========== МЕТОДЫ ==========

    public RawKeyboardInfo(net.java.games.input.RawDevice arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: net.java.games.input.RawDeviceInfo.<init>
        // Доступ к полям: net.java.games.input.RawKeyboardInfo.device, net.java.games.input.RawKeyboardInfo.type, net.java.games.input.RawKeyboardInfo.sub_type, net.java.games.input.RawKeyboardInfo.keyboard_mode, net.java.games.input.RawKeyboardInfo.num_function_keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getUsage() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getUsagePage() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long getHandle() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.RawDevice.getHandle
        // Доступ к полям: net.java.games.input.RawKeyboardInfo.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final net.java.games.input.Controller createControllerFromDevice(net.java.games.input.RawDevice arg0, net.java.games.input.SetupAPIDevice arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.SetupAPIDevice.getName, net.java.games.input.RawKeyboard.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
