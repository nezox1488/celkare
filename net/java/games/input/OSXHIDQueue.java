package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXHIDQueue.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class OSXHIDQueue {

    // ========== ПОЛЯ ==========
    private final java.util.Map map;
    private final long queue_address;
    private boolean released;

    // ========== МЕТОДЫ ==========

    public OSXHIDQueue(long arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, net.java.games.input.OSXHIDQueue.createQueue, net.java.games.input.OSXHIDQueue.release
        // Доступ к полям: net.java.games.input.OSXHIDQueue.map, net.java.games.input.OSXHIDQueue.queue_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void setQueueDepth(int arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.OSXHIDQueue.checkReleased, net.java.games.input.OSXHIDQueue.stop, net.java.games.input.OSXHIDQueue.close, net.java.games.input.OSXHIDQueue.createQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void createQueue(int arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: net.java.games.input.OSXHIDQueue.open, net.java.games.input.OSXHIDQueue.start, net.java.games.input.OSXHIDQueue.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.OSXComponent mapEvent(net.java.games.input.OSXEvent arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.OSXEvent.getCookie, java.lang.Long.<init>, java.util.Map.get
        // Доступ к полям: net.java.games.input.OSXHIDQueue.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void open(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.OSXHIDQueue.nOpen
        // Доступ к полям: net.java.games.input.OSXHIDQueue.queue_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nOpen(long arg0, int arg1) throws java.io.IOException;

    private final void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDQueue.nClose
        // Доступ к полям: net.java.games.input.OSXHIDQueue.queue_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nClose(long arg0) throws java.io.IOException;

    private final void start() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDQueue.nStart
        // Доступ к полям: net.java.games.input.OSXHIDQueue.queue_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nStart(long arg0) throws java.io.IOException;

    private final void stop() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDQueue.nStop
        // Доступ к полям: net.java.games.input.OSXHIDQueue.queue_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nStop(long arg0) throws java.io.IOException;

    public final synchronized void release() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: net.java.games.input.OSXHIDQueue.stop, net.java.games.input.OSXHIDQueue.close, net.java.games.input.OSXHIDQueue.nReleaseQueue
        // Доступ к полям: net.java.games.input.OSXHIDQueue.released, net.java.games.input.OSXHIDQueue.queue_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nReleaseQueue(long arg0) throws java.io.IOException;

    public final void addElement(net.java.games.input.OSXHIDElement arg0, net.java.games.input.OSXComponent arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: net.java.games.input.OSXHIDElement.getCookie, net.java.games.input.OSXHIDQueue.nAddElement, java.lang.Long.<init>, java.util.Map.put
        // Доступ к полям: net.java.games.input.OSXHIDQueue.queue_address, net.java.games.input.OSXHIDQueue.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nAddElement(long arg0, long arg1) throws java.io.IOException;

    public final void removeElement(net.java.games.input.OSXHIDElement arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.OSXHIDElement.getCookie, net.java.games.input.OSXHIDQueue.nRemoveElement, java.lang.Long.<init>, java.util.Map.remove
        // Доступ к полям: net.java.games.input.OSXHIDQueue.queue_address, net.java.games.input.OSXHIDQueue.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nRemoveElement(long arg0, long arg1) throws java.io.IOException;

    public final synchronized boolean getNextEvent(net.java.games.input.OSXEvent arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.OSXHIDQueue.checkReleased, net.java.games.input.OSXHIDQueue.nGetNextEvent
        // Доступ к полям: net.java.games.input.OSXHIDQueue.queue_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final native boolean nGetNextEvent(long arg0, net.java.games.input.OSXEvent arg1) throws java.io.IOException;

    private final void checkReleased() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Queue is released"
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: net.java.games.input.OSXHIDQueue.released
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
