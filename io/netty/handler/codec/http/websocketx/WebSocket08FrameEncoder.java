package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocket08FrameEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocket08FrameEncoder extends io.netty.handler.codec.MessageToMessageEncoder implements io.netty.handler.codec.http.websocketx.WebSocketFrameEncoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final byte OPCODE_CONT = 0;
    private static final byte OPCODE_TEXT = 1;
    private static final byte OPCODE_BINARY = 2;
    private static final byte OPCODE_CLOSE = 8;
    private static final byte OPCODE_PING = 9;
    private static final byte OPCODE_PONG = 10;
    private static final int GATHERING_WRITE_THRESHOLD = 1024;
    private final boolean maskPayload;

    // ========== МЕТОДЫ ==========

    public WebSocket08FrameEncoder(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket08FrameEncoder.maskPayload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 452
        // Строковые константы: "Cannot encode frame of type: ", "Encoding WebSocket Frame opCod...", " length=" и еще 1
        // Числовые константы: 65535, 2.147483647E9
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.content, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocket08FrameEncoder.logger, io.netty.handler.codec.http.websocketx.WebSocket08FrameEncoder.maskPayload, java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket08FrameEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
