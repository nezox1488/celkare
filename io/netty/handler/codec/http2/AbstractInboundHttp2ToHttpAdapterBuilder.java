package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/AbstractInboundHttp2ToHttpAdapterBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractInboundHttp2ToHttpAdapterBuilder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private int maxContentLength;
    private boolean validateHttpHeaders;
    private boolean propagateSettings;

    // ========== МЕТОДЫ ==========

    protected AbstractInboundHttp2ToHttpAdapterBuilder(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "connection"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder self() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2Connection connection() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int maxContentLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.maxContentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder maxContentLength(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.maxContentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isValidateHttpHeaders() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.validateHttpHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder validateHttpHeaders(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.validateHttpHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isPropagateSettings() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.propagateSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder propagateSettings(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.propagateSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter build() {
        // Байткод инструкций: 29
        // Строковые константы: "failed to create a new Inbound..."
        // Вызовы методов: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.connection, io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.maxContentLength, io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.isValidateHttpHeaders, io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.isPropagateSettings, io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.build
        // Доступ к полям: io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter build(io.netty.handler.codec.http2.Http2Connection arg0, int arg1, boolean arg2, boolean arg3) throws java.lang.Exception;

}
