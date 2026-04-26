package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractService implements com.google.common.util.concurrent.Service {

    // ========== ПОЛЯ ==========
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback STARTING_CALLBACK;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback RUNNING_CALLBACK;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback STOPPING_FROM_STARTING_CALLBACK;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback STOPPING_FROM_RUNNING_CALLBACK;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback TERMINATED_FROM_NEW_CALLBACK;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback TERMINATED_FROM_RUNNING_CALLBACK;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback TERMINATED_FROM_STOPPING_CALLBACK;
    private final com.google.common.util.concurrent.Monitor monitor;
    private final com.google.common.util.concurrent.Monitor$Guard isStartable;
    private final com.google.common.util.concurrent.Monitor$Guard isStoppable;
    private final com.google.common.util.concurrent.Monitor$Guard hasReachedRunning;
    private final com.google.common.util.concurrent.Monitor$Guard isStopped;
    private final java.util.List listeners;
    private volatile com.google.common.util.concurrent.AbstractService$StateSnapshot snapshot;

    // ========== МЕТОДЫ ==========

    private static com.google.common.util.concurrent.ListenerCallQueue$Callback terminatedCallback(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "terminated({from = ", "})"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.util.concurrent.AbstractService$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.util.concurrent.ListenerCallQueue$Callback stoppingCallback(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "stopping({from = ", "})"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.util.concurrent.AbstractService$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected AbstractService() {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, com.google.common.util.concurrent.Monitor.<init>, com.google.common.util.concurrent.AbstractService$IsStartableGuard.<init>, com.google.common.util.concurrent.AbstractService$IsStoppableGuard.<init>, com.google.common.util.concurrent.AbstractService$HasReachedRunningGuard.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.isStartable, com.google.common.util.concurrent.AbstractService.isStoppable, com.google.common.util.concurrent.AbstractService.hasReachedRunning, com.google.common.util.concurrent.AbstractService.isStopped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void doStart();

    protected abstract void doStop();

    public final com.google.common.util.concurrent.Service startAsync() {
        // Байткод инструкций: 65
        // Строковые константы: "Service ", " has already been started"
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterIf, com.google.common.util.concurrent.AbstractService$StateSnapshot.<init>, com.google.common.util.concurrent.AbstractService.starting, com.google.common.util.concurrent.AbstractService.doStart, com.google.common.util.concurrent.Monitor.leave и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.isStartable, com.google.common.util.concurrent.Service$State.STARTING, com.google.common.util.concurrent.AbstractService.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.util.concurrent.Service stopAsync() {
        // Байткод инструкций: 109
        // Строковые константы: "isStoppable is incorrectly imp...", "Unexpected state: "
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterIf, com.google.common.util.concurrent.AbstractService.state, com.google.common.util.concurrent.Service$State.ordinal, com.google.common.util.concurrent.AbstractService$StateSnapshot.<init>, com.google.common.util.concurrent.AbstractService.terminated и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.isStoppable, com.google.common.util.concurrent.AbstractService$6.$SwitchMap$com$google$common$util$concurrent$Service$State, com.google.common.util.concurrent.Service$State.TERMINATED, com.google.common.util.concurrent.AbstractService.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void awaitRunning() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterWhenUninterruptibly, com.google.common.util.concurrent.AbstractService.checkCurrentState, com.google.common.util.concurrent.Monitor.leave
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.hasReachedRunning, com.google.common.util.concurrent.Service$State.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitRunning(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 44
        // Строковые константы: "Timed out waiting for ", " to reach the RUNNING state."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterWhenUninterruptibly, com.google.common.util.concurrent.AbstractService.checkCurrentState, com.google.common.util.concurrent.Monitor.leave, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.hasReachedRunning, com.google.common.util.concurrent.Service$State.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitTerminated() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterWhenUninterruptibly, com.google.common.util.concurrent.AbstractService.checkCurrentState, com.google.common.util.concurrent.Monitor.leave
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.isStopped, com.google.common.util.concurrent.Service$State.TERMINATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitTerminated(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 47
        // Строковые константы: "Timed out waiting for ", " to reach a terminal state. Cu..."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterWhenUninterruptibly, com.google.common.util.concurrent.AbstractService.checkCurrentState, com.google.common.util.concurrent.Monitor.leave, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.isStopped, com.google.common.util.concurrent.Service$State.TERMINATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkCurrentState(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "Expected the service ", " to be ", ", but the service has FAILED" и еще 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.state, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.util.concurrent.AbstractService.failureCause и другие...
        // Доступ к полям: com.google.common.util.concurrent.Service$State.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void notifyStarted() {
        // Байткод инструкций: 69
        // Строковые константы: "Cannot notifyStarted() when th..."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enter, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.snapshot, com.google.common.util.concurrent.AbstractService$StateSnapshot.state, com.google.common.util.concurrent.Service$State.STARTING, com.google.common.util.concurrent.AbstractService$StateSnapshot.shutdownWhenStartupFinishes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void notifyStopped() {
        // Байткод инструкций: 59
        // Строковые константы: "Cannot notifyStopped() when th..."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enter, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.snapshot, com.google.common.util.concurrent.AbstractService$StateSnapshot.state, com.google.common.util.concurrent.Service$State.STOPPING, com.google.common.util.concurrent.Service$State.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void notifyFailed(java.lang.Throwable arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "Failed while in state:", "Unexpected state: "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Monitor.enter, com.google.common.util.concurrent.AbstractService.state, com.google.common.util.concurrent.Service$State.ordinal, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService$6.$SwitchMap$com$google$common$util$concurrent$Service$State, com.google.common.util.concurrent.Service$State.FAILED, com.google.common.util.concurrent.AbstractService.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isRunning() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.state
        // Доступ к полям: com.google.common.util.concurrent.Service$State.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.util.concurrent.Service$State state() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractService$StateSnapshot.externalState
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Throwable failureCause() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractService$StateSnapshot.failureCause
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addListener(com.google.common.util.concurrent.Service$Listener arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "listener", "executor"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Monitor.enter, com.google.common.util.concurrent.AbstractService.state, com.google.common.util.concurrent.Service$State.isTerminal, com.google.common.util.concurrent.ListenerCallQueue.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: " [", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, com.google.common.util.concurrent.AbstractService.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void executeListeners() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.util.concurrent.Monitor.isOccupiedByCurrentThread, java.util.List.size, java.util.List.get, com.google.common.util.concurrent.ListenerCallQueue.execute
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor, com.google.common.util.concurrent.AbstractService.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void starting() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ListenerCallQueue$Callback.enqueueOn
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.STARTING_CALLBACK, com.google.common.util.concurrent.AbstractService.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void running() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ListenerCallQueue$Callback.enqueueOn
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.RUNNING_CALLBACK, com.google.common.util.concurrent.AbstractService.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void stopping(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.util.concurrent.ListenerCallQueue$Callback.enqueueOn, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.util.concurrent.Service$State.STARTING, com.google.common.util.concurrent.AbstractService.STOPPING_FROM_STARTING_CALLBACK, com.google.common.util.concurrent.AbstractService.listeners, com.google.common.util.concurrent.Service$State.RUNNING, com.google.common.util.concurrent.AbstractService.STOPPING_FROM_RUNNING_CALLBACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void terminated(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.util.concurrent.Service$State.ordinal, com.google.common.util.concurrent.ListenerCallQueue$Callback.enqueueOn, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractService$6.$SwitchMap$com$google$common$util$concurrent$Service$State, com.google.common.util.concurrent.AbstractService.TERMINATED_FROM_NEW_CALLBACK, com.google.common.util.concurrent.AbstractService.listeners, com.google.common.util.concurrent.AbstractService.TERMINATED_FROM_RUNNING_CALLBACK, com.google.common.util.concurrent.AbstractService.TERMINATED_FROM_STOPPING_CALLBACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void failed(com.google.common.util.concurrent.Service$State arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "failed({from = ", ", cause = ", "})"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.util.concurrent.AbstractService$5.<init>, com.google.common.util.concurrent.AbstractService$5.enqueueOn
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.util.concurrent.Monitor access$000(com.google.common.util.concurrent.AbstractService arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractService.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
