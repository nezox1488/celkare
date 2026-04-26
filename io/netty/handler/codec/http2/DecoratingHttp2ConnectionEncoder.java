package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DecoratingHttp2ConnectionEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DecoratingHttp2ConnectionEncoder extends io.netty.handler.codec.http2.DecoratingHttp2FrameWriter implements io.netty.handler.codec.http2.Http2ConnectionEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2ConnectionEncoder delegate;

    // ========== МЕТОДЫ ==========

    public DecoratingHttp2ConnectionEncoder(io.netty.handler.codec.http2.Http2ConnectionEncoder arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "delegate"
        // Вызовы методов: io.netty.handler.codec.http2.DecoratingHttp2FrameWriter.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lifecycleManager(io.netty.handler.codec.http2.Http2LifecycleManager arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.lifecycleManager
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Connection connection() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.connection
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2RemoteFlowController flowController() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.flowController
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameWriter frameWriter() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.frameWriter
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings pollSentSettings() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.pollSentSettings
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remoteSettings(io.netty.handler.codec.http2.Http2Settings arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.remoteSettings
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
