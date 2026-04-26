package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawHIDInfo.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class RawHIDInfo extends net.java.games.input.RawDeviceInfo {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.RawDevice device;
    private final int vendor_id;
    private final int product_id;
    private final int version;
    private final int page;
    private final int usage;

    // ========== МЕТОДЫ ==========

    public RawHIDInfo(net.java.games.input.RawDevice arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: net.java.games.input.RawDeviceInfo.<init>
        // Доступ к полям: net.java.games.input.RawHIDInfo.device, net.java.games.input.RawHIDInfo.vendor_id, net.java.games.input.RawHIDInfo.product_id, net.java.games.input.RawHIDInfo.version, net.java.games.input.RawHIDInfo.page
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getUsage() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawHIDInfo.usage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getUsagePage() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawHIDInfo.page
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long getHandle() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.RawDevice.getHandle
        // Доступ к полям: net.java.games.input.RawHIDInfo.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final net.java.games.input.Controller createControllerFromDevice(net.java.games.input.RawDevice arg0, net.java.games.input.SetupAPIDevice arg1) throws java.io.IOException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
