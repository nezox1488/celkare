package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/AbstractSniHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractSniHandler extends io.netty.handler.codec.ByteToMessageDecoder implements io.netty.channel.ChannelOutboundHandler {

    // ========== ПОЛЯ ==========
    private static final int MAX_SSL_RECORDS = 4;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private boolean handshakeFailed;
    private boolean suppressRead;
    private boolean readPending;

    // ========== МЕТОДЫ ==========

    public AbstractSniHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 294
        // Строковые константы: "not an SSL/TLS record: ", "Unexpected client hello packet..."
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getUnsignedByte, io.netty.handler.ssl.SslUtils.getEncryptedPacketLength, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.AbstractSniHandler.suppressRead, io.netty.handler.ssl.AbstractSniHandler.handshakeFailed, io.netty.util.CharsetUtil.US_ASCII, java.util.Locale.US, io.netty.handler.ssl.AbstractSniHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void select(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.ssl.AbstractSniHandler.lookup, io.netty.util.concurrent.Future.isDone, io.netty.handler.ssl.AbstractSniHandler.fireSniCompletionEvent, io.netty.handler.ssl.AbstractSniHandler.onLookupComplete, io.netty.handler.ssl.AbstractSniHandler$1.<init>
        // Доступ к полям: io.netty.handler.ssl.AbstractSniHandler.suppressRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fireSniCompletionEvent(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1, io.netty.util.concurrent.Future arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.util.concurrent.Future.cause, io.netty.handler.ssl.SniCompletionEvent.<init>, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.util.concurrent.Future lookup(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1) throws java.lang.Exception;

    protected abstract void onLookupComplete(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1, io.netty.util.concurrent.Future arg2) throws java.lang.Exception;

    public void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.read
        // Доступ к полям: io.netty.handler.ssl.AbstractSniHandler.suppressRead, io.netty.handler.ssl.AbstractSniHandler.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deregister(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$002(io.netty.handler.ssl.AbstractSniHandler arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.AbstractSniHandler.suppressRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$100(io.netty.handler.ssl.AbstractSniHandler arg0, io.netty.channel.ChannelHandlerContext arg1, java.lang.String arg2, io.netty.util.concurrent.Future arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.AbstractSniHandler.fireSniCompletionEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$200(io.netty.handler.ssl.AbstractSniHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.AbstractSniHandler.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$202(io.netty.handler.ssl.AbstractSniHandler arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.AbstractSniHandler.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
