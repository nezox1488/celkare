package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/PerMessageDeflateDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class PerMessageDeflateDecoder extends io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder {

    // ========== ПОЛЯ ==========
    private boolean compressing;

    // ========== МЕТОДЫ ==========

    public PerMessageDeflateDecoder(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.rsv
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateDecoder.compressing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int newRsv(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.rsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean appendFrameTail(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.isFinalFragment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateDecoder.decode, io.netty.handler.codec.http.websocketx.WebSocketFrame.isFinalFragment
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateDecoder.compressing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
