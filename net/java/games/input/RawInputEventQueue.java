package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawInputEventQueue.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawInputEventQueue {

    // ========== ПОЛЯ ==========
    private final java.lang.Object monitor;
    private java.util.List devices;

    // ========== МЕТОДЫ ==========

    RawInputEventQueue() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: net.java.games.input.RawInputEventQueue.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void start(java.util.List arg0) throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: net.java.games.input.RawInputEventQueue$QueueThread.<init>, net.java.games.input.RawInputEventQueue$QueueThread.start, net.java.games.input.RawInputEventQueue$QueueThread.isInitialized, java.lang.Object.wait, net.java.games.input.RawInputEventQueue$QueueThread.getException
        // Доступ к полям: net.java.games.input.RawInputEventQueue.devices, net.java.games.input.RawInputEventQueue.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final net.java.games.input.RawDevice lookupDevice(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.size, java.util.List.get, net.java.games.input.RawDevice.getHandle
        // Доступ к полям: net.java.games.input.RawInputEventQueue.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void addMouseEvent(long arg0, long arg1, int arg2, int arg3, int arg4, long arg5, long arg6, long arg7, long arg8) {
        // Байткод инструкций: 19
        // Вызовы методов: net.java.games.input.RawInputEventQueue.lookupDevice, net.java.games.input.RawDevice.addMouseEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void addKeyboardEvent(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5, long arg6) {
        // Байткод инструкций: 17
        // Вызовы методов: net.java.games.input.RawInputEventQueue.lookupDevice, net.java.games.input.RawDevice.addKeyboardEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void poll(net.java.games.input.DummyWindow arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.DummyWindow.getHwnd, net.java.games.input.RawInputEventQueue.nPoll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final native void nPoll(long arg0) throws java.io.IOException;

    private static final void registerDevices(net.java.games.input.DummyWindow arg0, net.java.games.input.RawDeviceInfo[] arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: net.java.games.input.DummyWindow.getHwnd, net.java.games.input.RawInputEventQueue.nRegisterDevices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nRegisterDevices(int arg0, long arg1, net.java.games.input.RawDeviceInfo[] arg2) throws java.io.IOException;

    static java.lang.Object access$000(net.java.games.input.RawInputEventQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawInputEventQueue.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List access$100(net.java.games.input.RawInputEventQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawInputEventQueue.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$200(net.java.games.input.DummyWindow arg0, net.java.games.input.RawDeviceInfo[] arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.RawInputEventQueue.registerDevices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(net.java.games.input.RawInputEventQueue arg0, net.java.games.input.DummyWindow arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.RawInputEventQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
