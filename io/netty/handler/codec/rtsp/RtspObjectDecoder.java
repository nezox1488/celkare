package io.netty.handler.codec.rtsp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/rtsp/RtspObjectDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class RtspObjectDecoder extends io.netty.handler.codec.http.HttpObjectDecoder {

    // ========== МЕТОДЫ ==========

    protected RtspObjectDecoder() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.rtsp.RtspObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected RtspObjectDecoder(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected RtspObjectDecoder(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.isContentAlwaysEmpty, io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.rtsp.RtspHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
