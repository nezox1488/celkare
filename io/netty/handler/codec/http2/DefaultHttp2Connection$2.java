package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2Connection$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2Connection$2 implements io.netty.handler.codec.http2.Http2StreamVisitor {

    // ========== ПОЛЯ ==========
    final int val$lastKnownStream;
    final io.netty.handler.codec.http2.DefaultHttp2Connection this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2Connection$2(io.netty.handler.codec.http2.DefaultHttp2Connection arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$2.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection$2.val$lastKnownStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean visit(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.id, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isValidStreamId, io.netty.handler.codec.http2.Http2Stream.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$2.val$lastKnownStream, io.netty.handler.codec.http2.DefaultHttp2Connection$2.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.remoteEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
