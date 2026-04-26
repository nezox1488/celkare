package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/Screen.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Screen {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicBoolean configurationDirty;
    private static final com.sun.javafx.tk.ScreenConfigurationAccessor accessor;
    private static javafx.stage.Screen primary;
    private static final javafx.collections.ObservableList screens;
    private static final javafx.collections.ObservableList unmodifiableScreens;
    private javafx.geometry.Rectangle2D bounds;
    private javafx.geometry.Rectangle2D visualBounds;
    private double dpi;
    private float outputScaleX;
    private float outputScaleY;

    // ========== МЕТОДЫ ==========

    private Screen() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.geometry.Rectangle2D.EMPTY, javafx.stage.Screen.bounds, javafx.stage.Screen.visualBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkDirty() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.compareAndSet, javafx.stage.Screen.updateConfiguration
        // Доступ к полям: javafx.stage.Screen.configurationDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void updateConfiguration() {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryScreen, javafx.stage.Screen.nativeToScreen, com.sun.javafx.tk.Toolkit.getScreens, javafx.collections.FXCollections.observableArrayList и другие...
        // Доступ к полям: javafx.stage.Screen.primary, javafx.stage.Screen.screens, javafx.stage.Screen.configurationDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javafx.stage.Screen nativeToScreen(java.lang.Object arg0, javafx.stage.Screen arg1) {
        // Байткод инструкций: 163
        // Вызовы методов: com.sun.javafx.tk.ScreenConfigurationAccessor.getMinX, com.sun.javafx.tk.ScreenConfigurationAccessor.getMinY, com.sun.javafx.tk.ScreenConfigurationAccessor.getWidth, com.sun.javafx.tk.ScreenConfigurationAccessor.getHeight, com.sun.javafx.tk.ScreenConfigurationAccessor.getVisualMinX и другие...
        // Доступ к полям: javafx.stage.Screen.accessor, javafx.stage.Screen.bounds, javafx.stage.Screen.visualBounds, javafx.stage.Screen.dpi, javafx.stage.Screen.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.stage.Screen getScreenForNative(java.lang.Object arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: com.sun.javafx.tk.ScreenConfigurationAccessor.getMinX, com.sun.javafx.tk.ScreenConfigurationAccessor.getMinY, com.sun.javafx.tk.ScreenConfigurationAccessor.getWidth, com.sun.javafx.tk.ScreenConfigurationAccessor.getHeight, javafx.collections.ObservableList.size и другие...
        // Доступ к полям: javafx.stage.Screen.accessor, javafx.stage.Screen.screens, javafx.stage.Screen.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.stage.Screen getPrimary() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.Screen.checkDirty
        // Доступ к полям: javafx.stage.Screen.primary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.collections.ObservableList getScreens() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.Screen.checkDirty
        // Доступ к полям: javafx.stage.Screen.unmodifiableScreens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.collections.ObservableList getScreensForRectangle(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.stage.Screen.checkDirty, javafx.collections.FXCollections.observableArrayList, javafx.collections.ObservableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: javafx.stage.Screen.screens, javafx.stage.Screen.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.collections.ObservableList getScreensForRectangle(javafx.geometry.Rectangle2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.stage.Screen.checkDirty, javafx.geometry.Rectangle2D.getMinX, javafx.geometry.Rectangle2D.getMinY, javafx.geometry.Rectangle2D.getWidth, javafx.geometry.Rectangle2D.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Rectangle2D getBounds() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Screen.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Rectangle2D getVisualBounds() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Screen.visualBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getDpi() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Screen.dpi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getOutputScaleX() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.stage.Screen.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getOutputScaleY() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.stage.Screen.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int hashCode() {
        // Байткод инструкций: 53
        // Числовые константы: 7, 37, 37, 37, 37 и еще 1
        // Вызовы методов: javafx.geometry.Rectangle2D.hashCode, java.lang.Double.doubleToLongBits, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: javafx.stage.Screen.bounds, javafx.stage.Screen.visualBounds, javafx.stage.Screen.dpi, javafx.stage.Screen.outputScaleX, javafx.stage.Screen.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: javafx.geometry.Rectangle2D.equals и другие...
        // Доступ к полям: javafx.stage.Screen.bounds, javafx.stage.Screen.visualBounds, javafx.stage.Screen.dpi, javafx.stage.Screen.outputScaleX, javafx.stage.Screen.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: javafx.stage.Screen.bounds, javafx.stage.Screen.visualBounds, javafx.stage.Screen.dpi, javafx.stage.Screen.outputScaleX, javafx.stage.Screen.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$static$0() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.stage.Screen.updateConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
