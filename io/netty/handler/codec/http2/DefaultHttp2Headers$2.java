package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2Headers$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2Headers$2 implements io.netty.handler.codec.DefaultHeaders$NameValidator {

    // ========== МЕТОДЫ ==========

    DefaultHttp2Headers$2() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validateName(java.lang.CharSequence arg0) {
        // Байткод инструкций: 91
        // Строковые константы: "empty headers are not allowed ...", "unexpected error. invalid head...", "invalid header name [%s]" и еще 1
        // Вызовы методов: java.lang.CharSequence.length, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.util.internal.PlatformDependent.throwException, io.netty.handler.codec.http2.DefaultHttp2Headers.access$000, io.netty.util.AsciiString.forEachByte и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validateName(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers$2.validateName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
