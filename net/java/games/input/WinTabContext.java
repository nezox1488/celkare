package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/WinTabContext.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class WinTabContext {

    // ========== ПОЛЯ ==========
    private net.java.games.input.DummyWindow window;
    private long hCTX;
    private net.java.games.input.Controller[] controllers;

    // ========== МЕТОДЫ ==========

    public WinTabContext(net.java.games.input.DummyWindow arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: net.java.games.input.WinTabContext.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 14
        // Строковые константы: "Context must be open before ge..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: net.java.games.input.WinTabContext.hCTX, net.java.games.input.WinTabContext.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void open() {
        // Байткод инструкций: 41
        // Вызовы методов: net.java.games.input.DummyWindow.getHwnd, net.java.games.input.WinTabContext.nOpen, java.util.ArrayList.<init>, net.java.games.input.WinTabContext.nGetNumberOfSupportedDevices, net.java.games.input.WinTabDevice.createDevice
        // Доступ к полям: net.java.games.input.WinTabContext.window, net.java.games.input.WinTabContext.hCTX, net.java.games.input.WinTabContext.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void close() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.WinTabContext.nClose
        // Доступ к полям: net.java.games.input.WinTabContext.hCTX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void processEvents() {
        // Байткод инструкций: 25
        // Вызовы методов: net.java.games.input.WinTabContext.nGetPackets, net.java.games.input.WinTabContext.getControllers, net.java.games.input.WinTabDevice.processPacket
        // Доступ к полям: net.java.games.input.WinTabContext.hCTX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nGetNumberOfSupportedDevices();

    private static final native long nOpen(long arg0);

    private static final native void nClose(long arg0);

    private static final native net.java.games.input.WinTabPacket[] nGetPackets(long arg0);

}
