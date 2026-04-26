package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/TimelineClipCore.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TimelineClipCore {

    // ========== ПОЛЯ ==========
    private static final int UNDEFINED_KEYFRAME = -1;
    private static final java.util.Comparator KEY_FRAME_COMPARATOR;
    javafx.animation.Timeline timeline;
    private javafx.animation.KeyFrame[] keyFrames;
    private long[] keyFrameTicks;
    private boolean canSkipFrames;
    private com.sun.scenario.animation.shared.ClipInterpolator clipInterpolator;
    private boolean aborted;
    private int lastKF;
    private long curTicks;

    // ========== МЕТОДЫ ==========

    public TimelineClipCore(javafx.animation.Timeline arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, com.sun.scenario.animation.shared.ClipInterpolator.create
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.keyFrames, com.sun.scenario.animation.shared.TimelineClipCore.keyFrameTicks, com.sun.scenario.animation.shared.TimelineClipCore.canSkipFrames, com.sun.scenario.animation.shared.TimelineClipCore.aborted, com.sun.scenario.animation.shared.TimelineClipCore.lastKF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.util.Duration setKeyFrames(java.util.Collection arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.util.Collection.size, java.util.Collection.toArray, java.util.Arrays.sort, javafx.animation.KeyFrame.getTime, com.sun.javafx.animation.TickCalculation.fromDuration и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.KEY_FRAME_COMPARATOR, com.sun.scenario.animation.shared.TimelineClipCore.canSkipFrames, com.sun.scenario.animation.shared.TimelineClipCore.keyFrames, com.sun.scenario.animation.shared.TimelineClipCore.keyFrameTicks, com.sun.scenario.animation.shared.TimelineClipCore.clipInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void notifyCurrentRateChanged() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.animation.Timeline.getStatus, com.sun.scenario.animation.shared.TimelineClipCore.clearLastKeyFrame
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.timeline, javafx.animation.Animation$Status.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abort() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.aborted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearLastKeyFrame() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.lastKF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void jumpTo(long arg0, boolean arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.animation.Timeline.getStatus, com.sun.scenario.animation.shared.ClipInterpolator.validate, com.sun.scenario.animation.shared.ClipInterpolator.interpolate
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.lastKF, com.sun.scenario.animation.shared.TimelineClipCore.curTicks, com.sun.scenario.animation.shared.TimelineClipCore.timeline, javafx.animation.Animation$Status.STOPPED, com.sun.scenario.animation.shared.TimelineClipCore.clipInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.scenario.animation.shared.TimelineClipCore.clearLastKeyFrame, com.sun.scenario.animation.shared.ClipInterpolator.validate, com.sun.scenario.animation.shared.ClipInterpolator.interpolate
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.clipInterpolator, com.sun.scenario.animation.shared.TimelineClipCore.curTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playTo(long arg0) {
        // Байткод инструкций: 201
        // Вызовы методов: com.sun.scenario.animation.shared.TimelineClipCore.clearLastKeyFrame, com.sun.scenario.animation.shared.TimelineClipCore.setTime, com.sun.scenario.animation.shared.ClipInterpolator.interpolate, com.sun.scenario.animation.shared.TimelineClipCore.visitKeyFrame, javafx.animation.KeyFrame.getOnFinished и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.canSkipFrames, com.sun.scenario.animation.shared.TimelineClipCore.clipInterpolator, com.sun.scenario.animation.shared.TimelineClipCore.aborted, com.sun.scenario.animation.shared.TimelineClipCore.curTicks, com.sun.scenario.animation.shared.TimelineClipCore.lastKF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setTime(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.animation.shared.AnimationAccessor.getDefault, com.sun.scenario.animation.shared.AnimationAccessor.setCurrentTicks
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.curTicks, com.sun.scenario.animation.shared.TimelineClipCore.timeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void visitKeyFrame(int arg0, long arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.animation.KeyFrame.getOnFinished, com.sun.scenario.animation.shared.TimelineClipCore.setTime, com.sun.scenario.animation.shared.ClipInterpolator.interpolate, javafx.event.ActionEvent.<init>, javafx.event.EventHandler.handle
        // Доступ к полям: com.sun.scenario.animation.shared.TimelineClipCore.lastKF, com.sun.scenario.animation.shared.TimelineClipCore.keyFrames, com.sun.scenario.animation.shared.TimelineClipCore.clipInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$static$0(javafx.animation.KeyFrame arg0, javafx.animation.KeyFrame arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.animation.KeyFrame.getTime, javafx.util.Duration.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
