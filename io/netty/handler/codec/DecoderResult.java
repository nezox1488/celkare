package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DecoderResult.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DecoderResult {

    // ========== ПОЛЯ ==========
    protected static final io.netty.util.Signal SIGNAL_UNFINISHED;
    protected static final io.netty.util.Signal SIGNAL_SUCCESS;
    public static final io.netty.handler.codec.DecoderResult UNFINISHED;
    public static final io.netty.handler.codec.DecoderResult SUCCESS;
    private final java.lang.Throwable cause;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.DecoderResult failure(java.lang.Throwable arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "cause"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.DecoderResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected DecoderResult(java.lang.Throwable arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "cause"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.DecoderResult.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFinished() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.DecoderResult.cause, io.netty.handler.codec.DecoderResult.SIGNAL_UNFINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSuccess() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.DecoderResult.cause, io.netty.handler.codec.DecoderResult.SIGNAL_SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFailure() {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.DecoderResult.cause, io.netty.handler.codec.DecoderResult.SIGNAL_SUCCESS, io.netty.handler.codec.DecoderResult.SIGNAL_UNFINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Throwable cause() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.DecoderResult.isFailure
        // Доступ к полям: io.netty.handler.codec.DecoderResult.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: "success", "failure(", "unfinished"
        // Вызовы методов: io.netty.handler.codec.DecoderResult.isFinished, io.netty.handler.codec.DecoderResult.isSuccess, io.netty.handler.codec.DecoderResult.cause, java.lang.Throwable.toString, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
