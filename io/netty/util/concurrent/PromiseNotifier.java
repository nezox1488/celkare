package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/PromiseNotifier.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PromiseNotifier implements io.netty.util.concurrent.GenericFutureListener {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.util.concurrent.Promise[] promises;
    private final boolean logNotifyFailure;

    // ========== МЕТОДЫ ==========

    public PromiseNotifier(io.netty.util.concurrent.Promise[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.PromiseNotifier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PromiseNotifier(boolean arg0, io.netty.util.concurrent.Promise[] arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "promises", "promises contains null Promise"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.IllegalArgumentException.<init>, [Lio.netty.util.concurrent.Promise;.clone
        // Доступ к полям: io.netty.util.concurrent.PromiseNotifier.promises, io.netty.util.concurrent.PromiseNotifier.logNotifyFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 94
        // Вызовы методов: io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.get, io.netty.util.internal.PromiseNotificationUtil.trySuccess, io.netty.util.concurrent.Future.isCancelled, io.netty.util.internal.PromiseNotificationUtil.tryCancel и другие...
        // Доступ к полям: io.netty.util.concurrent.PromiseNotifier.logNotifyFailure, io.netty.util.concurrent.PromiseNotifier.logger, io.netty.util.concurrent.PromiseNotifier.promises
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
