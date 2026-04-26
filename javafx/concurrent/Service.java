package javafx.concurrent;

// Декомпилировано с демаппингом из: javafx/concurrent/Service.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Service implements javafx.concurrent.Worker, javafx.event.EventTarget {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.logging.PlatformLogger LOG;
    private static final int THREAD_POOL_SIZE = 32;
    private static final long THREAD_TIME_OUT = 1000;
    private static final java.util.concurrent.BlockingQueue IO_QUEUE;
    private static final java.lang.ThreadGroup THREAD_GROUP;
    private static final java.lang.Thread$UncaughtExceptionHandler UNCAUGHT_HANDLER;
    private static final java.util.concurrent.ThreadFactory THREAD_FACTORY;
    private static final java.util.concurrent.ThreadPoolExecutor EXECUTOR;
    private final javafx.beans.property.ObjectProperty state;
    private final javafx.beans.property.ObjectProperty value;
    private final javafx.beans.property.ObjectProperty exception;
    private final javafx.beans.property.DoubleProperty workDone;
    private final javafx.beans.property.DoubleProperty totalWorkToBeDone;
    private final javafx.beans.property.DoubleProperty progress;
    private final javafx.beans.property.BooleanProperty running;
    private final javafx.beans.property.StringProperty message;
    private final javafx.beans.property.StringProperty title;
    private final javafx.beans.property.ObjectProperty executor;
    private javafx.concurrent.Task task;
    private volatile boolean startedOnce;
    private javafx.concurrent.EventHelper eventHelper;

    // ========== МЕТОДЫ ==========

    public final javafx.concurrent.Worker$State getState() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.Service.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty stateProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getValue() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.Service.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty valueProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Throwable getException() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.Service.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty exceptionProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getWorkDone() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.concurrent.Service.workDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty workDoneProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.workDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getTotalWork() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.concurrent.Service.totalWorkToBeDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty totalWorkProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.totalWorkToBeDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getProgress() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.concurrent.Service.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty progressProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isRunning() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.concurrent.Service.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty runningProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getMessage() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.concurrent.Service.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyStringProperty messageProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getTitle() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.concurrent.Service.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyStringProperty titleProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setExecutor(java.util.concurrent.Executor arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.Service.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.concurrent.Executor getExecutor() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.Service.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty executorProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Service.checkThread
        // Доступ к полям: javafx.concurrent.Service.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onReadyProperty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.onReadyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnReady() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.EventHelper.getOnReady
        // Доступ к полям: javafx.concurrent.Service.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnReady(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.setOnReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ready() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty onScheduledProperty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.onScheduledProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnScheduled() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.EventHelper.getOnScheduled
        // Доступ к полям: javafx.concurrent.Service.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScheduled(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.setOnScheduled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void scheduled() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty onRunningProperty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.onRunningProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnRunning() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.EventHelper.getOnRunning
        // Доступ к полям: javafx.concurrent.Service.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRunning(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.setOnRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void running() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty onSucceededProperty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.onSucceededProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnSucceeded() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.EventHelper.getOnSucceeded
        // Доступ к полям: javafx.concurrent.Service.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSucceeded(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.setOnSucceeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void succeeded() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty onCancelledProperty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.onCancelledProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnCancelled() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.EventHelper.getOnCancelled
        // Доступ к полям: javafx.concurrent.Service.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnCancelled(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.setOnCancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void cancelled() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty onFailedProperty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.onFailedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnFailed() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.EventHelper.getOnFailed
        // Доступ к полям: javafx.concurrent.Service.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnFailed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.setOnFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void failed() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Service() {
        // Байткод инструкций: 91
        // Строковые константы: "state", "value", "exception" и еще 9
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: java.lang.Object.<init>, javafx.beans.property.SimpleObjectProperty.<init>, javafx.beans.property.SimpleDoubleProperty.<init>, javafx.beans.property.SimpleBooleanProperty.<init>, javafx.beans.property.SimpleStringProperty.<init> и другие...
        // Доступ к полям: javafx.concurrent.Worker$State.READY, javafx.concurrent.Service.state, javafx.concurrent.Service.value, javafx.concurrent.Service.exception, javafx.concurrent.Service.workDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel() {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.beans.property.ObjectProperty.get, javafx.beans.property.ObjectProperty.set, javafx.concurrent.Task.cancel
        // Доступ к полям: javafx.concurrent.Service.task, javafx.concurrent.Service.state, javafx.concurrent.Worker$State.CANCELLED, javafx.concurrent.Worker$State.SUCCEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void restart() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Task.cancel, javafx.beans.property.ObjectProperty.unbind, javafx.beans.property.ObjectProperty.set, javafx.concurrent.Service.reset
        // Доступ к полям: javafx.concurrent.Service.task, javafx.concurrent.Service.state, javafx.concurrent.Worker$State.CANCELLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 84
        // Строковые константы: "", ""
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getState, java.lang.IllegalStateException.<init>, javafx.beans.property.ObjectProperty.unbind, javafx.beans.property.ObjectProperty.set и другие...
        // Доступ к полям: javafx.concurrent.Worker$State.SCHEDULED, javafx.concurrent.Worker$State.RUNNING, javafx.concurrent.Service.task, javafx.concurrent.Service.state, javafx.concurrent.Worker$State.READY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 94
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getState, java.lang.IllegalStateException.<init>, javafx.concurrent.Service.createTask, javafx.concurrent.Task.stateProperty и другие...
        // Доступ к полям: javafx.concurrent.Worker$State.READY, javafx.concurrent.Service.task, javafx.concurrent.Service.state, javafx.concurrent.Service.value, javafx.concurrent.Service.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void cancelFromReadyState() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.Service.state, javafx.concurrent.Worker$State.SCHEDULED, javafx.concurrent.Worker$State.CANCELLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void executeTask(javafx.concurrent.Task arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.security.AccessController.getContext, javafx.concurrent.Service.getExecutor, java.util.concurrent.Executor.execute
        // Доступ к полям: javafx.concurrent.Service.EXECUTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.concurrent.EventHelper getEventHelper() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.EventHelper.<init>
        // Доступ к полям: javafx.concurrent.Service.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.addEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.removeEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.addEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.removeEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.setEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void fireEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.fireEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.EventDispatchChain buildEventDispatchChain(javafx.event.EventDispatchChain arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Service.checkThread, javafx.concurrent.Service.getEventHelper, javafx.concurrent.EventHelper.buildEventDispatchChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract javafx.concurrent.Task createTask();

    void checkThread() {
        // Байткод инструкций: 13
        // Строковые константы: "Service must only be used from..."
        // Вызовы методов: javafx.concurrent.Service.isFxApplicationThread, java.lang.IllegalStateException.<init>
        // Доступ к полям: javafx.concurrent.Service.startedOnce
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isFxApplicationThread() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.application.Platform.isFxApplicationThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$executeTask$7(javafx.concurrent.Task arg0, java.security.AccessControlContext arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$executeTask$6(javafx.concurrent.Task arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.concurrent.Task.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$start$5() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.concurrent.Task.setState, javafx.concurrent.Service.executeTask
        // Доступ к полям: javafx.concurrent.Service.task, javafx.concurrent.Worker$State.SCHEDULED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$4(javafx.beans.value.ObservableValue arg0, javafx.concurrent.Worker$State arg1, javafx.concurrent.Worker$State arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "Should be unreachable"
        // Вызовы методов: javafx.concurrent.Worker$State.ordinal, javafx.concurrent.WorkerStateEvent.<init>, javafx.concurrent.Service.fireEvent, javafx.concurrent.Service.cancelled, javafx.concurrent.Service.failed и другие...
        // Доступ к полям: javafx.concurrent.Service$2.$SwitchMap$javafx$concurrent$Worker$State, javafx.concurrent.WorkerStateEvent.WORKER_STATE_CANCELLED, javafx.concurrent.WorkerStateEvent.WORKER_STATE_FAILED, javafx.concurrent.WorkerStateEvent.WORKER_STATE_READY, javafx.concurrent.WorkerStateEvent.WORKER_STATE_RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Thread lambda$static$3(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Thread lambda$static$2(java.lang.Runnable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Thread.<init>, java.lang.Thread.setUncaughtExceptionHandler, java.lang.Thread.setPriority, java.lang.Thread.setDaemon
        // Доступ к полям: javafx.concurrent.Service.THREAD_GROUP, javafx.concurrent.Service.UNCAUGHT_HANDLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$static$1(java.lang.Thread arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.ThreadGroup.getName, com.sun.javafx.logging.PlatformLogger.warning
        // Доступ к полям: javafx.concurrent.Service.LOG, javafx.concurrent.Service.THREAD_GROUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.ThreadGroup lambda$static$0() {
        // Байткод инструкций: 5
        // Строковые константы: "javafx concurrent thread pool"
        // Вызовы методов: java.lang.ThreadGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
