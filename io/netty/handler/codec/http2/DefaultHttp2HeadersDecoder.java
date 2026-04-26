package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2HeadersDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2HeadersDecoder implements io.netty.handler.codec.http2.Http2HeadersDecoder, io.netty.handler.codec.http2.Http2HeadersDecoder$Configuration {

    // ========== ПОЛЯ ==========
    private static final float HEADERS_COUNT_WEIGHT_NEW = 0.2;
    private static final float HEADERS_COUNT_WEIGHT_HISTORICAL = 0.8;
    private final io.netty.handler.codec.http2.HpackDecoder hpackDecoder;
    private final boolean validateHeaders;
    private float headerArraySizeAccumulator;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2HeadersDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersDecoder(boolean arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 8192
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersDecoder(boolean arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersDecoder(boolean arg0, long arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.<init>, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHttp2HeadersDecoder(boolean arg0, io.netty.handler.codec.http2.HpackDecoder arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "hpackDecoder"
        // Числовые константы: 8.0
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.headerArraySizeAccumulator, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.hpackDecoder, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void maxHeaderTableSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.setMaxHeaderTableSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.hpackDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long maxHeaderTableSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.getMaxHeaderTableSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.hpackDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void maxHeaderListSize(long arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.setMaxHeaderListSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.hpackDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long maxHeaderListSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.getMaxHeaderListSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.hpackDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long maxHeaderListSizeGoAway() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.getMaxHeaderListSizeGoAway
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.hpackDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.handler.codec.http2.Http2HeadersDecoder$Configuration configuration() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers decodeHeaders(int arg0, io.netty.buffer.ByteBuf arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 41
        // Числовые константы: 0.2, 0.8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.newHeaders, io.netty.handler.codec.http2.HpackDecoder.decode, io.netty.handler.codec.http2.Http2Headers.size, java.lang.Throwable.getMessage, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.hpackDecoder, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.validateHeaders, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.headerArraySizeAccumulator, io.netty.handler.codec.http2.Http2Error.COMPRESSION_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final int numberOfHeadersGuess() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.headerArraySizeAccumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final boolean validateHeaders() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http2.Http2Headers newHeaders() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.validateHeaders, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.headerArraySizeAccumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
