package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/UnaryPromiseNotifier.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class UnaryPromiseNotifier implements io.netty.util.concurrent.FutureListener {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.util.concurrent.Promise promise;

    // ========== МЕТОДЫ ==========

    public UnaryPromiseNotifier(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "promise"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.util.concurrent.UnaryPromiseNotifier.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.UnaryPromiseNotifier.cascadeTo
        // Доступ к полям: io.netty.util.concurrent.UnaryPromiseNotifier.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void cascadeTo(io.netty.util.concurrent.Future arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "Failed to mark a promise as su...", "Failed to cancel a promise bec...", "Failed to mark a promise as fa..."
        // Вызовы методов: io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.getNow, io.netty.util.concurrent.Promise.trySuccess, io.netty.util.internal.logging.InternalLogger.warn, io.netty.util.concurrent.Future.isCancelled
        // Доступ к полям: io.netty.util.concurrent.UnaryPromiseNotifier.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
