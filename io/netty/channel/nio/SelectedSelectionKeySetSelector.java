package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/SelectedSelectionKeySetSelector.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SelectedSelectionKeySetSelector extends java.nio.channels.Selector {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.nio.SelectedSelectionKeySet selectionKeys;
    private final java.nio.channels.Selector delegate;

    // ========== МЕТОДЫ ==========

    SelectedSelectionKeySetSelector(java.nio.channels.Selector arg0, io.netty.channel.nio.SelectedSelectionKeySet arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.channels.Selector.<init>
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate, io.netty.channel.nio.SelectedSelectionKeySetSelector.selectionKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.Selector.isOpen
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.nio.channels.spi.SelectorProvider provider() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.Selector.provider
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keys() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.Selector.keys
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set selectedKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.Selector.selectedKeys
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int selectNow() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.nio.SelectedSelectionKeySet.reset, java.nio.channels.Selector.selectNow
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.selectionKeys, io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int select(long arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.nio.SelectedSelectionKeySet.reset, java.nio.channels.Selector.select
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.selectionKeys, io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int select() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.nio.SelectedSelectionKeySet.reset, java.nio.channels.Selector.select
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.selectionKeys, io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.channels.Selector wakeup() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.Selector.wakeup
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.Selector.close
        // Доступ к полям: io.netty.channel.nio.SelectedSelectionKeySetSelector.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
