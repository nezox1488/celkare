package io.netty.channel.group;

// Декомпилировано с демаппингом из: io/netty/channel/group/ChannelMatchers.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ChannelMatchers {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.group.ChannelMatcher ALL_MATCHER;
    private static final io.netty.channel.group.ChannelMatcher SERVER_CHANNEL_MATCHER;
    private static final io.netty.channel.group.ChannelMatcher NON_SERVER_CHANNEL_MATCHER;

    // ========== МЕТОДЫ ==========

    private ChannelMatchers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.channel.group.ChannelMatcher all() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.group.ChannelMatchers.ALL_MATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher isNot(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.is, io.netty.channel.group.ChannelMatchers.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher method1(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.ChannelMatchers$InstanceMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher isInstanceOf(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.ChannelMatchers$ClassMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher isNotInstanceOf(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.isInstanceOf, io.netty.channel.group.ChannelMatchers.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher isServerChannel() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.group.ChannelMatchers.SERVER_CHANNEL_MATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher isNonServerChannel() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.group.ChannelMatchers.NON_SERVER_CHANNEL_MATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher invert(io.netty.channel.group.ChannelMatcher arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.ChannelMatchers$InvertMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.group.ChannelMatcher compose(io.netty.channel.group.ChannelMatcher[] arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "matchers must at least contain..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.channel.group.ChannelMatchers$CompositeMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
