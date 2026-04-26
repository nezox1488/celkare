package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ApplicationProtocolConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ApplicationProtocolConfig {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.ssl.ApplicationProtocolConfig DISABLED;
    private final java.util.List supportedProtocols;
    private final io.netty.handler.ssl.ApplicationProtocolConfig$Protocol protocol;
    private final io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior selectorBehavior;
    private final io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedBehavior;

    // ========== МЕТОДЫ ==========

    public ApplicationProtocolConfig(io.netty.handler.ssl.ApplicationProtocolConfig$Protocol arg0, io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior arg1, io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior arg2, java.lang.Iterable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolUtil.toList, io.netty.handler.ssl.ApplicationProtocolConfig.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ApplicationProtocolConfig(io.netty.handler.ssl.ApplicationProtocolConfig$Protocol arg0, io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior arg1, io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolUtil.toList, io.netty.handler.ssl.ApplicationProtocolConfig.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ApplicationProtocolConfig(io.netty.handler.ssl.ApplicationProtocolConfig$Protocol arg0, io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior arg1, io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior arg2, java.util.List arg3) {
        // Байткод инструкций: 59
        // Строковые константы: "supportedProtocols", "protocol", "selectorBehavior" и еще 4
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collections.unmodifiableList, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig.supportedProtocols, io.netty.handler.ssl.ApplicationProtocolConfig.protocol, io.netty.handler.ssl.ApplicationProtocolConfig.selectorBehavior, io.netty.handler.ssl.ApplicationProtocolConfig.selectedBehavior, io.netty.handler.ssl.ApplicationProtocolConfig$Protocol.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ApplicationProtocolConfig() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyList
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig.supportedProtocols, io.netty.handler.ssl.ApplicationProtocolConfig$Protocol.NONE, io.netty.handler.ssl.ApplicationProtocolConfig.protocol, io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL, io.netty.handler.ssl.ApplicationProtocolConfig.selectorBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List supportedProtocols() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig.supportedProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$Protocol protocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior selectorFailureBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig.selectorBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedListenerFailureBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig.selectedBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
