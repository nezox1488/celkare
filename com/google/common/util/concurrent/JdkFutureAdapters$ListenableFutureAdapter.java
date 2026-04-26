package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/JdkFutureAdapters$ListenableFutureAdapter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class JdkFutureAdapters$ListenableFutureAdapter extends com.google.common.util.concurrent.ForwardingFuture implements com.google.common.util.concurrent.ListenableFuture {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.ThreadFactory threadFactory;
    private static final java.util.concurrent.Executor defaultAdapterExecutor;
    private final java.util.concurrent.Executor adapterExecutor;
    private final com.google.common.util.concurrent.ExecutionList executionList;
    private final java.util.concurrent.atomic.AtomicBoolean hasListeners;
    private final java.util.concurrent.Future delegate;

    // ========== МЕТОДЫ ==========

    JdkFutureAdapters$ListenableFutureAdapter(java.util.concurrent.Future arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.<init>
        // Доступ к полям: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.defaultAdapterExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    JdkFutureAdapters$ListenableFutureAdapter(java.util.concurrent.Future arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.<init>, com.google.common.util.concurrent.ExecutionList.<init>, java.util.concurrent.atomic.AtomicBoolean.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.executionList, com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.hasListeners, com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.delegate, com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.adapterExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.Future delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.util.concurrent.ExecutionList.add, java.util.concurrent.atomic.AtomicBoolean.compareAndSet, java.util.concurrent.Future.isDone, com.google.common.util.concurrent.ExecutionList.execute, com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter$1.<init>
        // Доступ к полям: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.executionList, com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.hasListeners, com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.delegate, com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.adapterExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.Future access$000(com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ExecutionList access$100(com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.JdkFutureAdapters$ListenableFutureAdapter.executionList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
