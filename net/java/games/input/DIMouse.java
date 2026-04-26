package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DIMouse.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class DIMouse extends net.java.games.input.Mouse {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.IDirectInputDevice device;

    // ========== МЕТОДЫ ==========

    protected DIMouse(net.java.games.input.IDirectInputDevice arg0, net.java.games.input.Component[] arg1, net.java.games.input.Controller[] arg2, net.java.games.input.Rumbler[] arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.IDirectInputDevice.getProductName, net.java.games.input.Mouse.<init>
        // Доступ к полям: net.java.games.input.DIMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.IDirectInputDevice.pollAll
        // Доступ к полям: net.java.games.input.DIMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.DIControllers.getNextDeviceEvent
        // Доступ к полям: net.java.games.input.DIMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.IDirectInputDevice.setBufferSize
        // Доступ к полям: net.java.games.input.DIMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
