package baritone.api.command.registry;

// Декомпилировано с демаппингом из: baritone/api/command/registry/Registry.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class Registry {

    // ========== ПОЛЯ ==========
    public final java.util.Collection entries;
    private final java.util.Set registered;
    private final java.util.Deque _entries;

    // ========== МЕТОДЫ ==========

    public void unregister(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: baritone.api.command.registry.Registry.registered, java.util.Deque.remove, java.util.Set.remove
        // Доступ к полям: baritone.api.command.registry.Registry._entries, baritone.api.command.registry.Registry.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean register(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.api.command.registry.Registry.registered, java.util.Deque.addFirst, java.util.Set.add
        // Доступ к полям: baritone.api.command.registry.Registry._entries, baritone.api.command.registry.Registry.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Deque.iterator
        // Доступ к полям: baritone.api.command.registry.Registry._entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Registry() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedList.<init>, java.util.HashSet.<init>, java.util.Collections.unmodifiableCollection
        // Доступ к полям: baritone.api.command.registry.Registry._entries, baritone.api.command.registry.Registry.registered, baritone.api.command.registry.Registry.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean registered(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: baritone.api.command.registry.Registry.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.stream.Stream stream() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Deque.stream
        // Доступ к полям: baritone.api.command.registry.Registry._entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator descendingIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Deque.descendingIterator
        // Доступ к полям: baritone.api.command.registry.Registry._entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream descendingStream() {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.command.registry.Registry.descendingIterator, java.util.Deque.size, java.util.Spliterators.spliterator, java.util.stream.StreamSupport.stream
        // Доступ к полям: baritone.api.command.registry.Registry._entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
