package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DataQueue.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class DataQueue {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] elements;
    private int position;
    private int limit;
    static final boolean $assertionsDisabled;
    static java.lang.Class class$net$java$games$input$DataQueue;

    // ========== МЕТОДЫ ==========

    public DataQueue(int arg0, java.lang.Class arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, java.lang.Class.newInstance, java.lang.RuntimeException.<init>, net.java.games.input.DataQueue.clear
        // Доступ к полям: net.java.games.input.DataQueue.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void clear() {
        // Байткод инструкций: 9
        // Доступ к полям: net.java.games.input.DataQueue.position, net.java.games.input.DataQueue.elements, net.java.games.input.DataQueue.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int position() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DataQueue.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int limit() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DataQueue.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.Object get(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: net.java.games.input.DataQueue.$assertionsDisabled, net.java.games.input.DataQueue.limit, net.java.games.input.DataQueue.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object get() {
        // Байткод инструкций: 16
        // Вызовы методов: net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.get
        // Доступ к полям: net.java.games.input.DataQueue.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void compact() {
        // Байткод инструкций: 29
        // Вызовы методов: net.java.games.input.DataQueue.hasRemaining, net.java.games.input.DataQueue.swap
        // Доступ к полям: net.java.games.input.DataQueue.position, net.java.games.input.DataQueue.elements, net.java.games.input.DataQueue.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void swap(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Доступ к полям: net.java.games.input.DataQueue.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void flip() {
        // Байткод инструкций: 8
        // Доступ к полям: net.java.games.input.DataQueue.position, net.java.games.input.DataQueue.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean hasRemaining() {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.DataQueue.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int remaining() {
        // Байткод инструкций: 6
        // Доступ к полям: net.java.games.input.DataQueue.limit, net.java.games.input.DataQueue.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void position(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.DataQueue.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object[] getElements() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DataQueue.elements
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
