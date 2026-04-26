package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/PathTransition$Segment.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PathTransition$Segment {

    // ========== ПОЛЯ ==========
    private static final javafx.animation.PathTransition$Segment zeroSegment;
    boolean isMoveTo;
    double length;
    double accumLength;
    double toX;
    double toY;
    double rotateAngle;
    javafx.animation.PathTransition$Segment prevSeg;
    javafx.animation.PathTransition$Segment nextSeg;

    // ========== МЕТОДЫ ==========

    private PathTransition$Segment(boolean arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.animation.PathTransition$Segment.isMoveTo, javafx.animation.PathTransition$Segment.toX, javafx.animation.PathTransition$Segment.toY, javafx.animation.PathTransition$Segment.length, javafx.animation.PathTransition$Segment.accumLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.animation.PathTransition$Segment getZeroSegment() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.animation.PathTransition$Segment.zeroSegment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.animation.PathTransition$Segment newMoveTo(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.animation.PathTransition$Segment.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.animation.PathTransition$Segment newLineTo(javafx.animation.PathTransition$Segment arg0, double arg1, double arg2) {
        // Байткод инструкций: 74
        // Числовые константы: 3.141592653589793, 180.0
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.signum, java.lang.Math.acos, javafx.animation.PathTransition.normalize, javafx.animation.PathTransition$Segment.<init> и другие...
        // Доступ к полям: javafx.animation.PathTransition$Segment.toX, javafx.animation.PathTransition$Segment.toY, javafx.animation.PathTransition$Segment.isMoveTo, javafx.animation.PathTransition$Segment.accumLength, javafx.animation.PathTransition$Segment.nextSeg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.animation.PathTransition$Segment newClosePath(javafx.animation.PathTransition$Segment arg0, javafx.animation.PathTransition$Segment arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.animation.PathTransition$Segment.newLineTo, javafx.animation.PathTransition$Segment.convertToClosePath
        // Доступ к полям: javafx.animation.PathTransition$Segment.toX, javafx.animation.PathTransition$Segment.toY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void convertToClosePath(javafx.animation.PathTransition$Segment arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: javafx.animation.PathTransition$Segment.nextSeg, javafx.animation.PathTransition$Segment.prevSeg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
