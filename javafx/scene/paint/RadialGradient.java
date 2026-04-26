package javafx.scene.paint;

// Декомпилировано с демаппингом из: javafx/scene/paint/RadialGradient.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class RadialGradient extends javafx.scene.paint.Paint {

    // ========== ПОЛЯ ==========
    private double focusAngle;
    private double focusDistance;
    private double centerX;
    private double centerY;
    private double radius;
    private boolean proportional;
    private javafx.scene.paint.CycleMethod cycleMethod;
    private java.util.List stops;
    private final boolean opaque;
    private java.lang.Object platformPaint;
    private int hash;

    // ========== МЕТОДЫ ==========

    public final double getFocusAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.focusAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getFocusDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.focusDistance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getCenterX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getCenterY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean isProportional() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.paint.CycleMethod getCycleMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.cycleMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List getStops() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.stops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.RadialGradient.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public RadialGradient(double arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, javafx.scene.paint.CycleMethod arg6, javafx.scene.paint.Stop[] arg7) {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.scene.paint.Paint.<init>, javafx.scene.paint.Stop.normalize, javafx.scene.paint.RadialGradient.determineOpacity
        // Доступ к полям: javafx.scene.paint.RadialGradient.focusAngle, javafx.scene.paint.RadialGradient.focusDistance, javafx.scene.paint.RadialGradient.centerX, javafx.scene.paint.RadialGradient.centerY, javafx.scene.paint.RadialGradient.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradient(double arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, javafx.scene.paint.CycleMethod arg6, java.util.List arg7) {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.scene.paint.Paint.<init>, javafx.scene.paint.Stop.normalize, javafx.scene.paint.RadialGradient.determineOpacity
        // Доступ к полям: javafx.scene.paint.RadialGradient.focusAngle, javafx.scene.paint.RadialGradient.focusDistance, javafx.scene.paint.RadialGradient.centerX, javafx.scene.paint.RadialGradient.centerY, javafx.scene.paint.RadialGradient.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean determineOpacity() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.paint.Stop.getColor, javafx.scene.paint.Color.isOpaque
        // Доступ к полям: javafx.scene.paint.RadialGradient.stops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object acc_getPlatformPaint() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPaint
        // Доступ к полям: javafx.scene.paint.RadialGradient.platformPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.List.equals и другие...
        // Доступ к полям: javafx.scene.paint.RadialGradient.focusAngle, javafx.scene.paint.RadialGradient.focusDistance, javafx.scene.paint.RadialGradient.centerX, javafx.scene.paint.RadialGradient.centerY, javafx.scene.paint.RadialGradient.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 102
        // Числовые константы: 17, 37, 37, 37, 37 и еще 4
        // Вызовы методов: java.lang.Double.doubleToLongBits, javafx.scene.paint.CycleMethod.hashCode, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: javafx.scene.paint.RadialGradient.hash, javafx.scene.paint.RadialGradient.focusAngle, javafx.scene.paint.RadialGradient.focusDistance, javafx.scene.paint.RadialGradient.centerX, javafx.scene.paint.RadialGradient.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 99
        // Строковые константы: "radial-gradient(focus-angle ", "deg, focus-distance ", "% , center " и еще 9
        // Числовые константы: 100.0
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.sun.javafx.scene.paint.GradientUtils.lengthToString, javafx.scene.paint.CycleMethod.ordinal, java.util.List.iterator и другие...
        // Доступ к полям: javafx.scene.paint.RadialGradient.focusAngle, javafx.scene.paint.RadialGradient.focusDistance, javafx.scene.paint.RadialGradient.centerX, javafx.scene.paint.RadialGradient.proportional, javafx.scene.paint.RadialGradient.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.RadialGradient valueOf(java.lang.String arg0) {
        // Байткод инструкций: 205
        // Строковые константы: "gradient must be specified", "radial-gradient(", ")" и еще 8
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.startsWith, java.lang.String.endsWith, java.lang.IllegalArgumentException.<init>, java.lang.String.length и другие...
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Point.MIN, javafx.scene.paint.CycleMethod.NO_CYCLE, javafx.scene.paint.CycleMethod.REPEAT, javafx.scene.paint.CycleMethod.REFLECT, com.sun.javafx.scene.paint.GradientUtils$Point.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
