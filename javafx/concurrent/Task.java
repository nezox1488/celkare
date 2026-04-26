package javafx.concurrent;

// Декомпилировано с демаппингом из: javafx/concurrent/Task.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Task extends java.util.concurrent.FutureTask implements javafx.concurrent.Worker, javafx.event.EventTarget {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.atomic.AtomicReference progressUpdate;
    private java.util.concurrent.atomic.AtomicReference messageUpdate;
    private java.util.concurrent.atomic.AtomicReference titleUpdate;
    private java.util.concurrent.atomic.AtomicReference valueUpdate;
    private volatile boolean started;
    private javafx.beans.property.ObjectProperty state;
    private final javafx.beans.property.ObjectProperty value;
    private final javafx.beans.property.ObjectProperty exception;
    private final javafx.beans.property.DoubleProperty workDone;
    private final javafx.beans.property.DoubleProperty totalWork;
    private final javafx.beans.property.DoubleProperty progress;
    private final javafx.beans.property.BooleanProperty running;
    private final javafx.beans.property.StringProperty message;
    private final javafx.beans.property.StringProperty title;
    private static final java.security.Permission modifyThreadPerm;
    private javafx.concurrent.EventHelper eventHelper;

    // ========== МЕТОДЫ ==========

    public Task() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Task$TaskCallable.<init>, javafx.concurrent.Task.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Task(javafx.concurrent.Task$TaskCallable arg0) {
        // Байткод инструкций: 103
        // Строковые константы: "state", "value", "exception" и еще 8
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: java.util.concurrent.FutureTask.<init>, java.util.concurrent.atomic.AtomicReference.<init>, javafx.beans.property.SimpleObjectProperty.<init>, javafx.beans.property.SimpleDoubleProperty.<init>, javafx.beans.property.SimpleBooleanProperty.<init> и другие...
        // Доступ к полям: javafx.concurrent.Task.progressUpdate, javafx.concurrent.Task.messageUpdate, javafx.concurrent.Task.titleUpdate, javafx.concurrent.Task.valueUpdate, javafx.concurrent.Task.started
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object call() throws java.lang.Exception;

    final void setState(javafx.concurrent.Worker$State arg0) {
        // Байткод инструкций: 99
        // Строковые константы: "Should be unreachable"
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getState, javafx.beans.property.ObjectProperty.set, javafx.concurrent.Task.setRunning, javafx.beans.property.ObjectProperty.get и другие...
        // Доступ к полям: javafx.concurrent.Worker$State.CANCELLED, javafx.concurrent.Task.state, javafx.concurrent.Worker$State.SCHEDULED, javafx.concurrent.Worker$State.RUNNING, javafx.concurrent.Task$3.$SwitchMap$javafx$concurrent$Worker$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.concurrent.Worker$State getState() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.Task.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty stateProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onScheduledProperty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.onScheduledProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnScheduled() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.EventHelper.getOnScheduled
        // Доступ к полям: javafx.concurrent.Task.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScheduled(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.setOnScheduled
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
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.onRunningProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnRunning() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.EventHelper.getOnRunning
        // Доступ к полям: javafx.concurrent.Task.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRunning(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.setOnRunning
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
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.onSucceededProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnSucceeded() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.EventHelper.getOnSucceeded
        // Доступ к полям: javafx.concurrent.Task.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSucceeded(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.setOnSucceeded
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
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.onCancelledProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnCancelled() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.EventHelper.getOnCancelled
        // Доступ к полям: javafx.concurrent.Task.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnCancelled(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.setOnCancelled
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
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.onFailedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.event.EventHandler getOnFailed() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.EventHelper.getOnFailed
        // Доступ к полям: javafx.concurrent.Task.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnFailed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.setOnFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void failed() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setValue(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.Task.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object getValue() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.Task.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty valueProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void _setException(java.lang.Throwable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.Task.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Throwable getException() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.Task.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty exceptionProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setWorkDone(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.concurrent.Task.workDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWorkDone() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.concurrent.Task.workDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty workDoneProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.workDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setTotalWork(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.concurrent.Task.totalWork
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTotalWork() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.concurrent.Task.totalWork
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty totalWorkProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.totalWork
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setProgress(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.concurrent.Task.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getProgress() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.concurrent.Task.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty progressProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setRunning(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.concurrent.Task.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isRunning() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.concurrent.Task.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty runningProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getMessage() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.concurrent.Task.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyStringProperty messageProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getTitle() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.concurrent.Task.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyStringProperty titleProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.concurrent.Task.checkThread
        // Доступ к полям: javafx.concurrent.Task.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean cancel() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.concurrent.Task.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Boolean.booleanValue, javafx.concurrent.Task.isFxApplicationThread, javafx.concurrent.Task.setState, javafx.concurrent.Task.runLater
        // Доступ к полям: javafx.concurrent.Task.modifyThreadPerm, javafx.concurrent.Worker$State.CANCELLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void updateProgress(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.updateProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateProgress(double arg0, double arg1) {
        // Байткод инструкций: 65
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: java.lang.Double.isInfinite, java.lang.Double.isNaN, javafx.concurrent.Task.isFxApplicationThread, javafx.concurrent.Task._updateProgress, javafx.concurrent.Task$ProgressUpdate.<init> и другие...
        // Доступ к полям: javafx.concurrent.Task.progressUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _updateProgress(double arg0, double arg1) {
        // Байткод инструкций: 22
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.concurrent.Task.setTotalWork, javafx.concurrent.Task.setWorkDone, javafx.concurrent.Task.setProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateMessage(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.concurrent.Task.isFxApplicationThread, javafx.beans.property.StringProperty.set, java.util.concurrent.atomic.AtomicReference.getAndSet, javafx.concurrent.Task$1.<init>, javafx.concurrent.Task.runLater
        // Доступ к полям: javafx.concurrent.Task.message, javafx.concurrent.Task.messageUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateTitle(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.concurrent.Task.isFxApplicationThread, javafx.beans.property.StringProperty.set, java.util.concurrent.atomic.AtomicReference.getAndSet, javafx.concurrent.Task$2.<init>, javafx.concurrent.Task.runLater
        // Доступ к полям: javafx.concurrent.Task.title, javafx.concurrent.Task.titleUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateValue(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.concurrent.Task.isFxApplicationThread, javafx.beans.property.ObjectProperty.set, java.util.concurrent.atomic.AtomicReference.getAndSet, javafx.concurrent.Task.runLater
        // Доступ к полям: javafx.concurrent.Task.value, javafx.concurrent.Task.valueUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkThread() {
        // Байткод инструкций: 13
        // Строковые константы: "Task must only be used from th..."
        // Вызовы методов: javafx.concurrent.Task.isFxApplicationThread, java.lang.IllegalStateException.<init>
        // Доступ к полям: javafx.concurrent.Task.started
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

    private javafx.concurrent.EventHelper getEventHelper() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.concurrent.EventHelper.<init>
        // Доступ к полям: javafx.concurrent.Task.eventHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.addEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.removeEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.addEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.removeEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.setEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void fireEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.fireEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.EventDispatchChain buildEventDispatchChain(javafx.event.EventDispatchChain arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.concurrent.Task.checkThread, javafx.concurrent.Task.getEventHelper, javafx.concurrent.EventHelper.buildEventDispatchChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$updateValue$3() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.getAndSet, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.Task.value, javafx.concurrent.Task.valueUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$updateProgress$2() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.getAndSet, javafx.concurrent.Task._updateProgress
        // Доступ к полям: javafx.concurrent.Task.progressUpdate, javafx.concurrent.Task$ProgressUpdate.workDone, javafx.concurrent.Task$ProgressUpdate.totalWork
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$cancel$1() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.concurrent.Task.setState
        // Доступ к полям: javafx.concurrent.Worker$State.CANCELLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Boolean lambda$cancel$0(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.FutureTask.cancel, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
