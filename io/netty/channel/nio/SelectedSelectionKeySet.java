package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/SelectedSelectionKeySet.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SelectedSelectionKeySet extends java.util.AbstractSet {

    // ========== ПОЛЯ ==========
    java.nio.channels.SelectionKey[] keys;
    int size;

    // ========== МЕТОДЫ ==========

    SelectedSelectionKeySet() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.AbstractSet.<init>
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySet.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.nio.channels.SelectionKey arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.nio.SelectedSelectionKeySet.increaseCapacity
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySet.keys, io.netty.channel.nio.SelectedSelectionKeySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void reset() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.SelectedSelectionKeySet.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySet.keys, io.netty.channel.nio.SelectedSelectionKeySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void increaseCapacity() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySet.keys, io.netty.channel.nio.SelectedSelectionKeySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.nio.SelectedSelectionKeySet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
