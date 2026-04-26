package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/SizeUnits.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract enum SizeUnits extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final javafx.css.SizeUnits PERCENT;
    public static final javafx.css.SizeUnits IN;
    public static final javafx.css.SizeUnits CM;
    public static final javafx.css.SizeUnits MM;
    public static final javafx.css.SizeUnits EM;
    public static final javafx.css.SizeUnits EX;
    public static final javafx.css.SizeUnits PT;
    public static final javafx.css.SizeUnits PC;
    public static final javafx.css.SizeUnits PX;
    public static final javafx.css.SizeUnits DEG;
    public static final javafx.css.SizeUnits GRAD;
    public static final javafx.css.SizeUnits RAD;
    public static final javafx.css.SizeUnits TURN;
    public static final javafx.css.SizeUnits field71;
    public static final javafx.css.SizeUnits MS;
    private final boolean absolute;
    private static final double DOTS_PER_INCH = 96.0;
    private static final double POINTS_PER_INCH = 72.0;
    private static final double CM_PER_INCH = 2.54;
    private static final double MM_PER_INCH = 25.4;
    private static final double POINTS_PER_PICA = 12.0;
    private static final javafx.css.SizeUnits[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static javafx.css.SizeUnits[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Ljavafx.css.SizeUnits;.clone
        // Доступ к полям: javafx.css.SizeUnits.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.css.SizeUnits valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract double points(double arg0, double arg1, javafx.scene.text.Font arg2);

    public abstract double pixels(double arg0, double arg1, javafx.scene.text.Font arg2);

    private SizeUnits(java.lang.String arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: javafx.css.SizeUnits.absolute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAbsolute() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.SizeUnits.absolute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static double pointSize(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: javafx.css.SizeUnits.pixelSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double pixelSize(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.text.Font.getSize, javafx.scene.text.Font.getDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double round(double arg0) {
        // Байткод инструкций: 27
        // Числовые константы: -0.05, 0.05, 10.0, 10.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static javafx.css.SizeUnits[] $values() {
        // Байткод инструкций: 63
        // Доступ к полям: javafx.css.SizeUnits.PERCENT, javafx.css.SizeUnits.IN, javafx.css.SizeUnits.CM, javafx.css.SizeUnits.MM, javafx.css.SizeUnits.EM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
