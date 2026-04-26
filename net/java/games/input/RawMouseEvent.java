package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawMouseEvent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawMouseEvent {

    // ========== ПОЛЯ ==========
    private static final int WHEEL_SCALE = 120;
    private long millis;
    private int flags;
    private int button_flags;
    private int button_data;
    private long raw_buttons;
    private long last_x;
    private long last_y;
    private long extra_information;

    // ========== МЕТОДЫ ==========

    RawMouseEvent() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(long arg0, int arg1, int arg2, int arg3, long arg4, long arg5, long arg6, long arg7) {
        // Байткод инструкций: 25
        // Доступ к полям: net.java.games.input.RawMouseEvent.millis, net.java.games.input.RawMouseEvent.flags, net.java.games.input.RawMouseEvent.button_flags, net.java.games.input.RawMouseEvent.button_data, net.java.games.input.RawMouseEvent.raw_buttons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(net.java.games.input.RawMouseEvent arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: net.java.games.input.RawMouseEvent.set
        // Доступ к полям: net.java.games.input.RawMouseEvent.millis, net.java.games.input.RawMouseEvent.flags, net.java.games.input.RawMouseEvent.button_flags, net.java.games.input.RawMouseEvent.button_data, net.java.games.input.RawMouseEvent.raw_buttons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getWheelDelta() {
        // Байткод инструкций: 5
        // Доступ к полям: net.java.games.input.RawMouseEvent.button_data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int getButtonData() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawMouseEvent.button_data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawMouseEvent.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getButtonFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawMouseEvent.button_flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getLastX() {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.RawMouseEvent.last_x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getLastY() {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.RawMouseEvent.last_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long getRawButtons() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawMouseEvent.raw_buttons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long getNanos() {
        // Байткод инструкций: 5
        // Числовые константы: 1000000
        // Доступ к полям: net.java.games.input.RawMouseEvent.millis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
