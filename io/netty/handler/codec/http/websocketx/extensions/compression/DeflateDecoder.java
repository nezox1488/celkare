package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/DeflateDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class DeflateDecoder extends io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder {

    // ========== ПОЛЯ ==========
    static final byte[] FRAME_TAIL;
    private final boolean noContext;
    private io.netty.channel.embedded.EmbeddedChannel decoder;

    // ========== МЕТОДЫ ==========

    public DeflateDecoder(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.noContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean appendFrameTail(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0);

    protected abstract int newRsv(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0);

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 186
        // Строковые константы: "unexpected initial frame type:...", "cannot read uncompressed buffe...", "unexpected frame type: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.decoder, io.netty.handler.codec.compression.ZlibWrapper.NONE, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.FRAME_TAIL, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.noContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.cleanup, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder.handlerRemoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.cleanup, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder.channelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanup() {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finish, io.netty.channel.embedded.EmbeddedChannel.readOutbound, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
