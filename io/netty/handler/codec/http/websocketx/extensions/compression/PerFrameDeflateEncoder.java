package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/PerFrameDeflateEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class PerFrameDeflateEncoder extends io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder {

    // ========== МЕТОДЫ ==========

    public PerFrameDeflateEncoder(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.websocketx.WebSocketFrame.rsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int rsv(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.rsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean removeFrameTail(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
