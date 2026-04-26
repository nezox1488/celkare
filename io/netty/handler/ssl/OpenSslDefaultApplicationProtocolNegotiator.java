package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslDefaultApplicationProtocolNegotiator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class OpenSslDefaultApplicationProtocolNegotiator implements io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.ApplicationProtocolConfig config;

    // ========== МЕТОДЫ ==========

    public OpenSslDefaultApplicationProtocolNegotiator(io.netty.handler.ssl.ApplicationProtocolConfig arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "config"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.OpenSslDefaultApplicationProtocolNegotiator.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List protocols() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig.supportedProtocols
        // Доступ к полям: io.netty.handler.ssl.OpenSslDefaultApplicationProtocolNegotiator.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$Protocol protocol() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig.protocol
        // Доступ к полям: io.netty.handler.ssl.OpenSslDefaultApplicationProtocolNegotiator.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior selectorFailureBehavior() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig.selectorFailureBehavior
        // Доступ к полям: io.netty.handler.ssl.OpenSslDefaultApplicationProtocolNegotiator.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedListenerFailureBehavior() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig.selectedListenerFailureBehavior
        // Доступ к полям: io.netty.handler.ssl.OpenSslDefaultApplicationProtocolNegotiator.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
