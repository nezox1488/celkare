package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Futures.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Futures extends com.google.common.util.concurrent.GwtFuturesCatchingSpecialization {

    // ========== ПОЛЯ ==========
    private static final com.google.common.util.concurrent.AsyncFunction DEREFERENCER;

    // ========== МЕТОДЫ ==========

    private Futures() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.GwtFuturesCatchingSpecialization.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.util.concurrent.CheckedFuture makeChecked(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Futures$MappingCheckedFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture immediateFuture(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.ImmediateFuture$ImmediateSuccessfulFuture.<init>
        // Доступ к полям: com.google.common.util.concurrent.ImmediateFuture$ImmediateSuccessfulFuture.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.CheckedFuture immediateCheckedFuture(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ImmediateFuture$ImmediateSuccessfulCheckedFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture immediateFailedFuture(java.lang.Throwable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture immediateCancelledFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ImmediateFuture$ImmediateCancelledFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.CheckedFuture immediateFailedCheckedFuture(java.lang.Exception arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedCheckedFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture catching(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.base.Function arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture catching(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.base.Function arg2, java.util.concurrent.Executor arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture catchingAsync(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.util.concurrent.AsyncFunction arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture catchingAsync(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.util.concurrent.AsyncFunction arg2, java.util.concurrent.Executor arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture withTimeout(com.google.common.util.concurrent.ListenableFuture arg0, long arg1, java.util.concurrent.TimeUnit arg2, java.util.concurrent.ScheduledExecutorService arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.TimeoutFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture transformAsync(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.util.concurrent.AsyncFunction arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractTransformFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture transformAsync(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.util.concurrent.AsyncFunction arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AbstractTransformFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture transform(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractTransformFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture transform(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.base.Function arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AbstractTransformFuture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.Future lazyTransform(java.util.concurrent.Future arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Futures$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture dereference(com.google.common.util.concurrent.ListenableFuture arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Futures.transformAsync
        // Доступ к полям: com.google.common.util.concurrent.Futures.DEREFERENCER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture allAsList(com.google.common.util.concurrent.ListenableFuture[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.CollectionFuture$ListFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture allAsList(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.CollectionFuture$ListFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Futures$FutureCombiner whenAllComplete(com.google.common.util.concurrent.ListenableFuture[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.Futures$FutureCombiner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Futures$FutureCombiner whenAllComplete(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.Futures$FutureCombiner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Futures$FutureCombiner whenAllSucceed(com.google.common.util.concurrent.ListenableFuture[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.Futures$FutureCombiner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Futures$FutureCombiner whenAllSucceed(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.Futures$FutureCombiner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture nonCancellationPropagating(com.google.common.util.concurrent.ListenableFuture arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.util.concurrent.ListenableFuture.isDone, com.google.common.util.concurrent.Futures$NonCancellationPropagatingFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture successfulAsList(com.google.common.util.concurrent.ListenableFuture[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.CollectionFuture$ListFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFuture successfulAsList(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.util.concurrent.CollectionFuture$ListFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableList inCompletionOrder(java.lang.Iterable arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.collect.Queues.newConcurrentLinkedQueue, com.google.common.collect.ImmutableList.builder, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.SerializingExecutor.<init>, java.lang.Iterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void addCallback(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.util.concurrent.FutureCallback arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.Futures.addCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addCallback(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.util.concurrent.FutureCallback arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Futures$4.<init>, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object getDone(java.util.concurrent.Future arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 8
        // Строковые константы: "Future was expected to be done..."
        // Вызовы методов: java.util.concurrent.Future.isDone, com.google.common.base.Preconditions.checkState, com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getChecked(java.util.concurrent.Future arg0, java.lang.Class arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.FuturesGetChecked.getChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getChecked(java.util.concurrent.Future arg0, java.lang.Class arg1, long arg2, java.util.concurrent.TimeUnit arg3) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.FuturesGetChecked.getChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getUnchecked(java.util.concurrent.Future arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly, java.util.concurrent.ExecutionException.getCause, com.google.common.util.concurrent.Futures.wrapAndThrowUnchecked, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void wrapAndThrowUnchecked(java.lang.Throwable arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.util.concurrent.ExecutionError.<init>, com.google.common.util.concurrent.UncheckedExecutionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
