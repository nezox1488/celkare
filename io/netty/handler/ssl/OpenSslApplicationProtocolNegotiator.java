package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslApplicationProtocolNegotiator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface OpenSslApplicationProtocolNegotiator implements io.netty.handler.ssl.ApplicationProtocolNegotiator {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.ssl.ApplicationProtocolConfig$Protocol protocol();

    public abstract io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior selectorFailureBehavior();

    public abstract io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedListenerFailureBehavior();

}
