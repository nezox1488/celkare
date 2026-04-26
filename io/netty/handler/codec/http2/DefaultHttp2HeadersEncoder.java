package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2HeadersEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2HeadersEncoder implements io.netty.handler.codec.http2.Http2HeadersEncoder, io.netty.handler.codec.http2.Http2HeadersEncoder$Configuration {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.HpackEncoder hpackEncoder;
    private final io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector sensitivityDetector;
    private final io.netty.buffer.ByteBuf tableSizeChangeOutput;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2HeadersEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.NEVER_SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersEncoder(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.<init>, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersEncoder(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.<init>, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersEncoder(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.<init>, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHttp2HeadersEncoder(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0, io.netty.handler.codec.http2.HpackEncoder arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "sensitiveDetector", "hpackEncoder"
        // Вызовы методов: java.lang.Object.<init>, io.netty.buffer.Unpooled.buffer, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.tableSizeChangeOutput, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.sensitivityDetector, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.hpackEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encodeHeaders(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.buffer.ByteBuf arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 45
        // Строковые константы: "Failed encoding headers block:..."
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.clear, io.netty.handler.codec.http2.HpackEncoder.encodeHeaders, java.lang.Throwable.getMessage
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.tableSizeChangeOutput, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.hpackEncoder, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.sensitivityDetector, io.netty.handler.codec.http2.Http2Error.COMPRESSION_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void maxHeaderTableSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.setMaxHeaderTableSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.hpackEncoder, io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.tableSizeChangeOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long maxHeaderTableSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.getMaxHeaderTableSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.hpackEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void maxHeaderListSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.setMaxHeaderListSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.hpackEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long maxHeaderListSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.getMaxHeaderListSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.hpackEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.handler.codec.http2.Http2HeadersEncoder$Configuration configuration() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
