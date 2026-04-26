package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/AWTKeyboard.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class AWTKeyboard extends net.java.games.input.Keyboard implements java.awt.event.AWTEventListener {

    // ========== ПОЛЯ ==========
    private final java.util.List awt_events;
    private net.java.games.input.Event[] processed_events;
    private int processed_events_index;
    static java.lang.Class class$java$awt$event$KeyEvent;

    // ========== МЕТОДЫ ==========

    protected AWTKeyboard() {
        // Байткод инструкций: 21
        // Строковые константы: "AWTKeyboard"
        // Числовые константы: 8
        // Вызовы методов: net.java.games.input.AWTKeyboard.createComponents, net.java.games.input.Keyboard.<init>, java.util.ArrayList.<init>, java.awt.Toolkit.getDefaultToolkit, java.awt.Toolkit.addAWTEventListener
        // Доступ к полям: net.java.games.input.AWTKeyboard.awt_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final net.java.games.input.Component[] createComponents() {
        // Байткод инструкций: 148
        // Строковые константы: "java.awt.event.KeyEvent", "VK_"
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.AWTKeyboard.class$, java.lang.Class.getFields, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isStatic и другие...
        // Доступ к полям: net.java.games.input.AWTKeyboard.class$java$awt$event$KeyEvent, java.lang.Integer.TYPE, net.java.games.input.Component$Identifier$Key.UNKNOWN, net.java.games.input.Component$Identifier$Key.RCONTROL, net.java.games.input.Component$Identifier$Key.LCONTROL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void resizeEventQueue(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: net.java.games.input.Event.<init>
        // Доступ к полям: net.java.games.input.AWTKeyboard.processed_events, net.java.games.input.AWTKeyboard.processed_events_index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.AWTKeyboard.resizeEventQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void eventDispatched(java.awt.AWTEvent arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.add
        // Доступ к полям: net.java.games.input.AWTKeyboard.awt_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.List.size, java.util.List.get, net.java.games.input.AWTKeyboard.processEvent, java.util.List.clear
        // Доступ к полям: net.java.games.input.AWTKeyboard.awt_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void processEvent(java.awt.event.KeyEvent arg0) {
        // Байткод инструкций: 58
        // Числовые константы: 1000000
        // Вызовы методов: net.java.games.input.AWTKeyMap.map, net.java.games.input.AWTKeyboard.getComponent, java.awt.event.KeyEvent.getWhen, java.awt.event.KeyEvent.getID, net.java.games.input.AWTKeyboard.addEvent и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void addEvent(net.java.games.input.AWTKeyboard$Key arg0, float arg1, long arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: net.java.games.input.AWTKeyboard$Key.setValue, net.java.games.input.Event.set
        // Доступ к полям: net.java.games.input.AWTKeyboard.processed_events_index, net.java.games.input.AWTKeyboard.processed_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final synchronized boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: net.java.games.input.Event.set
        // Доступ к полям: net.java.games.input.AWTKeyboard.processed_events_index, net.java.games.input.AWTKeyboard.processed_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
