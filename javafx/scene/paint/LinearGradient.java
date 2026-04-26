package javafx.scene.paint;

// Декомпилировано с демаппингом из: javafx/scene/paint/LinearGradient.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class LinearGradient extends javafx.scene.paint.Paint {

    // ========== ПОЛЯ ==========
    private double startX;
    private double startY;
    private double endX;
    private double endY;
    private boolean proportional;
    private javafx.scene.paint.CycleMethod cycleMethod;
    private java.util.List stops;
    private final boolean opaque;
    private java.lang.Object platformPaint;
    private int hash;

    // ========== МЕТОДЫ ==========

    public final double getStartX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.startX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getStartY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.startY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getEndX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.endX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getEndY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.endY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean isProportional() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.paint.CycleMethod getCycleMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.cycleMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List getStops() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.stops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.LinearGradient.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public LinearGradient(double arg0, double arg1, double arg2, double arg3, boolean arg4, javafx.scene.paint.CycleMethod arg5, javafx.scene.paint.Stop[] arg6) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.paint.Paint.<init>, javafx.scene.paint.Stop.normalize, javafx.scene.paint.LinearGradient.determineOpacity
        // Доступ к полям: javafx.scene.paint.LinearGradient.startX, javafx.scene.paint.LinearGradient.startY, javafx.scene.paint.LinearGradient.endX, javafx.scene.paint.LinearGradient.endY, javafx.scene.paint.LinearGradient.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinearGradient(double arg0, double arg1, double arg2, double arg3, boolean arg4, javafx.scene.paint.CycleMethod arg5, java.util.List arg6) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.paint.Paint.<init>, javafx.scene.paint.Stop.normalize, javafx.scene.paint.LinearGradient.determineOpacity
        // Доступ к полям: javafx.scene.paint.LinearGradient.startX, javafx.scene.paint.LinearGradient.startY, javafx.scene.paint.LinearGradient.endX, javafx.scene.paint.LinearGradient.endY, javafx.scene.paint.LinearGradient.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean determineOpacity() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.paint.Stop.getColor, javafx.scene.paint.Color.isOpaque
        // Доступ к полям: javafx.scene.paint.LinearGradient.stops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object acc_getPlatformPaint() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPaint
        // Доступ к полям: javafx.scene.paint.LinearGradient.platformPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.List.equals и другие...
        // Доступ к полям: javafx.scene.paint.LinearGradient.startX, javafx.scene.paint.LinearGradient.startY, javafx.scene.paint.LinearGradient.endX, javafx.scene.paint.LinearGradient.endY, javafx.scene.paint.LinearGradient.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 93
        // Числовые константы: 17, 37, 37, 37, 37 и еще 5
        // Вызовы методов: java.lang.Double.doubleToLongBits, javafx.scene.paint.CycleMethod.hashCode, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: javafx.scene.paint.LinearGradient.hash, javafx.scene.paint.LinearGradient.startX, javafx.scene.paint.LinearGradient.startY, javafx.scene.paint.LinearGradient.endX, javafx.scene.paint.LinearGradient.endY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 95
        // Строковые константы: "linear-gradient(from ", " ", " to " и еще 8
        // Вызовы методов: java.lang.StringBuilder.<init>, com.sun.javafx.scene.paint.GradientUtils.lengthToString, java.lang.StringBuilder.append, javafx.scene.paint.CycleMethod.ordinal, java.util.List.iterator и другие...
        // Доступ к полям: javafx.scene.paint.LinearGradient.startX, javafx.scene.paint.LinearGradient.proportional, javafx.scene.paint.LinearGradient.startY, javafx.scene.paint.LinearGradient.endX, javafx.scene.paint.LinearGradient.endY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.LinearGradient valueOf(java.lang.String arg0) {
        // Байткод инструкций: 294
        // Строковые константы: "gradient must be specified", "linear-gradient(", ")" и еще 14
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.startsWith, java.lang.String.endsWith, java.lang.IllegalArgumentException.<init>, java.lang.String.length и другие...
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Point.MIN, com.sun.javafx.scene.paint.GradientUtils$Point.MAX, javafx.scene.paint.CycleMethod.NO_CYCLE, javafx.scene.paint.CycleMethod.REPEAT, javafx.scene.paint.CycleMethod.REFLECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
