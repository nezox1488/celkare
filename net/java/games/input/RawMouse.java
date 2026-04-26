package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawMouse.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawMouse extends net.java.games.input.Mouse {

    // ========== ПОЛЯ ==========
    private static final int EVENT_DONE = 1;
    private static final int EVENT_X = 2;
    private static final int EVENT_Y = 3;
    private static final int EVENT_Z = 4;
    private static final int EVENT_BUTTON_0 = 5;
    private static final int EVENT_BUTTON_1 = 6;
    private static final int EVENT_BUTTON_2 = 7;
    private static final int EVENT_BUTTON_3 = 8;
    private static final int EVENT_BUTTON_4 = 9;
    private final net.java.games.input.RawDevice device;
    private final net.java.games.input.RawMouseEvent current_event;
    private int event_state;

    // ========== МЕТОДЫ ==========

    protected RawMouse(java.lang.String arg0, net.java.games.input.RawDevice arg1, net.java.games.input.Component[] arg2, net.java.games.input.Controller[] arg3, net.java.games.input.Rumbler[] arg4) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: net.java.games.input.Mouse.<init>, net.java.games.input.RawMouseEvent.<init>
        // Доступ к полям: net.java.games.input.RawMouse.current_event, net.java.games.input.RawMouse.event_state, net.java.games.input.RawMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.RawDevice.pollMouse
        // Доступ к полям: net.java.games.input.RawMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final boolean makeButtonEvent(net.java.games.input.RawMouseEvent arg0, net.java.games.input.Event arg1, net.java.games.input.Component arg2, int arg3, int arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: net.java.games.input.RawMouseEvent.getButtonFlags, net.java.games.input.RawMouseEvent.getNanos, net.java.games.input.Event.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final synchronized boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 172
        // Строковые константы: "Unknown event state: "
        // Вызовы методов: net.java.games.input.RawDevice.getNextMouseEvent, net.java.games.input.RawDevice.getEventRelativeX, net.java.games.input.RawMouse.getX, net.java.games.input.RawMouseEvent.getNanos, net.java.games.input.Event.set и другие...
        // Доступ к полям: net.java.games.input.RawMouse.event_state, net.java.games.input.RawMouse.device, net.java.games.input.RawMouse.current_event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.RawDevice.setBufferSize
        // Доступ к полям: net.java.games.input.RawMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
