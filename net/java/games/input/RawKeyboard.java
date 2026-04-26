package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawKeyboard.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawKeyboard extends net.java.games.input.Keyboard {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.RawKeyboardEvent raw_event;
    private final net.java.games.input.RawDevice device;
    static java.lang.Class class$net$java$games$input$RawIdentifierMap;

    // ========== МЕТОДЫ ==========

    protected RawKeyboard(java.lang.String arg0, net.java.games.input.RawDevice arg1, net.java.games.input.Controller[] arg2, net.java.games.input.Rumbler[] arg3) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: net.java.games.input.RawKeyboard.createKeyboardComponents, net.java.games.input.Keyboard.<init>, net.java.games.input.RawKeyboardEvent.<init>
        // Доступ к полям: net.java.games.input.RawKeyboard.raw_event, net.java.games.input.RawKeyboard.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final net.java.games.input.Component[] createKeyboardComponents(net.java.games.input.RawDevice arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "net.java.games.input.RawIdenti..."
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.RawKeyboard.class$, java.lang.Class.getFields, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isStatic и другие...
        // Доступ к полям: net.java.games.input.RawKeyboard.class$net$java$games$input$RawIdentifierMap, java.lang.Integer.TYPE, net.java.games.input.Component$Identifier$Key.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final synchronized boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 64
        // Вызовы методов: net.java.games.input.RawDevice.getNextKeyboardEvent, net.java.games.input.RawKeyboardEvent.getVKey, net.java.games.input.RawIdentifierMap.mapVKey, net.java.games.input.RawKeyboard.getComponent, net.java.games.input.RawKeyboardEvent.getMessage и другие...
        // Доступ к полям: net.java.games.input.RawKeyboard.device, net.java.games.input.RawKeyboard.raw_event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.RawDevice.pollKeyboard
        // Доступ к полям: net.java.games.input.RawKeyboard.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.RawDevice.setBufferSize
        // Доступ к полям: net.java.games.input.RawKeyboard.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
