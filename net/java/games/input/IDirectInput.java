package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/IDirectInput.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class IDirectInput {

    // ========== ПОЛЯ ==========
    private final java.util.List devices;
    private final long idirectinput_address;
    private final net.java.games.input.DummyWindow window;

    // ========== МЕТОДЫ ==========

    public IDirectInput(net.java.games.input.DummyWindow arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, net.java.games.input.IDirectInput.createIDirectInput, net.java.games.input.IDirectInput.enumDevices, net.java.games.input.IDirectInput.releaseDevices
        // Доступ к полям: net.java.games.input.IDirectInput.devices, net.java.games.input.IDirectInput.window, net.java.games.input.IDirectInput.idirectinput_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native long createIDirectInput() throws java.io.IOException;

    public final java.util.List getDevices() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.IDirectInput.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void enumDevices() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.IDirectInput.nEnumDevices
        // Доступ к полям: net.java.games.input.IDirectInput.idirectinput_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final native void nEnumDevices(long arg0) throws java.io.IOException;

    private final void addDevice(long arg0, byte[] arg1, byte[] arg2, int arg3, int arg4, java.lang.String arg5, java.lang.String arg6) throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Failed to initialize device ", " because of: "
        // Вызовы методов: net.java.games.input.IDirectInputDevice.<init>, java.util.List.add, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInput.window, net.java.games.input.IDirectInput.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void releaseDevices() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.size, java.util.List.get, net.java.games.input.IDirectInputDevice.release
        // Доступ к полям: net.java.games.input.IDirectInput.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void release() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.IDirectInput.nRelease
        // Доступ к полям: net.java.games.input.IDirectInput.idirectinput_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nRelease(long arg0);

}
