package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/AWTMouse.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class AWTMouse extends net.java.games.input.Mouse implements java.awt.event.AWTEventListener {

    // ========== ПОЛЯ ==========
    private static final int EVENT_X = 1;
    private static final int EVENT_Y = 2;
    private static final int EVENT_BUTTON = 4;
    private final java.util.List awt_events;
    private final java.util.List processed_awt_events;
    private int event_state;

    // ========== МЕТОДЫ ==========

    protected AWTMouse() {
        // Байткод инструкций: 26
        // Строковые константы: "AWTMouse"
        // Числовые константы: 131120
        // Вызовы методов: net.java.games.input.AWTMouse.createComponents, net.java.games.input.Mouse.<init>, java.util.ArrayList.<init>, java.awt.Toolkit.getDefaultToolkit, java.awt.Toolkit.addAWTEventListener
        // Доступ к полям: net.java.games.input.AWTMouse.awt_events, net.java.games.input.AWTMouse.processed_awt_events, net.java.games.input.AWTMouse.event_state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final net.java.games.input.Component[] createComponents() {
        // Байткод инструкций: 45
        // Вызовы методов: net.java.games.input.AWTMouse$Axis.<init>, net.java.games.input.AWTMouse$Button.<init>
        // Доступ к полям: net.java.games.input.Component$Identifier$Axis.X, net.java.games.input.Component$Identifier$Axis.Y, net.java.games.input.Component$Identifier$Axis.Z, net.java.games.input.Component$Identifier$Button.LEFT, net.java.games.input.Component$Identifier$Button.MIDDLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void processButtons(int arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.AWTMouse.getButton, net.java.games.input.AWTMouse$Button.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final net.java.games.input.AWTMouse$Button getButton(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: net.java.games.input.AWTMouse.getLeft, net.java.games.input.AWTMouse.getMiddle, net.java.games.input.AWTMouse.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void processEvent(java.awt.AWTEvent arg0) throws java.io.IOException {
        // Байткод инструкций: 63
        // Вызовы методов: net.java.games.input.AWTMouse.getWheel, net.java.games.input.AWTMouse$Axis.poll, java.awt.event.MouseWheelEvent.getWheelRotation, net.java.games.input.AWTMouse$Axis.setValue, net.java.games.input.AWTMouse.getX и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: net.java.games.input.AWTMouse.getWheel, net.java.games.input.AWTMouse$Axis.setValue, java.util.List.size, java.util.List.get, net.java.games.input.AWTMouse.processEvent
        // Доступ к полям: net.java.games.input.AWTMouse.awt_events, net.java.games.input.AWTMouse.processed_awt_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final synchronized boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 135
        // Строковые константы: "Unknown event state: "
        // Числовые константы: 1000000, 1000000
        // Вызовы методов: java.util.List.isEmpty, java.util.List.get, java.awt.event.MouseWheelEvent.getWhen, net.java.games.input.AWTMouse.getWheel, java.awt.event.MouseWheelEvent.getWheelRotation и другие...
        // Доступ к полям: net.java.games.input.AWTMouse.processed_awt_events, net.java.games.input.AWTMouse.event_state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized void eventDispatched(java.awt.AWTEvent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: net.java.games.input.AWTMouse.awt_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
