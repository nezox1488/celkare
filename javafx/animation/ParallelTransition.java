package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/ParallelTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ParallelTransition extends javafx.animation.Transition {

    // ========== ПОЛЯ ==========
    private static final javafx.animation.Animation[] EMPTY_ANIMATION_ARRAY;
    private static final double EPSILON = 1.0E-12;
    private javafx.animation.Animation[] cachedChildren;
    private long[] durations;
    private long[] delays;
    private double[] rates;
    private long[] offsetTicks;
    private boolean[] forceChildSync;
    private long oldTicks;
    private long cycleTime;
    private boolean childrenChanged;
    private boolean toggledRate;
    private final javafx.beans.InvalidationListener childrenListener;
    private final javafx.beans.value.ChangeListener rateListener;
    private javafx.beans.property.ObjectProperty node;
    private static final javafx.scene.Node DEFAULT_NODE;
    private final java.util.Set childrenSet;
    private final javafx.collections.ObservableList children;

    // ========== МЕТОДЫ ==========

    public final void setNode(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.ParallelTransition.nodeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.ParallelTransition.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.ParallelTransition.node, javafx.animation.ParallelTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "node"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.ParallelTransition.node, javafx.animation.ParallelTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean checkCycle(javafx.animation.Animation arg0, javafx.animation.Animation arg1) {
        // Байткод инструкций: 19
        // Доступ к полям: javafx.animation.Animation.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.collections.ObservableList getChildren() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.animation.ParallelTransition.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ParallelTransition(javafx.scene.Node arg0, javafx.animation.Animation[] arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.ParallelTransition$1.<init>, java.util.HashSet.<init>, javafx.animation.ParallelTransition$2.<init>, javafx.animation.ParallelTransition$3.<init>
        // Доступ к полям: javafx.animation.ParallelTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.ParallelTransition.cachedChildren, javafx.animation.ParallelTransition.childrenChanged, javafx.animation.ParallelTransition.childrenListener, javafx.animation.ParallelTransition.rateListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParallelTransition(javafx.animation.Animation[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.ParallelTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParallelTransition(javafx.scene.Node arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.ParallelTransition$1.<init>, java.util.HashSet.<init>, javafx.animation.ParallelTransition$2.<init>, javafx.animation.ParallelTransition$3.<init>
        // Доступ к полям: javafx.animation.ParallelTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.ParallelTransition.cachedChildren, javafx.animation.ParallelTransition.childrenChanged, javafx.animation.ParallelTransition.childrenListener, javafx.animation.ParallelTransition.rateListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParallelTransition() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.ParallelTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ParallelTransition(com.sun.scenario.animation.AbstractPrimaryTimer arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.ParallelTransition$1.<init>, java.util.HashSet.<init>, javafx.animation.ParallelTransition$2.<init>, javafx.animation.ParallelTransition$3.<init>
        // Доступ к полям: javafx.animation.ParallelTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.ParallelTransition.cachedChildren, javafx.animation.ParallelTransition.childrenChanged, javafx.animation.ParallelTransition.childrenListener, javafx.animation.ParallelTransition.rateListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javafx.scene.Node getParentTargetNode() {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.animation.ParallelTransition.getNode, javafx.animation.Transition.getParentTargetNode
        // Доступ к полям: javafx.animation.ParallelTransition.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.util.Duration computeCycleDuration() {
        // Байткод инструкций: 54
        // Числовые константы: 1.0E-12
        // Вызовы методов: javafx.animation.ParallelTransition.getChildren, javafx.collections.ObservableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.animation.Animation.getRate и другие...
        // Доступ к полям: javafx.util.Duration.ZERO, javafx.util.Duration.INDEFINITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double calculateFraction(long arg0, long arg1) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean startChild(javafx.animation.Animation arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.animation.Animation.startable, javafx.animation.ParallelTransition.getCurrentRate, java.lang.Math.signum, com.sun.scenario.animation.shared.ClipEnvelope.setRate, javafx.animation.Animation.doStart
        // Доступ к полям: javafx.animation.ParallelTransition.forceChildSync, javafx.animation.Animation.clipEnvelope, javafx.animation.ParallelTransition.rates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 152
        // Числовые константы: 1.0E-12
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.ParallelTransition.getChildren, javafx.collections.ObservableList.toArray, javafx.animation.Animation.getRate, java.lang.Math.abs и другие...
        // Доступ к полям: javafx.animation.ParallelTransition.childrenChanged, javafx.animation.ParallelTransition.durations, javafx.animation.ParallelTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.ParallelTransition.cachedChildren, javafx.animation.ParallelTransition.delays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doPause() {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.animation.Transition.doPause, javafx.animation.Animation.getStatus, javafx.animation.Animation.doPause
        // Доступ к полям: javafx.animation.ParallelTransition.cachedChildren, javafx.animation.Animation$Status.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doResume() {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.animation.Transition.doResume, javafx.animation.Animation.getStatus, javafx.animation.Animation.doResume, javafx.animation.ParallelTransition.getCurrentRate, java.lang.Math.signum
        // Доступ к полям: javafx.animation.ParallelTransition.cachedChildren, javafx.animation.Animation$Status.PAUSED, javafx.animation.Animation.clipEnvelope, javafx.animation.ParallelTransition.rates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doStart(boolean arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.animation.Transition.doStart, javafx.animation.ParallelTransition.rateProperty, javafx.beans.property.DoubleProperty.addListener, javafx.animation.ParallelTransition.getCurrentRate, javafx.animation.ParallelTransition.getCurrentTime и другие...
        // Доступ к полям: javafx.animation.ParallelTransition.toggledRate, javafx.animation.ParallelTransition.rateListener, javafx.animation.ParallelTransition.cycleTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doStop() {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.animation.Transition.doStop, javafx.animation.Animation.getStatus, javafx.animation.Animation.doStop, javafx.animation.ParallelTransition.computeCycleDuration, javafx.animation.ParallelTransition.setCycleDuration
        // Доступ к полям: javafx.animation.ParallelTransition.cachedChildren, javafx.animation.Animation$Status.STOPPED, javafx.animation.ParallelTransition.childrenChanged, javafx.animation.ParallelTransition.rateListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doPlayTo(long arg0, long arg1) {
        // Байткод инструкций: 401
        // Числовые константы: 2
        // Вызовы методов: javafx.animation.ParallelTransition.setCurrentTicks, javafx.animation.ParallelTransition.calculateFraction, javafx.animation.ParallelTransition.getCachedInterpolator, javafx.animation.Interpolator.interpolate, java.lang.Math.min и другие...
        // Доступ к полям: javafx.animation.ParallelTransition.toggledRate, javafx.animation.ParallelTransition.cachedChildren, javafx.animation.Animation$Status.RUNNING, javafx.animation.ParallelTransition.offsetTicks, javafx.animation.ParallelTransition.durations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doJumpTo(long arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 269
        // Вызовы методов: javafx.animation.ParallelTransition.setCurrentTicks, javafx.animation.ParallelTransition.getStatus, javafx.animation.ParallelTransition.sync, javafx.animation.ParallelTransition.calculateFraction, javafx.animation.ParallelTransition.getCachedInterpolator и другие...
        // Доступ к полям: javafx.animation.Animation$Status.STOPPED, javafx.animation.ParallelTransition.cachedChildren, javafx.animation.ParallelTransition.delays, javafx.animation.ParallelTransition.offsetTicks, javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolate(double arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void jumpToEnd() {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.animation.Animation.sync, javafx.animation.Animation.doJumpTo
        // Доступ к полям: javafx.animation.ParallelTransition.cachedChildren, javafx.animation.ParallelTransition.forceChildSync, javafx.animation.ParallelTransition.durations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void jumpToStart() {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.animation.Animation.sync, javafx.animation.Animation.doJumpTo
        // Доступ к полям: javafx.animation.ParallelTransition.cachedChildren, javafx.animation.ParallelTransition.forceChildSync, javafx.animation.ParallelTransition.durations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.ParallelTransition.getStatus, javafx.animation.ParallelTransition.computeCycleDuration, javafx.animation.ParallelTransition.setCycleDuration
        // Доступ к полям: javafx.animation.ParallelTransition.childrenChanged, javafx.animation.Animation$Status.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
