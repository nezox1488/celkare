package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxDeviceTask.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

abstract class LinuxDeviceTask {

    // ========== ПОЛЯ ==========
    public static final int INPROGRESS = 1;
    public static final int COMPLETED = 2;
    public static final int FAILED = 3;
    private java.lang.Object result;
    private java.io.IOException exception;
    private int state;

    // ========== МЕТОДЫ ==========

    LinuxDeviceTask() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: net.java.games.input.LinuxDeviceTask.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void doExecute() {
        // Байткод инструкций: 20
        // Вызовы методов: net.java.games.input.LinuxDeviceTask.execute
        // Доступ к полям: net.java.games.input.LinuxDeviceTask.result, net.java.games.input.LinuxDeviceTask.state, net.java.games.input.LinuxDeviceTask.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.io.IOException getException() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxDeviceTask.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getResult() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxDeviceTask.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getState() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxDeviceTask.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract java.lang.Object execute() throws java.io.IOException;

}
