package javafx.scene.paint;

// Декомпилировано с демаппингом из: javafx/scene/paint/ImagePattern.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ImagePattern extends javafx.scene.paint.Paint {

    // ========== ПОЛЯ ==========
    private javafx.scene.image.Image image;
    private double x;
    private double y;
    private double width;
    private double height;
    private boolean proportional;
    private java.lang.Object platformPaint;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public final javafx.scene.image.Image getImage() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.ImagePattern.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.ImagePattern.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.ImagePattern.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.ImagePattern.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.ImagePattern.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean isProportional() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.paint.ImagePattern.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isOpaque() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.ImagePattern.acc_getPlatformPaint, com.sun.prism.paint.ImagePattern.isOpaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public ImagePattern(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Image must be non-null.", "Image not yet loaded"
        // Вызовы методов: javafx.scene.paint.Paint.<init>, java.lang.NullPointerException.<init>, javafx.scene.image.Image.getProgress, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: javafx.scene.paint.ImagePattern.width, javafx.scene.paint.ImagePattern.height, javafx.scene.paint.ImagePattern.proportional, javafx.scene.paint.ImagePattern.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImagePattern(javafx.scene.image.Image arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5) {
        // Байткод инструкций: 49
        // Строковые константы: "Image must be non-null.", "Image not yet loaded"
        // Вызовы методов: javafx.scene.paint.Paint.<init>, java.lang.NullPointerException.<init>, javafx.scene.image.Image.getProgress, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: javafx.scene.paint.ImagePattern.width, javafx.scene.paint.ImagePattern.height, javafx.scene.paint.ImagePattern.proportional, javafx.scene.paint.ImagePattern.image, javafx.scene.paint.ImagePattern.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean acc_isMutable() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.isAnimation
        // Доступ к полям: javafx.scene.paint.ImagePattern.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void acc_addListener(com.sun.javafx.beans.event.AbstractNotifyListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getImageProperty, javafx.beans.property.ReadOnlyObjectProperty.addListener
        // Доступ к полям: javafx.scene.paint.ImagePattern.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void acc_removeListener(com.sun.javafx.beans.event.AbstractNotifyListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getImageProperty, javafx.beans.property.ReadOnlyObjectProperty.removeListener
        // Доступ к полям: javafx.scene.paint.ImagePattern.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object acc_getPlatformPaint() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.paint.ImagePattern.acc_isMutable, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPaint, java.lang.AssertionError.<init>
        // Доступ к полям: javafx.scene.paint.ImagePattern.platformPaint, javafx.scene.paint.ImagePattern.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
