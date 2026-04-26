package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/ProtocolDetectionResult.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ProtocolDetectionResult {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.ProtocolDetectionResult NEEDS_MORE_DATE;
    private static final io.netty.handler.codec.ProtocolDetectionResult INVALID;
    private final io.netty.handler.codec.ProtocolDetectionState state;
    private final java.lang.Object result;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.ProtocolDetectionResult needsMoreData() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.ProtocolDetectionResult.NEEDS_MORE_DATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.ProtocolDetectionResult invalid() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.ProtocolDetectionResult.INVALID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.ProtocolDetectionResult detected(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "protocol"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.ProtocolDetectionResult.<init>
        // Доступ к полям: io.netty.handler.codec.ProtocolDetectionState.DETECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ProtocolDetectionResult(io.netty.handler.codec.ProtocolDetectionState arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.ProtocolDetectionResult.state, io.netty.handler.codec.ProtocolDetectionResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.ProtocolDetectionState state() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.ProtocolDetectionResult.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object detectedProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.ProtocolDetectionResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
