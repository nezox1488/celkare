package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocket00FrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocket00FrameDecoder extends io.netty.handler.codec.ReplayingDecoder implements io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_MAX_FRAME_SIZE = 16384;
    private final long maxFrameSize;
    private boolean receivedClosingHandshake;

    // ========== МЕТОДЫ ==========

    public WebSocket00FrameDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocket00FrameDecoder(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.actualReadableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.decodeBinaryFrame, io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.decodeTextFrame
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.receivedClosingHandshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http.websocketx.WebSocketFrame decodeBinaryFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 70
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.TooLongFrameException.<init>, io.netty.handler.codec.http.websocketx.CloseWebSocketFrame.<init>, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufUtil.readBytes и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.maxFrameSize, io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.receivedClosingHandshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.websocketx.WebSocketFrame decodeTextFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 80
        // Строковые константы: "a text frame should not contai..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.actualReadableBytes, io.netty.buffer.ByteBuf.indexOf, io.netty.handler.codec.TooLongFrameException.<init>, io.netty.channel.ChannelHandlerContext.alloc и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
