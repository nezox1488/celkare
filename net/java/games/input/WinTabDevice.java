package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/WinTabDevice.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class WinTabDevice extends net.java.games.input.AbstractController {

    // ========== ПОЛЯ ==========
    private net.java.games.input.WinTabContext context;
    private java.util.List eventList;

    // ========== МЕТОДЫ ==========

    private WinTabDevice(net.java.games.input.WinTabContext arg0, int arg1, java.lang.String arg2, net.java.games.input.Component[] arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: net.java.games.input.AbstractController.<init>, java.util.ArrayList.<init>
        // Доступ к полям: net.java.games.input.WinTabDevice.eventList, net.java.games.input.WinTabDevice.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.size, java.util.List.remove, net.java.games.input.Event.set
        // Доступ к полям: net.java.games.input.WinTabDevice.eventList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: net.java.games.input.WinTabContext.processEvents, net.java.games.input.AbstractController.pollDevice
        // Доступ к полям: net.java.games.input.WinTabDevice.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.Controller$Type.TRACKPAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void processPacket(net.java.games.input.WinTabPacket arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: net.java.games.input.WinTabDevice.getComponents, net.java.games.input.WinTabComponent.processPacket, java.util.List.add
        // Доступ к полям: net.java.games.input.WinTabDevice.eventList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static net.java.games.input.WinTabDevice createDevice(net.java.games.input.WinTabContext arg0, int arg1) {
        // Байткод инструкций: 359
        // Строковые константы: "Device ", ", name: ", "ZAxis not supported" и еще 27
        // Вызовы методов: net.java.games.input.WinTabDevice.nGetName, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, net.java.games.input.WinTabEnvironmentPlugin.logln и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native java.lang.String nGetName(int arg0);

    private static final native int[] nGetAxisDetails(int arg0, int arg1);

    private static final native java.lang.String[] nGetCursorNames(int arg0);

    private static final native int nGetMaxButtonCount(int arg0);

}
