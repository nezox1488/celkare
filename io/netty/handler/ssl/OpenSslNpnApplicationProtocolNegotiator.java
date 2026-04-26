package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslNpnApplicationProtocolNegotiator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class OpenSslNpnApplicationProtocolNegotiator implements io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator {

    // ========== ПОЛЯ ==========
    private final java.util.List protocols;

    // ========== МЕТОДЫ ==========

    public OpenSslNpnApplicationProtocolNegotiator(java.lang.Iterable arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "protocols"
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.ssl.ApplicationProtocolUtil.toList, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.OpenSslNpnApplicationProtocolNegotiator.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslNpnApplicationProtocolNegotiator(java.lang.String[] arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "protocols"
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.ssl.ApplicationProtocolUtil.toList, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.OpenSslNpnApplicationProtocolNegotiator.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$Protocol protocol() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig$Protocol.NPN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List protocols() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.OpenSslNpnApplicationProtocolNegotiator.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior selectorFailureBehavior() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedListenerFailureBehavior() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
