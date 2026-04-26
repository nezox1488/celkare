package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/Animation.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Animation {

    // ========== ПОЛЯ ==========
    public static final int INDEFINITE = -1;
    private static final double EPSILON = 1.0E-12;
    private long startTime;
    private long pauseTime;
    private boolean paused;
    private final com.sun.scenario.animation.AbstractPrimaryTimer timer;
    private java.security.AccessControlContext accessCtrlCtx;
    final com.sun.scenario.animation.shared.PulseReceiver pulseReceiver;
    javafx.animation.Animation parent;
    com.sun.scenario.animation.shared.ClipEnvelope clipEnvelope;
    private boolean lastPlayedFinished;
    private boolean lastPlayedForward;
    private javafx.beans.property.DoubleProperty rate;
    private static final double DEFAULT_RATE = 1.0;
    private double oldRate;
    private javafx.beans.property.ReadOnlyDoubleProperty currentRate;
    private static final double DEFAULT_CURRENT_RATE = 0.0;
    private javafx.beans.property.ReadOnlyObjectProperty cycleDuration;
    private static final javafx.util.Duration DEFAULT_CYCLE_DURATION;
    private javafx.beans.property.ReadOnlyObjectProperty totalDuration;
    private static final javafx.util.Duration DEFAULT_TOTAL_DURATION;
    private javafx.animation.Animation$CurrentTimeProperty currentTime;
    private long currentTicks;
    private javafx.beans.property.ObjectProperty delay;
    private static final javafx.util.Duration DEFAULT_DELAY;
    private javafx.beans.property.IntegerProperty cycleCount;
    private static final int DEFAULT_CYCLE_COUNT = 1;
    private javafx.beans.property.BooleanProperty autoReverse;
    private static final boolean DEFAULT_AUTO_REVERSE = 0;
    private javafx.beans.property.ReadOnlyObjectProperty status;
    private static final javafx.animation.Animation$Status DEFAULT_STATUS;
    private javafx.beans.property.ObjectProperty onFinished;
    private static final javafx.event.EventHandler DEFAULT_ON_FINISHED;
    private javafx.collections.ObservableMap cuePoints;
    private final double targetFramerate;
    private final int resolution;
    private long lastPulse;

    // ========== МЕТОДЫ ==========

    static final boolean isNearZero(double arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 1.0E-12
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean areNearEqual(double arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.Animation.isNearZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private long now() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.nanos, com.sun.javafx.animation.TickCalculation.fromNano
        // Доступ к полям: javafx.animation.Animation.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void addPulseReceiver() {
        // Байткод инструкций: 9
        // Вызовы методов: java.security.AccessController.getContext, com.sun.scenario.animation.AbstractPrimaryTimer.addPulseReceiver
        // Доступ к полям: javafx.animation.Animation.accessCtrlCtx, javafx.animation.Animation.timer, javafx.animation.Animation.pulseReceiver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void startReceiver(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.Animation.now, javafx.animation.Animation.addPulseReceiver
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pauseReceiver() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.animation.Animation.now, com.sun.scenario.animation.AbstractPrimaryTimer.removePulseReceiver
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.pauseTime, javafx.animation.Animation.timer, javafx.animation.Animation.pulseReceiver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void resumeReceiver() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.animation.Animation.now, javafx.animation.Animation.addPulseReceiver
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.pauseTime, javafx.animation.Animation.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setRate(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.Animation.areNearEqual, javafx.animation.Animation.rateProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.Animation.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRate() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.Animation.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty rateProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.Animation$2.<init>
        // Доступ к полям: javafx.animation.Animation.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isRunningEmbedded() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.animation.Animation.isStopped, javafx.animation.Animation.isRunningEmbedded
        // Доступ к полям: javafx.animation.Animation.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final double getCurrentRate() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleProperty.get
        // Доступ к полям: javafx.animation.Animation.currentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty currentRateProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.Animation$CurrentRateProperty.<init>
        // Доступ к полям: javafx.animation.Animation.currentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setCurrentRate(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.animation.Animation.doSetCurrentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doSetCurrentRate(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.animation.Animation.areNearEqual, javafx.animation.Animation.currentRateProperty, javafx.animation.Animation$CurrentRateProperty.set
        // Доступ к полям: javafx.animation.Animation.currentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setCycleDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Cycle duration cannot be negat..."
        // Вызовы методов: javafx.util.Duration.equals, javafx.util.Duration.lessThan, java.lang.IllegalArgumentException.<init>, javafx.animation.Animation.cycleDurationProperty, javafx.animation.Animation$AnimationReadOnlyProperty.set
        // Доступ к полям: javafx.animation.Animation.cycleDuration, javafx.animation.Animation.DEFAULT_CYCLE_DURATION, javafx.util.Duration.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getCycleDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectProperty.get
        // Доступ к полям: javafx.animation.Animation.cycleDuration, javafx.animation.Animation.DEFAULT_CYCLE_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty cycleDurationProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "cycleDuration"
        // Вызовы методов: javafx.animation.Animation$AnimationReadOnlyProperty.<init>
        // Доступ к полям: javafx.animation.Animation.cycleDuration, javafx.animation.Animation.DEFAULT_CYCLE_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.util.Duration getTotalDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectProperty.get
        // Доступ к полям: javafx.animation.Animation.totalDuration, javafx.animation.Animation.DEFAULT_TOTAL_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty totalDurationProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "totalDuration"
        // Вызовы методов: javafx.animation.Animation$AnimationReadOnlyProperty.<init>
        // Доступ к полям: javafx.animation.Animation.totalDuration, javafx.animation.Animation.DEFAULT_TOTAL_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateTotalDuration() {
        // Байткод инструкций: 65
        // Вызовы методов: javafx.animation.Animation.getCycleCount, javafx.animation.Animation.getCycleDuration, javafx.util.Duration.equals, javafx.util.Duration.multiply, javafx.animation.Animation.totalDurationProperty и другие...
        // Доступ к полям: javafx.util.Duration.ZERO, javafx.util.Duration.INDEFINITE, javafx.animation.Animation.totalDuration, javafx.animation.Animation.DEFAULT_TOTAL_DURATION, javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getCurrentTime() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.animation.TickCalculation.toDuration
        // Доступ к полям: javafx.animation.Animation.currentTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty currentTimeProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.Animation$CurrentTimeProperty.<init>
        // Доступ к полям: javafx.animation.Animation.currentTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDelay(javafx.util.Duration arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.util.Duration.equals, javafx.animation.Animation.delayProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.Animation.delay, javafx.animation.Animation.DEFAULT_DELAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDelay() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.Animation.delay, javafx.animation.Animation.DEFAULT_DELAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty delayProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.Animation$3.<init>
        // Доступ к полям: javafx.animation.Animation.delay, javafx.animation.Animation.DEFAULT_DELAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCycleCount(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.Animation.cycleCountProperty, javafx.beans.property.IntegerProperty.set
        // Доступ к полям: javafx.animation.Animation.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getCycleCount() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.animation.Animation.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty cycleCountProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.Animation$4.<init>
        // Доступ к полям: javafx.animation.Animation.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAutoReverse(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.Animation.autoReverseProperty, javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.animation.Animation.autoReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isAutoReverse() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.animation.Animation.autoReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty autoReverseProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.Animation$5.<init>
        // Доступ к полям: javafx.animation.Animation.autoReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setStatus(javafx.animation.Animation$Status arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.animation.Animation$Status.equals, javafx.animation.Animation.statusProperty, javafx.animation.Animation$AnimationReadOnlyProperty.set
        // Доступ к полям: javafx.animation.Animation.status, javafx.animation.Animation.DEFAULT_STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.animation.Animation$Status getStatus() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectProperty.get
        // Доступ к полям: javafx.animation.Animation.status, javafx.animation.Animation.DEFAULT_STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty statusProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "status"
        // Вызовы методов: javafx.animation.Animation$AnimationReadOnlyProperty.<init>
        // Доступ к полям: javafx.animation.Animation.status, javafx.animation.Animation$Status.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isStopped() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.animation.Animation.getStatus
        // Доступ к полям: javafx.animation.Animation$Status.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isPaused() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.animation.Animation.getStatus
        // Доступ к полям: javafx.animation.Animation$Status.PAUSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isRunning() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.animation.Animation.getStatus
        // Доступ к полям: javafx.animation.Animation$Status.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setOnFinished(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.Animation.onFinishedProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.Animation.onFinished, javafx.animation.Animation.DEFAULT_ON_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnFinished() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.Animation.onFinished, javafx.animation.Animation.DEFAULT_ON_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onFinishedProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.Animation$6.<init>
        // Доступ к полям: javafx.animation.Animation.onFinished, javafx.animation.Animation.DEFAULT_ON_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableMap getCuePoints() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.collections.FXCollections.observableHashMap
        // Доступ к полям: javafx.animation.Animation.cuePoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void jumpTo(javafx.util.Duration arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Time needs to be specified", "The time is invalid", "Cannot jump when embedded in a..."
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.util.Duration.isUnknown, java.lang.IllegalArgumentException.<init>, java.lang.IllegalStateException.<init>, javafx.util.Duration.isIndefinite и другие...
        // Доступ к полям: javafx.animation.Animation.parent, javafx.animation.Animation.lastPlayedFinished, javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void jumpTo(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "CuePoint needs to be specified", "start", "end"
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.String.equalsIgnoreCase, javafx.animation.Animation.jumpTo, javafx.animation.Animation.getTotalDuration, javafx.animation.Animation.getCuePoints
        // Доступ к полям: javafx.util.Duration.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playFrom(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.animation.Animation.jumpTo, javafx.animation.Animation.play
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playFrom(javafx.util.Duration arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.animation.Animation.jumpTo, javafx.animation.Animation.play
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playFromStart() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.Animation.stop, javafx.animation.Animation.getRate, java.lang.Math.abs, javafx.animation.Animation.setRate, javafx.animation.Animation.jumpTo
        // Доступ к полям: javafx.util.Duration.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void play() {
        // Байткод инструкций: 72
        // Строковые константы: "Cannot start when embedded in ..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, javafx.animation.Animation.getStatus, javafx.animation.Animation$Status.ordinal, javafx.animation.Animation.startable, javafx.animation.Animation.getRate и другие...
        // Доступ к полям: javafx.animation.Animation.parent, javafx.animation.Animation$7.$SwitchMap$javafx$animation$Animation$Status, javafx.animation.Animation.lastPlayedFinished, javafx.util.Duration.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doStart(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.animation.Animation.sync, javafx.animation.Animation.setStatus, com.sun.scenario.animation.shared.ClipEnvelope.start, com.sun.scenario.animation.shared.ClipEnvelope.getCurrentRate, javafx.animation.Animation.doSetCurrentRate
        // Доступ к полям: javafx.animation.Animation$Status.RUNNING, javafx.animation.Animation.clipEnvelope, javafx.animation.Animation.lastPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doResume() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.animation.Animation.setStatus, javafx.animation.Animation.getRate, javafx.animation.Animation.doSetCurrentRate
        // Доступ к полям: javafx.animation.Animation$Status.RUNNING, javafx.animation.Animation.lastPlayedForward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 25
        // Строковые константы: "Cannot stop when embedded in a..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, javafx.animation.Animation.isStopped, com.sun.scenario.animation.shared.ClipEnvelope.abortCurrentPulse, javafx.animation.Animation.doStop, javafx.animation.Animation.jumpTo
        // Доступ к полям: javafx.animation.Animation.parent, javafx.animation.Animation.clipEnvelope, javafx.util.Duration.ZERO, javafx.animation.Animation.lastPlayedFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doStop() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.removePulseReceiver, javafx.animation.Animation.setStatus, javafx.animation.Animation.doSetCurrentRate
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.timer, javafx.animation.Animation.pulseReceiver, javafx.animation.Animation$Status.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pause() {
        // Байткод инструкций: 21
        // Строковые константы: "Cannot pause when embedded in ..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, javafx.animation.Animation.isRunning, com.sun.scenario.animation.shared.ClipEnvelope.abortCurrentPulse, javafx.animation.Animation.pauseReceiver, javafx.animation.Animation.doPause
        // Доступ к полям: javafx.animation.Animation.parent, javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doPause() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.animation.Animation.getCurrentRate, javafx.animation.Animation.isNearZero, javafx.animation.Animation.getRate, javafx.animation.Animation.areNearEqual, javafx.animation.Animation.doSetCurrentRate
        // Доступ к полям: javafx.animation.Animation.lastPlayedForward, javafx.animation.Animation$Status.PAUSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void finished() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.animation.Animation.doStop, javafx.animation.Animation.getOnFinished, javafx.animation.Animation.runHandler
        // Доступ к полям: javafx.animation.Animation.lastPlayedFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runHandler(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.event.ActionEvent.<init>, javafx.event.EventHandler.handle, java.lang.Thread.currentThread, java.lang.Thread.getUncaughtExceptionHandler, java.lang.Thread$UncaughtExceptionHandler.uncaughtException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTargetFramerate() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.animation.Animation.targetFramerate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected Animation(double arg0) {
        // Байткод инструкций: 47
        // Числовые константы: 6000.0
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Animation$1.<init>, java.lang.Math.round, java.lang.Math.max, com.sun.scenario.animation.shared.ClipEnvelope.create
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.accessCtrlCtx, javafx.animation.Animation.pulseReceiver, javafx.animation.Animation.parent, javafx.animation.Animation.lastPlayedFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Animation() {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Animation$1.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer, com.sun.scenario.animation.AbstractPrimaryTimer.getDefaultResolution
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.accessCtrlCtx, javafx.animation.Animation.pulseReceiver, javafx.animation.Animation.parent, javafx.animation.Animation.lastPlayedFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Animation(com.sun.scenario.animation.AbstractPrimaryTimer arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Animation$1.<init>, com.sun.scenario.animation.AbstractPrimaryTimer.getDefaultResolution, com.sun.scenario.animation.shared.ClipEnvelope.create
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.accessCtrlCtx, javafx.animation.Animation.pulseReceiver, javafx.animation.Animation.parent, javafx.animation.Animation.lastPlayedFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Animation(com.sun.scenario.animation.AbstractPrimaryTimer arg0, com.sun.scenario.animation.shared.ClipEnvelope arg1, int arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Animation$1.<init>
        // Доступ к полям: javafx.animation.Animation.paused, javafx.animation.Animation.accessCtrlCtx, javafx.animation.Animation.pulseReceiver, javafx.animation.Animation.parent, javafx.animation.Animation.lastPlayedFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.animation.Animation.getCycleDuration, com.sun.javafx.animation.TickCalculation.fromDuration, com.sun.scenario.animation.shared.ClipEnvelope.wasSynched
        // Доступ к полям: javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.animation.shared.ClipEnvelope.wasSynched, javafx.animation.Animation.syncClipEnvelope
        // Доступ к полям: javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncClipEnvelope() {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.animation.Animation.getCycleCount, com.sun.scenario.animation.shared.ClipEnvelope.setCycleCount, javafx.animation.Animation.getCycleDuration, com.sun.scenario.animation.shared.ClipEnvelope.setCycleDuration, javafx.animation.Animation.isAutoReverse
        // Доступ к полям: javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doTimePulse(long arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.scenario.animation.shared.ClipEnvelope.timePulse
        // Доступ к полям: javafx.animation.Animation.resolution, javafx.animation.Animation.clipEnvelope, javafx.animation.Animation.lastPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void doPlayTo(long arg0, long arg1);

    abstract void doJumpTo(long arg0, long arg1, boolean arg2);

    void setCurrentTicks(long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.animation.Animation$CurrentTimeProperty.fireValueChangedEvent
        // Доступ к полям: javafx.animation.Animation.currentTicks, javafx.animation.Animation.currentTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
