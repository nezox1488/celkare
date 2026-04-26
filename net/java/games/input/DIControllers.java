package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DIControllers.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class DIControllers {

    // ========== ПОЛЯ ==========
    private static final net.java.games.input.DIDeviceObjectData di_event;

    // ========== МЕТОДЫ ==========

    DIControllers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final synchronized boolean getNextDeviceEvent(net.java.games.input.Event arg0, net.java.games.input.IDirectInputDevice arg1) throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: net.java.games.input.IDirectInputDevice.getNextEvent, net.java.games.input.IDirectInputDevice.mapEvent, net.java.games.input.IDirectInputDevice.mapObject, net.java.games.input.DIDeviceObject.isRelative, net.java.games.input.DIDeviceObjectData.getData
        // Доступ к полям: net.java.games.input.DIControllers.di_event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final float poll(net.java.games.input.Component arg0, net.java.games.input.DIDeviceObject arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: net.java.games.input.DIDeviceObject.getDevice, net.java.games.input.IDirectInputDevice.getPollData, net.java.games.input.DIDeviceObject.isRelative, net.java.games.input.DIDeviceObject.getRelativePollValue, net.java.games.input.DIDeviceObject.convertValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
