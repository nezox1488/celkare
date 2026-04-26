package javafx.concurrent;

// Декомпилировано с демаппингом из: javafx/concurrent/ScheduledService.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ScheduledService extends javafx.concurrent.Service {

    // ========== ПОЛЯ ==========
    public static final javafx.util.Callback EXPONENTIAL_BACKOFF_STRATEGY;
    public static final javafx.util.Callback LOGARITHMIC_BACKOFF_STRATEGY;
    public static final javafx.util.Callback LINEAR_BACKOFF_STRATEGY;
    private static final java.util.Timer DELAY_TIMER;
    private javafx.beans.property.ObjectProperty delay;
    private javafx.beans.property.ObjectProperty period;
    private javafx.beans.property.ObjectProperty backoffStrategy;
    private javafx.beans.property.BooleanProperty restartOnFailure;
    private javafx.beans.property.IntegerProperty maximumFailureCount;
    private javafx.beans.property.ReadOnlyIntegerWrapper currentFailureCount;
    private javafx.beans.property.ReadOnlyObjectWrapper cumulativePeriod;
    private javafx.beans.property.ObjectProperty maximumCumulativePeriod;
    private javafx.beans.property.ReadOnlyObjectWrapper lastValue;
    private long lastRunTime;
    private boolean freshStart;
    private java.util.TimerTask delayTask;
    private boolean stop;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ScheduledService() {
        // Байткод инструкций: 87
        // Строковые константы: "delay", "period", "backoffStrategy" и еще 6
        // Числовые константы: 2147483647
        // Вызовы методов: javafx.concurrent.Service.<init>, javafx.beans.property.SimpleObjectProperty.<init>, javafx.beans.property.SimpleBooleanProperty.<init>, javafx.beans.property.SimpleIntegerProperty.<init>, javafx.beans.property.ReadOnlyIntegerWrapper.<init> и другие...
        // Доступ к полям: javafx.util.Duration.ZERO, javafx.concurrent.ScheduledService.delay, javafx.concurrent.ScheduledService.period, javafx.concurrent.ScheduledService.LOGARITHMIC_BACKOFF_STRATEGY, javafx.concurrent.ScheduledService.backoffStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDelay() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.ScheduledService.delay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDelay(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.ScheduledService.delay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty delayProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.ScheduledService.delay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.util.Duration getPeriod() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.ScheduledService.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPeriod(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.ScheduledService.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty periodProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.ScheduledService.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.util.Callback getBackoffStrategy() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.ScheduledService.backoffStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBackoffStrategy(javafx.util.Callback arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.ScheduledService.backoffStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty backoffStrategyProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.ScheduledService.backoffStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean getRestartOnFailure() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.concurrent.ScheduledService.restartOnFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRestartOnFailure(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.concurrent.ScheduledService.restartOnFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.BooleanProperty restartOnFailureProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.ScheduledService.restartOnFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getMaximumFailureCount() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.concurrent.ScheduledService.maximumFailureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setMaximumFailureCount(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.IntegerProperty.set
        // Доступ к полям: javafx.concurrent.ScheduledService.maximumFailureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.IntegerProperty maximumFailureCountProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.ScheduledService.maximumFailureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getCurrentFailureCount() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyIntegerWrapper.get
        // Доступ к полям: javafx.concurrent.ScheduledService.currentFailureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.ReadOnlyIntegerProperty currentFailureCountProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyIntegerWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.concurrent.ScheduledService.currentFailureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setCurrentFailureCount(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ReadOnlyIntegerWrapper.set
        // Доступ к полям: javafx.concurrent.ScheduledService.currentFailureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getCumulativePeriod() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.concurrent.ScheduledService.cumulativePeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty cumulativePeriodProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.concurrent.ScheduledService.cumulativePeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setCumulativePeriod(javafx.util.Duration arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.util.Duration.toMillis, javafx.beans.property.ObjectProperty.get, javafx.util.Duration.isUnknown, javafx.util.Duration.isIndefinite, javafx.util.Duration.greaterThan и другие...
        // Доступ к полям: javafx.util.Duration.ZERO, javafx.concurrent.ScheduledService.maximumCumulativePeriod, javafx.concurrent.ScheduledService.cumulativePeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getMaximumCumulativePeriod() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.ScheduledService.maximumCumulativePeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMaximumCumulativePeriod(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.ScheduledService.maximumCumulativePeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty maximumCumulativePeriodProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.ScheduledService.maximumCumulativePeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getLastValue() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.concurrent.ScheduledService.lastValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty lastValueProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.concurrent.ScheduledService.lastValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void executeTask(javafx.concurrent.Task arg0) {
        // Байткод инструкций: 98
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.concurrent.ScheduledService.checkThread, javafx.concurrent.ScheduledService.getPeriod, javafx.concurrent.ScheduledService.setCumulativePeriod, javafx.concurrent.ScheduledService.getDelay и другие...
        // Доступ к полям: javafx.concurrent.ScheduledService.$assertionsDisabled, javafx.concurrent.ScheduledService.freshStart, javafx.concurrent.ScheduledService.delayTask, javafx.concurrent.ScheduledService.lastRunTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void succeeded() {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.concurrent.Service.succeeded, javafx.concurrent.ScheduledService.getValue, javafx.beans.property.ReadOnlyObjectWrapper.set, javafx.concurrent.ScheduledService.getPeriod, javafx.concurrent.ScheduledService.setCumulativePeriod
        // Доступ к полям: javafx.concurrent.ScheduledService.lastValue, javafx.concurrent.ScheduledService.stop, javafx.concurrent.ScheduledService.$assertionsDisabled, javafx.concurrent.ScheduledService.freshStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void failed() {
        // Байткод инструкций: 56
        // Вызовы методов: javafx.concurrent.Service.failed, java.lang.AssertionError.<init>, javafx.concurrent.ScheduledService.getCurrentFailureCount, javafx.concurrent.ScheduledService.setCurrentFailureCount, javafx.concurrent.ScheduledService.getRestartOnFailure и другие...
        // Доступ к полям: javafx.concurrent.ScheduledService.$assertionsDisabled, javafx.concurrent.ScheduledService.delayTask, javafx.concurrent.ScheduledService.freshStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.concurrent.Service.reset, javafx.concurrent.ScheduledService.getPeriod, javafx.concurrent.ScheduledService.setCumulativePeriod, javafx.beans.property.ReadOnlyObjectWrapper.set, javafx.concurrent.ScheduledService.setCurrentFailureCount
        // Доступ к полям: javafx.concurrent.ScheduledService.stop, javafx.concurrent.ScheduledService.lastValue, javafx.concurrent.ScheduledService.lastRunTime, javafx.concurrent.ScheduledService.freshStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.concurrent.Service.cancel, java.util.TimerTask.cancel
        // Доступ к полям: javafx.concurrent.ScheduledService.stop, javafx.concurrent.ScheduledService.delayTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void schedule(java.util.TimerTask arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Timer.schedule
        // Доступ к полям: javafx.concurrent.ScheduledService.DELAY_TIMER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isFreshStart() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.ScheduledService.freshStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    long clock() {
        // Байткод инструкций: 2
        // Вызовы методов: java.lang.System.currentTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void superReset() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.concurrent.Service.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.TimerTask createTimerTask(javafx.concurrent.Task arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.concurrent.ScheduledService$4.<init>
        // Доступ к полям: javafx.concurrent.ScheduledService.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void executeTaskNow(javafx.concurrent.Task arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.concurrent.ScheduledService.clock, javafx.concurrent.Service.executeTask
        // Доступ к полям: javafx.concurrent.ScheduledService.$assertionsDisabled, javafx.concurrent.ScheduledService.lastRunTime, javafx.concurrent.ScheduledService.freshStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double normalize(javafx.util.Duration arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.util.Duration.isUnknown, javafx.util.Duration.isIndefinite, javafx.util.Duration.toMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
