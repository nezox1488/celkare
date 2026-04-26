package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/MoreExecutors.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MoreExecutors {

    // ========== МЕТОДЫ ==========

    private MoreExecutors() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.concurrent.ExecutorService getExitingExecutorService(java.util.concurrent.ThreadPoolExecutor arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$Application.<init>, com.google.common.util.concurrent.MoreExecutors$Application.getExitingExecutorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ScheduledExecutorService getExitingScheduledExecutorService(java.util.concurrent.ScheduledThreadPoolExecutor arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$Application.<init>, com.google.common.util.concurrent.MoreExecutors$Application.getExitingScheduledExecutorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void addDelayedShutdownHook(java.util.concurrent.ExecutorService arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$Application.<init>, com.google.common.util.concurrent.MoreExecutors$Application.addDelayedShutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.concurrent.ExecutorService getExitingExecutorService(java.util.concurrent.ThreadPoolExecutor arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$Application.<init>, com.google.common.util.concurrent.MoreExecutors$Application.getExitingExecutorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ScheduledExecutorService getExitingScheduledExecutorService(java.util.concurrent.ScheduledThreadPoolExecutor arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$Application.<init>, com.google.common.util.concurrent.MoreExecutors$Application.getExitingScheduledExecutorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void useDaemonThreadFactory(java.util.concurrent.ThreadPoolExecutor arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.ThreadFactoryBuilder.<init>, com.google.common.util.concurrent.ThreadFactoryBuilder.setDaemon, java.util.concurrent.ThreadPoolExecutor.getThreadFactory, com.google.common.util.concurrent.ThreadFactoryBuilder.setThreadFactory, com.google.common.util.concurrent.ThreadFactoryBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.util.concurrent.ListeningExecutorService newDirectExecutorService() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.Executor directExecutor() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutor.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListeningExecutorService listeningDecorator(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator.<init>, com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListeningScheduledExecutorService listeningDecorator(java.util.concurrent.ScheduledExecutorService arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object invokeAnyImpl(com.google.common.util.concurrent.ListeningExecutorService arg0, java.util.Collection arg1, boolean arg2, long arg3, java.util.concurrent.TimeUnit arg4) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 184
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.size, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Lists.newArrayListWithCapacity, com.google.common.collect.Queues.newLinkedBlockingQueue и другие...
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.util.concurrent.ListenableFuture submitAndAddQueueListener(com.google.common.util.concurrent.ListeningExecutorService arg0, java.util.concurrent.Callable arg1, java.util.concurrent.BlockingQueue arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.util.concurrent.ListeningExecutorService.submit, com.google.common.util.concurrent.MoreExecutors$1.<init>, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ThreadFactory platformThreadFactory() {
        // Байткод инструкций: 48
        // Строковые константы: "com.google.appengine.api.Threa...", "currentRequestThreadFactory", "Couldn't invoke ThreadManager...." и еще 2
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.isAppEngine, java.util.concurrent.Executors.defaultThreadFactory, java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isAppEngine() {
        // Байткод инструкций: 39
        // Строковые константы: "com.google.appengine.runtime.e...", "com.google.apphosting.api.ApiP...", "getCurrentEnvironment"
        // Вызовы методов: java.lang.System.getProperty, java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Thread newThread(java.lang.String arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.MoreExecutors.platformThreadFactory, java.util.concurrent.ThreadFactory.newThread, java.lang.Thread.setName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.Executor renamingDecorator(java.util.concurrent.Executor arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.MoreExecutors.isAppEngine, com.google.common.util.concurrent.MoreExecutors$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ExecutorService renamingDecorator(java.util.concurrent.ExecutorService arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.MoreExecutors.isAppEngine, com.google.common.util.concurrent.MoreExecutors$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ScheduledExecutorService renamingDecorator(java.util.concurrent.ScheduledExecutorService arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.MoreExecutors.isAppEngine, com.google.common.util.concurrent.MoreExecutors$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean shutdownAndAwaitTermination(java.util.concurrent.ExecutorService arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 35
        // Числовые константы: 2
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.util.concurrent.ExecutorService.shutdown, java.util.concurrent.ExecutorService.awaitTermination, java.util.concurrent.ExecutorService.shutdownNow, java.lang.Thread.currentThread
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.concurrent.Executor rejectionPropagatingExecutor(java.util.concurrent.Executor arg0, com.google.common.util.concurrent.AbstractFuture arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.MoreExecutors$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(java.util.concurrent.ThreadPoolExecutor arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.useDaemonThreadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
