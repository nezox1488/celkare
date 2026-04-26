package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/Timeline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Timeline extends javafx.animation.Animation {

    // ========== ПОЛЯ ==========
    final com.sun.scenario.animation.shared.TimelineClipCore clipCore;
    private final javafx.collections.ObservableList keyFrames;

    // ========== МЕТОДЫ ==========

    public final javafx.collections.ObservableList getKeyFrames() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.animation.Timeline.keyFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Timeline(double arg0, javafx.animation.KeyFrame[] arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.animation.Animation.<init>, javafx.animation.Timeline$1.<init>, com.sun.scenario.animation.shared.TimelineClipCore.<init>, javafx.animation.Timeline.getKeyFrames, javafx.collections.ObservableList.setAll
        // Доступ к полям: javafx.animation.Timeline.keyFrames, javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Timeline(javafx.animation.KeyFrame[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.animation.Animation.<init>, javafx.animation.Timeline$1.<init>, com.sun.scenario.animation.shared.TimelineClipCore.<init>, javafx.animation.Timeline.getKeyFrames, javafx.collections.ObservableList.setAll
        // Доступ к полям: javafx.animation.Timeline.keyFrames, javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Timeline(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.animation.Animation.<init>, javafx.animation.Timeline$1.<init>, com.sun.scenario.animation.shared.TimelineClipCore.<init>
        // Доступ к полям: javafx.animation.Timeline.keyFrames, javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Timeline() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.animation.Animation.<init>, javafx.animation.Timeline$1.<init>, com.sun.scenario.animation.shared.TimelineClipCore.<init>
        // Доступ к полям: javafx.animation.Timeline.keyFrames, javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Timeline(com.sun.scenario.animation.AbstractPrimaryTimer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.animation.Animation.<init>, javafx.animation.Timeline$1.<init>, com.sun.scenario.animation.shared.TimelineClipCore.<init>
        // Доступ к полям: javafx.animation.Timeline.keyFrames, javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doPlayTo(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.animation.shared.TimelineClipCore.playTo
        // Доступ к полям: javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doJumpTo(long arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.Timeline.sync, javafx.animation.Timeline.setCurrentTicks, com.sun.scenario.animation.shared.TimelineClipCore.jumpTo
        // Доступ к полям: javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setCurrentRate(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.animation.Animation.setCurrentRate, com.sun.scenario.animation.shared.TimelineClipCore.notifyCurrentRateChanged
        // Доступ к полям: javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doStart(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.animation.Animation.doStart, com.sun.scenario.animation.shared.TimelineClipCore.start
        // Доступ к полям: javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 20
        // Строковые константы: "Cannot stop when embedded in a..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, javafx.animation.Timeline.getStatus, com.sun.scenario.animation.shared.TimelineClipCore.abort, javafx.animation.Animation.stop
        // Доступ к полям: javafx.animation.Timeline.parent, javafx.animation.Animation$Status.RUNNING, javafx.animation.Timeline.clipCore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
