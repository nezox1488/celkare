package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxJoystickDevice.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxJoystickDevice implements net.java.games.input.LinuxDevice {

    // ========== ПОЛЯ ==========
    public static final int JS_EVENT_BUTTON = 1;
    public static final int JS_EVENT_AXIS = 2;
    public static final int JS_EVENT_INIT = 128;
    public static final int AXIS_MAX_VALUE = 32767;
    private final long field193;
    private final java.lang.String name;
    private final net.java.games.input.LinuxJoystickEvent joystick_event;
    private final net.java.games.input.Event event;
    private final net.java.games.input.LinuxJoystickButton[] buttons;
    private final net.java.games.input.LinuxJoystickAxis[] axes;
    private final java.util.Map povXs;
    private final java.util.Map povYs;
    private final byte[] axisMap;
    private final char[] buttonMap;
    private net.java.games.input.EventQueue event_queue;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public LinuxJoystickDevice(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.LinuxJoystickEvent.<init>, net.java.games.input.Event.<init>, java.util.HashMap.<init>, net.java.games.input.LinuxJoystickDevice.nOpen и другие...
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.joystick_event, net.java.games.input.LinuxJoystickDevice.event, net.java.games.input.LinuxJoystickDevice.povXs, net.java.games.input.LinuxJoystickDevice.povYs, net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native long nOpen(java.lang.String arg0) throws java.io.IOException;

    public final synchronized void setBufferSize(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.EventQueue.<init>
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.event_queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void processEvent(net.java.games.input.LinuxJoystickEvent arg0) {
        // Байткод инструкций: 144
        // Числовые константы: 32767.0
        // Вызовы методов: net.java.games.input.LinuxJoystickEvent.getNumber, net.java.games.input.LinuxJoystickEvent.getType, net.java.games.input.LinuxJoystickDevice.getNumButtons, net.java.games.input.LinuxJoystickEvent.getValue, net.java.games.input.LinuxJoystickButton.setValue и другие...
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.buttons, net.java.games.input.LinuxJoystickDevice.event, net.java.games.input.LinuxJoystickDevice.axes, net.java.games.input.LinuxJoystickDevice.povXs, net.java.games.input.LinuxJoystickDevice.povYs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void registerAxis(int arg0, net.java.games.input.LinuxJoystickAxis arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.axes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void registerButton(int arg0, net.java.games.input.LinuxJoystickButton arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.buttons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void registerPOV(net.java.games.input.LinuxJoystickPOV arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: net.java.games.input.LinuxJoystickPOV.getYAxis, net.java.games.input.LinuxJoystickPOV.getXAxis, java.lang.Integer.<init>, java.util.Map.put и другие...
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.axes, net.java.games.input.LinuxJoystickDevice.povXs, net.java.games.input.LinuxJoystickDevice.povYs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized boolean getNextEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.EventQueue.getNextEvent
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.event_queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized void poll() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.checkClosed, net.java.games.input.LinuxJoystickDevice.getNextDeviceEvent, net.java.games.input.LinuxJoystickDevice.processEvent
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.joystick_event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final boolean getNextDeviceEvent(net.java.games.input.LinuxJoystickEvent arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nGetNextEvent
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final native boolean nGetNextEvent(long arg0, net.java.games.input.LinuxJoystickEvent arg1) throws java.io.IOException;

    public final int getNumAxes() {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.axes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getNumButtons() {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.buttons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final byte[] getAxisMap() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.axisMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final char[] getButtonMap() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.buttonMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final int getNumDeviceButtons() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nGetNumButtons
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nGetNumButtons(long arg0) throws java.io.IOException;

    private final int getNumDeviceAxes() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nGetNumAxes
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nGetNumAxes(long arg0) throws java.io.IOException;

    private final byte[] getDeviceAxisMap() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nGetAxisMap
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native byte[] nGetAxisMap(long arg0) throws java.io.IOException;

    private final char[] getDeviceButtonMap() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nGetButtonMap
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native char[] nGetButtonMap(long arg0) throws java.io.IOException;

    private final int getVersion() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nGetVersion
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nGetVersion(long arg0) throws java.io.IOException;

    public final java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.lang.String getDeviceName() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nGetName
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native java.lang.String nGetName(long arg0) throws java.io.IOException;

    public final synchronized void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.nClose
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.closed, net.java.games.input.LinuxJoystickDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nClose(long arg0) throws java.io.IOException;

    private final void checkClosed() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Device is closed"
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: net.java.games.input.LinuxJoystickDevice.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
