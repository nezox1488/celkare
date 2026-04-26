package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/PromiseNotificationUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PromiseNotificationUtil {

    // ========== МЕТОДЫ ==========

    private PromiseNotificationUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void tryCancel(io.netty.util.concurrent.Promise arg0, io.netty.util.internal.logging.InternalLogger arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Failed to cancel promise becau...", "Failed to cancel promise becau..."
        // Вызовы методов: io.netty.util.concurrent.Promise.cancel, io.netty.util.concurrent.Promise.cause, io.netty.util.internal.logging.InternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void trySuccess(io.netty.util.concurrent.Promise arg0, java.lang.Object arg1, io.netty.util.internal.logging.InternalLogger arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "Failed to mark a promise as su...", "Failed to mark a promise as su..."
        // Вызовы методов: io.netty.util.concurrent.Promise.trySuccess, io.netty.util.concurrent.Promise.cause, io.netty.util.internal.logging.InternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void tryFailure(io.netty.util.concurrent.Promise arg0, java.lang.Throwable arg1, io.netty.util.internal.logging.InternalLogger arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "Failed to mark a promise as fa...", "Failed to mark a promise as fa..."
        // Вызовы методов: io.netty.util.concurrent.Promise.tryFailure, io.netty.util.concurrent.Promise.cause, io.netty.util.internal.logging.InternalLogger.warn, io.netty.util.internal.ThrowableUtil.stackTraceToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
