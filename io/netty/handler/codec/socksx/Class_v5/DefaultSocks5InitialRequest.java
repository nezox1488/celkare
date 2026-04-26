package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/DefaultSocks5InitialRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSocks5InitialRequest extends io.netty.handler.codec.socksx.v5.AbstractSocks5Message implements io.netty.handler.codec.socksx.v5.Socks5InitialRequest {

    // ========== ПОЛЯ ==========
    private final java.util.List authMethods;

    // ========== МЕТОДЫ ==========

    public DefaultSocks5InitialRequest(io.netty.handler.codec.socksx.v5.Socks5AuthMethod[] arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "authMethods", "authMethods is empty"
        // Вызовы методов: io.netty.handler.codec.socksx.v5.AbstractSocks5Message.<init>, java.lang.NullPointerException.<init>, java.util.ArrayList.<init>, java.util.List.add, java.util.List.isEmpty и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest.authMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSocks5InitialRequest(java.lang.Iterable arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "authSchemes", "authMethods is empty"
        // Вызовы методов: io.netty.handler.codec.socksx.v5.AbstractSocks5Message.<init>, java.lang.NullPointerException.<init>, java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest.authMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List authMethods() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest.authMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 43
        // Строковые константы: "(decoderResult: ", ", authMethods: ", "(authMethods: "
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.<init>, io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest.decoderResult, io.netty.handler.codec.DecoderResult.isSuccess, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
