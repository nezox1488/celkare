package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/SequentialTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class SequentialTransition extends javafx.animation.Transition {

    // ========== ПОЛЯ ==========
    private static final javafx.animation.Animation[] EMPTY_ANIMATION_ARRAY;
    private static final int BEFORE = -1;
    private static final double EPSILON = 1.0E-12;
    private javafx.animation.Animation[] cachedChildren;
    private long[] startTimes;
    private long[] durations;
    private long[] delays;
    private double[] rates;
    private boolean[] forceChildSync;
    private int end;
    private int curIndex;
    private long oldTicks;
    private long offsetTicks;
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
        // Вызовы методов: javafx.animation.SequentialTransition.nodeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.SequentialTransition.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.SequentialTransition.node, javafx.animation.SequentialTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "node"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.SequentialTransition.node, javafx.animation.SequentialTransition.DEFAULT_NODE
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
        // Доступ к полям: javafx.animation.SequentialTransition.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SequentialTransition(javafx.scene.Node arg0, javafx.animation.Animation[] arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.SequentialTransition$1.<init>, java.util.HashSet.<init>, javafx.animation.SequentialTransition$2.<init>, javafx.animation.SequentialTransition$3.<init> и другие...
        // Доступ к полям: javafx.animation.SequentialTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.oldTicks, javafx.animation.SequentialTransition.childrenChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SequentialTransition(javafx.animation.Animation[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.SequentialTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SequentialTransition(javafx.scene.Node arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.SequentialTransition$1.<init>, java.util.HashSet.<init>, javafx.animation.SequentialTransition$2.<init>, javafx.animation.SequentialTransition$3.<init>
        // Доступ к полям: javafx.animation.SequentialTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.oldTicks, javafx.animation.SequentialTransition.childrenChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SequentialTransition() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.SequentialTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SequentialTransition(com.sun.scenario.animation.AbstractPrimaryTimer arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.SequentialTransition$1.<init>, java.util.HashSet.<init>, javafx.animation.SequentialTransition$2.<init>, javafx.animation.SequentialTransition$3.<init>
        // Доступ к полям: javafx.animation.SequentialTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.oldTicks, javafx.animation.SequentialTransition.childrenChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javafx.scene.Node getParentTargetNode() {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.animation.SequentialTransition.getNode, javafx.animation.Transition.getParentTargetNode
        // Доступ к полям: javafx.animation.SequentialTransition.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.util.Duration computeCycleDuration() {
        // Байткод инструкций: 48
        // Числовые константы: 1.0E-12
        // Вызовы методов: javafx.animation.SequentialTransition.getChildren, javafx.collections.ObservableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.animation.Animation.getDelay
        // Доступ к полям: javafx.util.Duration.ZERO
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

    private int findNewIndex(long arg0) {
        // Байткод инструкций: 105
        // Вызовы методов: java.util.Arrays.binarySearch и другие...
        // Доступ к полям: javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.startTimes, javafx.animation.SequentialTransition.oldTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 192
        // Числовые константы: 1.0E-12, 9223372036854775807, 9223372036854775807, 9223372036854775807, 9223372036854775807
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.SequentialTransition.getChildren, javafx.collections.ObservableList.toArray, javafx.animation.Animation.getRate, java.lang.Math.abs и другие...
        // Доступ к полям: javafx.animation.SequentialTransition.childrenChanged, javafx.animation.SequentialTransition.startTimes, javafx.animation.SequentialTransition.EMPTY_ANIMATION_ARRAY, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doStart(boolean arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.animation.Transition.doStart, javafx.animation.SequentialTransition.rateProperty, javafx.beans.property.DoubleProperty.addListener, javafx.animation.SequentialTransition.getCurrentRate, javafx.animation.SequentialTransition.getCurrentTime и другие...
        // Доступ к полям: javafx.animation.SequentialTransition.toggledRate, javafx.animation.SequentialTransition.rateListener, javafx.animation.SequentialTransition.offsetTicks, javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.curIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doPause() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.animation.Transition.doPause, javafx.animation.Animation.getStatus, javafx.animation.Animation.doPause
        // Доступ к полям: javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.Animation$Status.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doResume() {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.animation.Transition.doResume, javafx.animation.Animation.getStatus, javafx.animation.Animation.doResume, javafx.animation.SequentialTransition.getCurrentRate, java.lang.Math.signum
        // Доступ к полям: javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.Animation$Status.PAUSED, javafx.animation.Animation.clipEnvelope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doStop() {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.animation.Transition.doStop, javafx.animation.Animation.getStatus, javafx.animation.Animation.doStop, javafx.animation.SequentialTransition.computeCycleDuration, javafx.animation.SequentialTransition.setCycleDuration
        // Доступ к полям: javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.Animation$Status.STOPPED, javafx.animation.SequentialTransition.childrenChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean startChild(javafx.animation.Animation arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.animation.Animation.startable, javafx.animation.SequentialTransition.getCurrentRate, java.lang.Math.signum, com.sun.scenario.animation.shared.ClipEnvelope.setRate, javafx.animation.Animation.doStart
        // Доступ к полям: javafx.animation.SequentialTransition.forceChildSync, javafx.animation.Animation.clipEnvelope, javafx.animation.SequentialTransition.rates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void doPlayTo(long arg0, long arg1) {
        // Байткод инструкций: 883
        // Числовые константы: 2
        // Вызовы методов: javafx.animation.SequentialTransition.setCurrentTicks, javafx.animation.SequentialTransition.calculateFraction, javafx.animation.SequentialTransition.getCachedInterpolator, javafx.animation.Interpolator.interpolate, java.lang.Math.min и другие...
        // Доступ к полям: javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.toggledRate, javafx.animation.Animation$Status.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doJumpTo(long arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 302
        // Вызовы методов: javafx.animation.SequentialTransition.setCurrentTicks, javafx.animation.SequentialTransition.getStatus, javafx.animation.SequentialTransition.sync, javafx.animation.SequentialTransition.calculateFraction, javafx.animation.SequentialTransition.getCachedInterpolator и другие...
        // Доступ к полям: javafx.animation.Animation$Status.STOPPED, javafx.animation.SequentialTransition.curIndex, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.startTimes, javafx.animation.SequentialTransition.delays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void jumpToEnd() {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.animation.Animation.sync, javafx.animation.Animation.doJumpTo
        // Доступ к полям: javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.forceChildSync, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.durations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void jumpToBefore() {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.animation.Animation.sync, javafx.animation.Animation.doJumpTo
        // Доступ к полям: javafx.animation.SequentialTransition.end, javafx.animation.SequentialTransition.forceChildSync, javafx.animation.SequentialTransition.cachedChildren, javafx.animation.SequentialTransition.durations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolate(double arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.SequentialTransition.getStatus, javafx.animation.SequentialTransition.computeCycleDuration, javafx.animation.SequentialTransition.setCycleDuration
        // Доступ к полям: javafx.animation.SequentialTransition.childrenChanged, javafx.animation.Animation$Status.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
