package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/Background.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Background {

    // ========== ПОЛЯ ==========
    static final javafx.css.CssMetaData BACKGROUND_COLOR;
    static final javafx.css.CssMetaData BACKGROUND_RADIUS;
    static final javafx.css.CssMetaData BACKGROUND_INSETS;
    static final javafx.css.CssMetaData BACKGROUND_IMAGE;
    static final javafx.css.CssMetaData BACKGROUND_REPEAT;
    static final javafx.css.CssMetaData BACKGROUND_POSITION;
    static final javafx.css.CssMetaData BACKGROUND_SIZE;
    private static final java.util.List STYLEABLES;
    public static final javafx.scene.layout.Background EMPTY;
    final java.util.List fills;
    final java.util.List images;
    final javafx.geometry.Insets outsets;
    private final boolean hasOpaqueFill;
    private final double opaqueFillTop;
    private final double opaqueFillRight;
    private final double opaqueFillBottom;
    private final double opaqueFillLeft;
    final boolean hasPercentageBasedOpaqueFills;
    final boolean hasPercentageBasedFills;
    private final int hash;

    // ========== МЕТОДЫ ==========

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.Background.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List getFills() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Background.fills
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List getImages() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Background.images
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Insets getOutsets() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Background.outsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: javafx.scene.layout.Background.fills, javafx.scene.layout.Background.images
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public Background(javafx.scene.layout.BackgroundFill[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Background.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Background(javafx.scene.layout.BackgroundImage[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Background.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Background(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.size, java.util.List.toArray, javafx.scene.layout.Background.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Background(javafx.scene.layout.BackgroundFill[] arg0, javafx.scene.layout.BackgroundImage[] arg1) {
        // Байткод инструкций: 275
        // Числовые константы: NaN, NaN, NaN, NaN
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyList, javafx.scene.layout.BackgroundFill.getInsets, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getRight и другие...
        // Доступ к полям: javafx.scene.layout.Background.fills, javafx.scene.layout.CornerRadii.hasPercentBasedRadii, javafx.scene.layout.BackgroundFill.fill, javafx.scene.layout.Background.hasPercentageBasedFills, javafx.scene.layout.Background.outsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFillPercentageBased() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Background.hasPercentageBasedFills
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void computeOpaqueInsets(double arg0, double arg1, double[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.Background.computeOpaqueInsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeOpaqueInsets(double arg0, double arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 726
        // Числовые константы: NaN, NaN, NaN, NaN, 2.0 и еще 5
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.layout.BackgroundFill.getInsets, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getRight и другие...
        // Доступ к полям: javafx.scene.layout.Background.hasOpaqueFill, javafx.scene.layout.Background.hasPercentageBasedOpaqueFills, javafx.scene.layout.Background.opaqueFillTop, javafx.scene.layout.Background.opaqueFillRight, javafx.scene.layout.Background.opaqueFillBottom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Object.getClass, java.util.List.equals
        // Доступ к полям: javafx.scene.layout.Background.hash, javafx.scene.layout.Background.fills, javafx.scene.layout.Background.images
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Background.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
