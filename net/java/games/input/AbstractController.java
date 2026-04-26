package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/AbstractController.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public abstract class AbstractController implements net.java.games.input.Controller {

    // ========== ПОЛЯ ==========
    static final int EVENT_QUEUE_DEPTH = 32;
    private static final net.java.games.input.Event event;
    private final java.lang.String name;
    private final net.java.games.input.Component[] components;
    private final net.java.games.input.Controller[] children;
    private final net.java.games.input.Rumbler[] rumblers;
    private final java.util.Map id_to_components;
    private net.java.games.input.EventQueue event_queue;

    // ========== МЕТОДЫ ==========

    protected AbstractController(java.lang.String arg0, net.java.games.input.Component[] arg1, net.java.games.input.Controller[] arg2, net.java.games.input.Rumbler[] arg3) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, net.java.games.input.EventQueue.<init>, net.java.games.input.Component.getIdentifier, java.util.Map.put
        // Доступ к полям: net.java.games.input.AbstractController.id_to_components, net.java.games.input.AbstractController.event_queue, net.java.games.input.AbstractController.name, net.java.games.input.AbstractController.components, net.java.games.input.AbstractController.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractController.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Component[] getComponents() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractController.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Component getComponent(net.java.games.input.Component$Identifier arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: net.java.games.input.AbstractController.id_to_components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Rumbler[] getRumblers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractController.rumblers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public net.java.games.input.Controller$PortType getPortType() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.Controller$PortType.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPortNumber() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractController.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractController.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.Controller$Type.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setEventQueueSize(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Failed to create new event que...", ": "
        // Вызовы методов: net.java.games.input.AbstractController.setDeviceEventQueueSize, net.java.games.input.EventQueue.<init>, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.AbstractController.event_queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.EventQueue getEventQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractController.event_queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException;

    protected void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean poll() {
        // Байткод инструкций: 99
        // Строковые константы: "Failed to poll device: "
        // Вызовы методов: net.java.games.input.AbstractController.getComponents, net.java.games.input.AbstractController.pollDevice, net.java.games.input.AbstractComponent.isRelative, net.java.games.input.AbstractComponent.setPollData, net.java.games.input.AbstractComponent.resetHasPolled и другие...
        // Доступ к полям: net.java.games.input.AbstractController.event, net.java.games.input.AbstractController.event_queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
