package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawDeviceInfo.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

abstract class RawDeviceInfo {

    // ========== МЕТОДЫ ==========

    RawDeviceInfo() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract net.java.games.input.Controller createControllerFromDevice(net.java.games.input.RawDevice arg0, net.java.games.input.SetupAPIDevice arg1) throws java.io.IOException;

    public abstract int getUsage();

    public abstract int getUsagePage();

    public abstract long getHandle();

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: net.java.games.input.RawDeviceInfo.getUsage, net.java.games.input.RawDeviceInfo.getUsagePage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 6
        // Вызовы методов: net.java.games.input.RawDeviceInfo.getUsage, net.java.games.input.RawDeviceInfo.getUsagePage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
