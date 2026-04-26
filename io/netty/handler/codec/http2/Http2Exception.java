package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Exception.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2Exception extends java.lang.Exception {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6941186345430164209;
    private final io.netty.handler.codec.http2.Http2Error error;
    private final io.netty.handler.codec.http2.Http2Exception$ShutdownHint shutdownHint;

    // ========== МЕТОДЫ ==========

    public Http2Exception(io.netty.handler.codec.http2.Http2Error arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception$ShutdownHint.HARD_SHUTDOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2Exception(io.netty.handler.codec.http2.Http2Error arg0, io.netty.handler.codec.http2.Http2Exception$ShutdownHint arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "error", "shutdownHint"
        // Вызовы методов: java.lang.Exception.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception.error, io.netty.handler.codec.http2.Http2Exception.shutdownHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2Exception(io.netty.handler.codec.http2.Http2Error arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception$ShutdownHint.HARD_SHUTDOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2Exception(io.netty.handler.codec.http2.Http2Error arg0, java.lang.String arg1, io.netty.handler.codec.http2.Http2Exception$ShutdownHint arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "error", "shutdownHint"
        // Вызовы методов: java.lang.Exception.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception.error, io.netty.handler.codec.http2.Http2Exception.shutdownHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2Exception(io.netty.handler.codec.http2.Http2Error arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception$ShutdownHint.HARD_SHUTDOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2Exception(io.netty.handler.codec.http2.Http2Error arg0, java.lang.String arg1, java.lang.Throwable arg2, io.netty.handler.codec.http2.Http2Exception$ShutdownHint arg3) {
        // Байткод инструкций: 17
        // Строковые константы: "error", "shutdownHint"
        // Вызовы методов: java.lang.Exception.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception.error, io.netty.handler.codec.http2.Http2Exception.shutdownHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Error error() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Exception$ShutdownHint shutdownHint() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception.shutdownHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Exception connectionError(io.netty.handler.codec.http2.Http2Error arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.format, io.netty.handler.codec.http2.Http2Exception.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Exception connectionError(io.netty.handler.codec.http2.Http2Error arg0, java.lang.Throwable arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.format, io.netty.handler.codec.http2.Http2Exception.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Exception closedStreamError(io.netty.handler.codec.http2.Http2Error arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.format, io.netty.handler.codec.http2.Http2Exception$ClosedStreamCreationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Exception streamError(int arg0, io.netty.handler.codec.http2.Http2Error arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.connectionError, java.lang.String.format, io.netty.handler.codec.http2.Http2Exception$StreamException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Exception streamError(int arg0, io.netty.handler.codec.http2.Http2Error arg1, java.lang.Throwable arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.connectionError, java.lang.String.format, io.netty.handler.codec.http2.Http2Exception$StreamException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Exception headerListSizeError(int arg0, io.netty.handler.codec.http2.Http2Error arg1, boolean arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.connectionError, java.lang.String.format, io.netty.handler.codec.http2.Http2Exception$HeaderListSizeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isStreamError(io.netty.handler.codec.http2.Http2Exception arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int streamId(io.netty.handler.codec.http2.Http2Exception arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.isStreamError, io.netty.handler.codec.http2.Http2Exception$StreamException.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
