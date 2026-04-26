package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DecoratingHttp2ConnectionDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DecoratingHttp2ConnectionDecoder implements io.netty.handler.codec.http2.Http2ConnectionDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2ConnectionDecoder delegate;

    // ========== МЕТОДЫ ==========

    public DecoratingHttp2ConnectionDecoder(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "delegate"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lifecycleManager(io.netty.handler.codec.http2.Http2LifecycleManager arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.lifecycleManager
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Connection connection() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.connection
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2LocalFlowController flowController() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.flowController
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void frameListener(io.netty.handler.codec.http2.Http2FrameListener arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.frameListener
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FrameListener frameListener() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.frameListener
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void decodeFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.decodeFrame
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Settings localSettings() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.localSettings
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean prefaceReceived() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.prefaceReceived
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionDecoder.close
        // Доступ к полям: io.netty.handler.codec.http2.DecoratingHttp2ConnectionDecoder.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
