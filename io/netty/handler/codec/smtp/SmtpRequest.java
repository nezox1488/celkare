package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/SmtpRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SmtpRequest {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.smtp.SmtpCommand command();

    public abstract java.util.List parameters();

}
