package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxDeviceThread.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxDeviceThread extends java.lang.Thread {

    // ========== ПОЛЯ ==========
    private final java.util.List tasks;

    // ========== МЕТОДЫ ==========

    public LinuxDeviceThread() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Thread.<init>, java.util.ArrayList.<init>, net.java.games.input.LinuxDeviceThread.setDaemon, net.java.games.input.LinuxDeviceThread.start
        // Доступ к полям: net.java.games.input.LinuxDeviceThread.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void run() {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.List.isEmpty, java.util.List.remove, net.java.games.input.LinuxDeviceTask.doExecute, java.lang.Object.notify, java.lang.Object.wait
        // Доступ к полям: net.java.games.input.LinuxDeviceThread.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object execute(net.java.games.input.LinuxDeviceTask arg0) throws java.io.IOException {
        // Байткод инструкций: 79
        // Строковые константы: "Invalid task state: "
        // Вызовы методов: java.util.List.add, java.lang.Object.notify, net.java.games.input.LinuxDeviceTask.getState, java.lang.Object.wait, net.java.games.input.LinuxDeviceTask.getResult и другие...
        // Доступ к полям: net.java.games.input.LinuxDeviceThread.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
