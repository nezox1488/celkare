package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/DeflateEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class DeflateEncoder extends io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder {

    // ========== ПОЛЯ ==========
    private final int compressionLevel;
    private final int windowSize;
    private final boolean noContext;
    private io.netty.channel.embedded.EmbeddedChannel encoder;

    // ========== МЕТОДЫ ==========

    public DeflateEncoder(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.compressionLevel, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.windowSize, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.noContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int rsv(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0);

    protected abstract boolean removeFrameTail(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0);

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 168
        // Строковые константы: "cannot read compressed buffer", "unexpected frame type: "
        // Вызовы методов: io.netty.handler.codec.compression.ZlibCodecFactory.newZlibEncoder, io.netty.channel.embedded.EmbeddedChannel.<init>, io.netty.handler.codec.http.websocketx.WebSocketFrame.content, io.netty.buffer.ByteBuf.retain, io.netty.channel.embedded.EmbeddedChannel.writeOutbound и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.encoder, io.netty.handler.codec.compression.ZlibWrapper.NONE, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.compressionLevel, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.windowSize, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.noContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.cleanup, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder.handlerRemoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanup() {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finish, io.netty.channel.embedded.EmbeddedChannel.readOutbound, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
