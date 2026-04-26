package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/LastSmtpContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface LastSmtpContent implements io.netty.handler.codec.smtp.SmtpContent {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.smtp.LastSmtpContent EMPTY_LAST_CONTENT;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.smtp.LastSmtpContent copy();

    public abstract io.netty.handler.codec.smtp.LastSmtpContent duplicate();

    public abstract io.netty.handler.codec.smtp.LastSmtpContent retainedDuplicate();

    public abstract io.netty.handler.codec.smtp.LastSmtpContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.smtp.LastSmtpContent retain();

    public abstract io.netty.handler.codec.smtp.LastSmtpContent retain(int arg0);

    public abstract io.netty.handler.codec.smtp.LastSmtpContent touch();

    public abstract io.netty.handler.codec.smtp.LastSmtpContent touch(java.lang.Object arg0);

}
