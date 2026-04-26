package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawDevice.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawDevice {

    // ========== ПОЛЯ ==========
    public static final int RI_MOUSE_LEFT_BUTTON_DOWN = 1;
    public static final int RI_MOUSE_LEFT_BUTTON_UP = 2;
    public static final int RI_MOUSE_RIGHT_BUTTON_DOWN = 4;
    public static final int RI_MOUSE_RIGHT_BUTTON_UP = 8;
    public static final int RI_MOUSE_MIDDLE_BUTTON_DOWN = 16;
    public static final int RI_MOUSE_MIDDLE_BUTTON_UP = 32;
    public static final int RI_MOUSE_BUTTON_1_DOWN = 1;
    public static final int RI_MOUSE_BUTTON_1_UP = 2;
    public static final int RI_MOUSE_BUTTON_2_DOWN = 4;
    public static final int RI_MOUSE_BUTTON_2_UP = 8;
    public static final int RI_MOUSE_BUTTON_3_DOWN = 16;
    public static final int RI_MOUSE_BUTTON_3_UP = 32;
    public static final int RI_MOUSE_BUTTON_4_DOWN = 64;
    public static final int RI_MOUSE_BUTTON_4_UP = 128;
    public static final int RI_MOUSE_BUTTON_5_DOWN = 256;
    public static final int RI_MOUSE_BUTTON_5_UP = 512;
    public static final int RI_MOUSE_WHEEL = 1024;
    public static final int MOUSE_MOVE_RELATIVE = 0;
    public static final int MOUSE_MOVE_ABSOLUTE = 1;
    public static final int MOUSE_VIRTUAL_DESKTOP = 2;
    public static final int MOUSE_ATTRIBUTES_CHANGED = 4;
    public static final int RIM_TYPEHID = 2;
    public static final int RIM_TYPEKEYBOARD = 1;
    public static final int RIM_TYPEMOUSE = 0;
    public static final int WM_KEYDOWN = 256;
    public static final int WM_KEYUP = 257;
    public static final int WM_SYSKEYDOWN = 260;
    public static final int WM_SYSKEYUP = 261;
    private final net.java.games.input.RawInputEventQueue queue;
    private final long handle;
    private final int type;
    private net.java.games.input.DataQueue keyboard_events;
    private net.java.games.input.DataQueue mouse_events;
    private net.java.games.input.DataQueue processed_keyboard_events;
    private net.java.games.input.DataQueue processed_mouse_events;
    private final boolean[] button_states;
    private int wheel;
    private int relative_x;
    private int relative_y;
    private int last_x;
    private int last_y;
    private int event_relative_x;
    private int event_relative_y;
    private int event_last_x;
    private int event_last_y;
    private final boolean[] key_states;
    static java.lang.Class class$net$java$games$input$RawKeyboardEvent;
    static java.lang.Class class$net$java$games$input$RawMouseEvent;

    // ========== МЕТОДЫ ==========

    public RawDevice(net.java.games.input.RawInputEventQueue arg0, long arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.RawDevice.setBufferSize
        // Доступ к полям: net.java.games.input.RawDevice.button_states, net.java.games.input.RawDevice.key_states, net.java.games.input.RawDevice.queue, net.java.games.input.RawDevice.handle, net.java.games.input.RawDevice.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void addMouseEvent(long arg0, int arg1, int arg2, int arg3, long arg4, long arg5, long arg6, long arg7) {
        // Байткод инструкций: 21
        // Вызовы методов: net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.get, net.java.games.input.RawMouseEvent.set
        // Доступ к полям: net.java.games.input.RawDevice.mouse_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void addKeyboardEvent(long arg0, int arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.get, net.java.games.input.RawKeyboardEvent.set
        // Доступ к полям: net.java.games.input.RawDevice.keyboard_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void pollMouse() {
        // Байткод инструкций: 47
        // Вызовы методов: net.java.games.input.DataQueue.flip, net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.get, net.java.games.input.RawDevice.processMouseEvent, net.java.games.input.RawMouseEvent.set
        // Доступ к полям: net.java.games.input.RawDevice.wheel, net.java.games.input.RawDevice.relative_y, net.java.games.input.RawDevice.relative_x, net.java.games.input.RawDevice.mouse_events, net.java.games.input.RawDevice.processed_mouse_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void pollKeyboard() {
        // Байткод инструкций: 38
        // Вызовы методов: net.java.games.input.DataQueue.flip, net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.get, net.java.games.input.RawDevice.processKeyboardEvent, net.java.games.input.RawKeyboardEvent.set
        // Доступ к полям: net.java.games.input.RawDevice.keyboard_events, net.java.games.input.RawDevice.processed_keyboard_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final boolean updateButtonState(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 34
        // Доступ к полям: net.java.games.input.RawDevice.button_states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean processKeyboardEvent(net.java.games.input.RawKeyboardEvent arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: net.java.games.input.RawKeyboardEvent.getMessage, net.java.games.input.RawKeyboardEvent.getVKey
        // Доступ к полям: net.java.games.input.RawDevice.key_states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isKeyDown(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: net.java.games.input.RawDevice.key_states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean processMouseEvent(net.java.games.input.RawMouseEvent arg0) {
        // Байткод инструкций: 164
        // Вызовы методов: net.java.games.input.RawMouseEvent.getButtonFlags, net.java.games.input.RawDevice.updateButtonState, net.java.games.input.RawMouseEvent.getFlags, net.java.games.input.RawMouseEvent.getLastX, net.java.games.input.RawMouseEvent.getLastY и другие...
        // Доступ к полям: net.java.games.input.RawDevice.last_x, net.java.games.input.RawDevice.last_y, net.java.games.input.RawDevice.relative_x, net.java.games.input.RawDevice.relative_y, net.java.games.input.RawDevice.wheel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getWheel() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawDevice.wheel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getEventRelativeX() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawDevice.event_relative_x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getEventRelativeY() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawDevice.event_relative_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getRelativeX() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawDevice.relative_x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getRelativeY() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawDevice.relative_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final synchronized boolean getNextKeyboardEvent(net.java.games.input.RawKeyboardEvent arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: net.java.games.input.DataQueue.flip, net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.compact, net.java.games.input.DataQueue.get, net.java.games.input.RawKeyboardEvent.set
        // Доступ к полям: net.java.games.input.RawDevice.processed_keyboard_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized boolean getNextMouseEvent(net.java.games.input.RawMouseEvent arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: net.java.games.input.DataQueue.flip, net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.compact, net.java.games.input.DataQueue.get, net.java.games.input.RawMouseEvent.getFlags и другие...
        // Доступ к полям: net.java.games.input.RawDevice.processed_mouse_events, net.java.games.input.RawDevice.event_last_x, net.java.games.input.RawDevice.event_relative_x, net.java.games.input.RawDevice.event_last_y, net.java.games.input.RawDevice.event_relative_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean getButtonState(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: net.java.games.input.RawDevice.button_states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setBufferSize(int arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "net.java.games.input.RawKeyboa...", "net.java.games.input.RawMouseE...", "net.java.games.input.RawKeyboa..." и еще 1
        // Вызовы методов: net.java.games.input.RawDevice.class$, net.java.games.input.DataQueue.<init> и другие...
        // Доступ к полям: net.java.games.input.RawDevice.class$net$java$games$input$RawKeyboardEvent, net.java.games.input.RawDevice.keyboard_events, net.java.games.input.RawDevice.class$net$java$games$input$RawMouseEvent, net.java.games.input.RawDevice.mouse_events, net.java.games.input.RawDevice.processed_keyboard_events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawDevice.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long getHandle() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawDevice.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final java.lang.String getName() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.RawDevice.nGetName
        // Доступ к полям: net.java.games.input.RawDevice.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native java.lang.String nGetName(long arg0) throws java.io.IOException;

    public final net.java.games.input.RawDeviceInfo getInfo() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.RawDevice.nGetInfo
        // Доступ к полям: net.java.games.input.RawDevice.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native net.java.games.input.RawDeviceInfo nGetInfo(net.java.games.input.RawDevice arg0, long arg1) throws java.io.IOException;

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
