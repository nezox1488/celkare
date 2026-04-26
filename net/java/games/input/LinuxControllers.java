package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxControllers.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxControllers {

    // ========== ПОЛЯ ==========
    private static final net.java.games.input.LinuxEvent linux_event;
    private static final net.java.games.input.LinuxAbsInfo abs_info;

    // ========== МЕТОДЫ ==========

    LinuxControllers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final synchronized boolean getNextDeviceEvent(net.java.games.input.Event arg0, net.java.games.input.LinuxEventDevice arg1) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getNextEvent, net.java.games.input.LinuxEvent.getDescriptor, net.java.games.input.LinuxEventDevice.mapDescriptor, net.java.games.input.LinuxEvent.getValue, net.java.games.input.LinuxComponent.convertValue
        // Доступ к полям: net.java.games.input.LinuxControllers.linux_event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final synchronized float poll(net.java.games.input.LinuxEventComponent arg0) throws java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "Unkown native_type: "
        // Вызовы методов: net.java.games.input.LinuxEventComponent.getDescriptor, net.java.games.input.LinuxAxisDescriptor.getType, net.java.games.input.LinuxAxisDescriptor.getCode, net.java.games.input.LinuxEventComponent.getDevice, net.java.games.input.LinuxEventDevice.isKeySet
        // Доступ к полям: net.java.games.input.LinuxControllers.abs_info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
