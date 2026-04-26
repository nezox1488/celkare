package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawMouseInfo.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class RawMouseInfo extends net.java.games.input.RawDeviceInfo {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.RawDevice device;
    private final int field4;
    private final int num_buttons;
    private final int sample_rate;

    // ========== МЕТОДЫ ==========

    public RawMouseInfo(net.java.games.input.RawDevice arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.RawDeviceInfo.<init>
        // Доступ к полям: net.java.games.input.RawMouseInfo.device, net.java.games.input.RawMouseInfo.id, net.java.games.input.RawMouseInfo.num_buttons, net.java.games.input.RawMouseInfo.sample_rate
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
        // Доступ к полям: net.java.games.input.RawMouseInfo.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final net.java.games.input.Controller createControllerFromDevice(net.java.games.input.RawDevice arg0, net.java.games.input.SetupAPIDevice arg1) throws java.io.IOException {
        // Байткод инструкций: 79
        // Вызовы методов: net.java.games.input.RawMouse$Axis.<init>, net.java.games.input.DIIdentifierMap.getButtonIdentifier, net.java.games.input.DIIdentifierMap.mapMouseButtonIdentifier, net.java.games.input.RawMouse$Button.<init>, net.java.games.input.SetupAPIDevice.getName и другие...
        // Доступ к полям: net.java.games.input.RawMouseInfo.num_buttons, net.java.games.input.Component$Identifier$Axis.X, net.java.games.input.Component$Identifier$Axis.Y, net.java.games.input.Component$Identifier$Axis.Z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
