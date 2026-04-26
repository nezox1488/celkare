package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/ControllerEnvironment.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public abstract class ControllerEnvironment {

    // ========== ПОЛЯ ==========
    private static net.java.games.input.ControllerEnvironment defaultEnvironment;
    protected final java.util.ArrayList controllerListeners;
    static java.lang.Class class$net$java$games$input$ControllerEnvironment;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static void logln(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "\n"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, net.java.games.input.ControllerEnvironment.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void log(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "net.java.games.input.Controlle..."
        // Вызовы методов: net.java.games.input.ControllerEnvironment.class$, java.lang.Class.getName, java.util.logging.Logger.getLogger, java.util.logging.Logger.info
        // Доступ к полям: net.java.games.input.ControllerEnvironment.class$net$java$games$input$ControllerEnvironment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ControllerEnvironment() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: net.java.games.input.ControllerEnvironment.controllerListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract net.java.games.input.Controller[] getControllers();

    public void addControllerListener(net.java.games.input.ControllerListener arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.ArrayList.add
        // Доступ к полям: net.java.games.input.ControllerEnvironment.$assertionsDisabled, net.java.games.input.ControllerEnvironment.controllerListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean isSupported();

    public void removeControllerListener(net.java.games.input.ControllerListener arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.ArrayList.remove
        // Доступ к полям: net.java.games.input.ControllerEnvironment.$assertionsDisabled, net.java.games.input.ControllerEnvironment.controllerListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fireControllerAdded(net.java.games.input.Controller arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: net.java.games.input.ControllerEvent.<init>, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, net.java.games.input.ControllerListener.controllerAdded
        // Доступ к полям: net.java.games.input.ControllerEnvironment.controllerListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fireControllerRemoved(net.java.games.input.Controller arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: net.java.games.input.ControllerEvent.<init>, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, net.java.games.input.ControllerListener.controllerRemoved
        // Доступ к полям: net.java.games.input.ControllerEnvironment.controllerListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static net.java.games.input.ControllerEnvironment getDefaultEnvironment() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.ControllerEnvironment.defaultEnvironment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
