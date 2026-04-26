package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpClientCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HttpClientCodec extends io.netty.channel.CombinedChannelDuplexHandler implements io.netty.handler.codec.http.HttpClientUpgradeHandler$SourceCodec {

    // ========== ПОЛЯ ==========
    private final java.util.Queue queue;
    private final boolean parseHttpAfterConnectRequest;
    private boolean done;
    private final java.util.concurrent.atomic.AtomicLong requestResponseCounter;
    private final boolean failOnMissingResponse;

    // ========== МЕТОДЫ ==========

    public HttpClientCodec() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClientCodec(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClientCodec(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClientCodec(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClientCodec(int arg0, int arg1, int arg2, boolean arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.channel.CombinedChannelDuplexHandler.<init>, java.util.ArrayDeque.<init>, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.codec.http.HttpClientCodec$Decoder.<init>, io.netty.handler.codec.http.HttpClientCodec$Encoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.queue, io.netty.handler.codec.http.HttpClientCodec.requestResponseCounter, io.netty.handler.codec.http.HttpClientCodec.failOnMissingResponse, io.netty.handler.codec.http.HttpClientCodec.parseHttpAfterConnectRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClientCodec(int arg0, int arg1, int arg2, boolean arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClientCodec(int arg0, int arg1, int arg2, boolean arg3, boolean arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.CombinedChannelDuplexHandler.<init>, java.util.ArrayDeque.<init>, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.codec.http.HttpClientCodec$Decoder.<init>, io.netty.handler.codec.http.HttpClientCodec$Encoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.queue, io.netty.handler.codec.http.HttpClientCodec.requestResponseCounter, io.netty.handler.codec.http.HttpClientCodec.parseHttpAfterConnectRequest, io.netty.handler.codec.http.HttpClientCodec.failOnMissingResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prepareUpgradeFrom(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.outboundHandler
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec$Encoder.upgraded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void upgradeFrom(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSingleDecode(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.inboundHandler, io.netty.handler.codec.http.HttpResponseDecoder.setSingleDecode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSingleDecode() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.inboundHandler, io.netty.handler.codec.http.HttpResponseDecoder.isSingleDecode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$100(io.netty.handler.codec.http.HttpClientCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.done
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Queue access$200(io.netty.handler.codec.http.HttpClientCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$300(io.netty.handler.codec.http.HttpClientCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.failOnMissingResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.concurrent.atomic.AtomicLong access$400(io.netty.handler.codec.http.HttpClientCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.requestResponseCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$500(io.netty.handler.codec.http.HttpClientCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.parseHttpAfterConnectRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$102(io.netty.handler.codec.http.HttpClientCodec arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec.done
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
