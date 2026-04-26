package io.netty.channel.group;

// Декомпилировано с демаппингом из: io/netty/channel/group/ChannelGroupException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChannelGroupException extends io.netty.channel.ChannelException implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4093064295562629453;
    private final java.util.Collection failed;

    // ========== МЕТОДЫ ==========

    public ChannelGroupException(java.util.Collection arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "causes", "causes must be non empty"
        // Вызовы методов: io.netty.channel.ChannelException.<init>, java.lang.NullPointerException.<init>, java.util.Collection.isEmpty, java.lang.IllegalArgumentException.<init>, java.util.Collections.unmodifiableCollection
        // Доступ к полям: io.netty.channel.group.ChannelGroupException.failed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collection.iterator
        // Доступ к полям: io.netty.channel.group.ChannelGroupException.failed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
