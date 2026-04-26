package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocket08FrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder implements io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final byte OPCODE_CONT = 0;
    private static final byte OPCODE_TEXT = 1;
    private static final byte OPCODE_BINARY = 2;
    private static final byte OPCODE_CLOSE = 8;
    private static final byte OPCODE_PING = 9;
    private static final byte OPCODE_PONG = 10;
    private final long maxFramePayloadLength;
    private final boolean allowExtensions;
    private final boolean expectMaskedFrames;
    private final boolean allowMaskMismatch;
    private int fragmentedFramesCount;
    private boolean frameFinalFlag;
    private boolean frameMasked;
    private int frameRsv;
    private int frameOpcode;
    private long framePayloadLength;
    private byte[] maskingKey;
    private int framePayloadLen1;
    private boolean receivedClosingHandshake;
    private io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder$State state;

    // ========== МЕТОДЫ ==========

    public WebSocket08FrameDecoder(boolean arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocket08FrameDecoder(boolean arg0, boolean arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder$State.READING_FIRST, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.state, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.expectMaskedFrames, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.allowMaskMismatch, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.allowExtensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 613
        // Строковые константы: "Decoding WebSocket Frame opCod...", "RSV != 0 and no extension nego...", "received a frame that is not m..." и еще 14
        // Числовые константы: 126, 65536
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.actualReadableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder$State.ordinal, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.receivedClosingHandshake, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder$1.$SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.state, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.framePayloadLength, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.frameFinalFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unmask(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.order, java.lang.Integer.reverseBytes, io.netty.buffer.ByteBuf.getInt и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.maskingKey, java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void protocolViolation(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.CorruptedFrameException.<init>, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.protocolViolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void protocolViolation(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.CorruptedFrameException arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.handler.codec.http.websocketx.CloseWebSocketFrame.<init>, io.netty.channel.ChannelHandlerContext.writeAndFlush, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder$State.CORRUPT, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.state, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.receivedClosingHandshake, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int toFrameLength(long arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Length:"
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void checkCloseFrameBody(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 82
        // Строковые константы: "Invalid close frame body", "Invalid close frame getStatus ..."
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.protocolViolation, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readShort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
