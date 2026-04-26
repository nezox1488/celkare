package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/Transition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Transition extends javafx.animation.Animation {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty interpolator;
    private static final javafx.animation.Interpolator DEFAULT_INTERPOLATOR;
    private javafx.animation.Interpolator cachedInterpolator;

    // ========== МЕТОДЫ ==========

    public final void setInterpolator(javafx.animation.Interpolator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.equals, javafx.animation.Transition.interpolatorProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.Transition.interpolator, javafx.animation.Transition.DEFAULT_INTERPOLATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.animation.Interpolator getInterpolator() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.Transition.interpolator, javafx.animation.Transition.DEFAULT_INTERPOLATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty interpolatorProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "interpolator"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.Transition.interpolator, javafx.animation.Transition.DEFAULT_INTERPOLATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected javafx.animation.Interpolator getCachedInterpolator() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.animation.Transition.cachedInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Transition(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.animation.Animation.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Transition() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.animation.Animation.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Transition(com.sun.scenario.animation.AbstractPrimaryTimer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.animation.Animation.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javafx.scene.Node getParentTargetNode() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.animation.Transition.getParentTargetNode
        // Доступ к полям: javafx.animation.Transition.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void interpolate(double arg0);

    private double calculateFraction(long arg0, long arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.animation.Interpolator.interpolate
        // Доступ к полям: javafx.animation.Transition.cachedInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.animation.Animation.startable, javafx.animation.Transition.getInterpolator
        // Доступ к полям: javafx.animation.Transition.cachedInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.animation.Animation.sync, javafx.animation.Transition.getInterpolator
        // Доступ к полям: javafx.animation.Transition.cachedInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doPlayTo(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.animation.Transition.setCurrentTicks, javafx.animation.Transition.calculateFraction, javafx.animation.Transition.interpolate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doJumpTo(long arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.animation.Transition.setCurrentTicks, javafx.animation.Transition.getStatus, javafx.animation.Transition.sync, javafx.animation.Transition.calculateFraction, javafx.animation.Transition.interpolate
        // Доступ к полям: javafx.animation.Animation$Status.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
