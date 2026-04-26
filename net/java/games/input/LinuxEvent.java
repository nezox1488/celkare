package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxEvent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxEvent {

    // ========== ПОЛЯ ==========
    private long nanos;
    private final net.java.games.input.LinuxAxisDescriptor descriptor;
    private int value;

    // ========== МЕТОДЫ ==========

    LinuxEvent() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.LinuxAxisDescriptor.<init>
        // Доступ к полям: net.java.games.input.LinuxEvent.descriptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(long arg0, long arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 18
        // Числовые константы: 1000000, 1000
        // Вызовы методов: net.java.games.input.LinuxAxisDescriptor.set
        // Доступ к полям: net.java.games.input.LinuxEvent.nanos, net.java.games.input.LinuxEvent.descriptor, net.java.games.input.LinuxEvent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEvent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final net.java.games.input.LinuxAxisDescriptor getDescriptor() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEvent.descriptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final long getNanos() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEvent.nanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
