package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/PerMessageDeflateEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class PerMessageDeflateEncoder extends io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder {

    // ========== ПОЛЯ ==========
    private boolean compressing;

    // ========== МЕТОДЫ ==========

    public PerMessageDeflateEncoder(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.rsv
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateEncoder.compressing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int rsv(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.rsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean removeFrameTail(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.isFinalFragment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateEncoder.encode, io.netty.handler.codec.http.websocketx.WebSocketFrame.isFinalFragment
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateEncoder.compressing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
