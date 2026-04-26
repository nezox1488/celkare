package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/EventQueue.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public final class EventQueue {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.Event[] queue;
    private int head;
    private int tail;

    // ========== МЕТОДЫ ==========

    public EventQueue(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.Event.<init>
        // Доступ к полям: net.java.games.input.EventQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final synchronized void add(net.java.games.input.Event arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: net.java.games.input.Event.set, net.java.games.input.EventQueue.increase
        // Доступ к полям: net.java.games.input.EventQueue.queue, net.java.games.input.EventQueue.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final synchronized boolean isFull() {
        // Байткод инструкций: 13
        // Вызовы методов: net.java.games.input.EventQueue.increase
        // Доступ к полям: net.java.games.input.EventQueue.tail, net.java.games.input.EventQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final int increase(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: net.java.games.input.EventQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final synchronized boolean getNextEvent(net.java.games.input.Event arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: net.java.games.input.Event.set, net.java.games.input.EventQueue.increase
        // Доступ к полям: net.java.games.input.EventQueue.head, net.java.games.input.EventQueue.tail, net.java.games.input.EventQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
