package io.netty.handler.codec.rtsp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/rtsp/RtspEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RtspEncoder extends io.netty.handler.codec.http.HttpObjectEncoder {

    // ========== ПОЛЯ ==========
    private static final int CRLF_SHORT = 3338;

    // ========== МЕТОДЫ ==========

    public RtspEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectEncoder.acceptOutboundMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encodeInitialLine(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http.HttpMessage arg1) throws java.lang.Exception {
        // Байткод инструкций: 92
        // Строковые константы: "Unsupported type "
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.method, io.netty.handler.codec.http.HttpMethod.asciiName, io.netty.buffer.ByteBufUtil.copy, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.http.HttpRequest.uri и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
