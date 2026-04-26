package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/ImageCursor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ImageCursor extends javafx.scene.Cursor {

    // ========== ПОЛЯ ==========
    private javafx.scene.ImageCursor$ObjectPropertyImpl image;
    private javafx.scene.ImageCursor$DoublePropertyImpl hotspotX;
    private javafx.scene.ImageCursor$DoublePropertyImpl hotspotY;
    private com.sun.javafx.cursor.CursorFrame currentCursorFrame;
    private com.sun.javafx.cursor.ImageCursorFrame firstCursorFrame;
    private java.util.Map otherCursorFrames;
    private int activeCounter;
    private javafx.beans.InvalidationListener imageListener;

    // ========== МЕТОДЫ ==========

    public final javafx.scene.image.Image getImage() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.ImageCursor$ObjectPropertyImpl.get
        // Доступ к полям: javafx.scene.ImageCursor.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty imageProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.ImageCursor.imagePropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.ImageCursor$ObjectPropertyImpl imagePropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "image"
        // Вызовы методов: javafx.scene.ImageCursor$ObjectPropertyImpl.<init>
        // Доступ к полям: javafx.scene.ImageCursor.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getHotspotX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.ImageCursor$DoublePropertyImpl.get
        // Доступ к полям: javafx.scene.ImageCursor.hotspotX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty hotspotXProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.ImageCursor.hotspotXPropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.ImageCursor$DoublePropertyImpl hotspotXPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "hotspotX"
        // Вызовы методов: javafx.scene.ImageCursor$DoublePropertyImpl.<init>
        // Доступ к полям: javafx.scene.ImageCursor.hotspotX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getHotspotY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.ImageCursor$DoublePropertyImpl.get
        // Доступ к полям: javafx.scene.ImageCursor.hotspotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty hotspotYProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.ImageCursor.hotspotYPropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.ImageCursor$DoublePropertyImpl hotspotYPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "hotspotY"
        // Вызовы методов: javafx.scene.ImageCursor$DoublePropertyImpl.<init>
        // Доступ к полям: javafx.scene.ImageCursor.hotspotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ImageCursor() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Cursor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageCursor(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.ImageCursor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageCursor(javafx.scene.image.Image arg0, double arg1, double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.Cursor.<init>, javafx.scene.image.Image.getProgress, javafx.scene.ImageCursor$DelayedInitialization.applyTo, javafx.scene.ImageCursor.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Dimension2D getBestSize(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getBestCursorSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getMaximumColors() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getMaximumCursorColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static javafx.scene.ImageCursor chooseBestCursor(javafx.scene.image.Image[] arg0, double arg1, double arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.ImageCursor.<init>, javafx.scene.ImageCursor.needsDelayedInitialization, javafx.scene.ImageCursor$DelayedInitialization.applyTo, javafx.scene.ImageCursor.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.cursor.CursorFrame getCurrentFrame() {
        // Байткод инструкций: 113
        // Вызовы методов: javafx.scene.ImageCursor.getImage, javafx.scene.Cursor.getCurrentFrame, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, javafx.scene.image.Image.getWidth и другие...
        // Доступ к полям: javafx.scene.ImageCursor.currentCursorFrame, javafx.scene.Cursor.DEFAULT, javafx.scene.ImageCursor.firstCursorFrame, javafx.scene.ImageCursor.otherCursorFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateCurrentFrame() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.ImageCursor.currentCursorFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void activate() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.ImageCursor.getImage, javafx.scene.ImageCursor.bindImage, javafx.scene.ImageCursor.invalidateCurrentFrame
        // Доступ к полям: javafx.scene.ImageCursor.activeCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void deactivate() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.ImageCursor.getImage, javafx.scene.ImageCursor.unbindImage
        // Доступ к полям: javafx.scene.ImageCursor.activeCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initialize(javafx.scene.image.Image[] arg0, double arg1, double arg2) {
        // Байткод инструкций: 62
        // Вызовы методов: javafx.scene.ImageCursor.getBestSize, javafx.geometry.Dimension2D.getWidth, javafx.geometry.Dimension2D.getHeight, javafx.scene.ImageCursor.initialize, javafx.scene.ImageCursor.findBestImage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initialize(javafx.scene.image.Image arg0, double arg1, double arg2) {
        // Байткод инструкций: 116
        // Вызовы методов: javafx.scene.ImageCursor.getImage, javafx.scene.ImageCursor.getHotspotX, javafx.scene.ImageCursor.getHotspotY, javafx.scene.image.Image.getWidth, javafx.scene.image.Image.getHeight и другие...
        // Доступ к полям: javafx.scene.ImageCursor.activeCounter, javafx.scene.ImageCursor.image, javafx.scene.ImageCursor.hotspotX, javafx.scene.ImageCursor.hotspotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.beans.InvalidationListener getImageListener() {
        // Байткод инструкций: 11
        // Доступ к полям: javafx.scene.ImageCursor.imageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void bindImage(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getImageProperty, javafx.scene.ImageCursor.getImageListener, javafx.beans.property.ReadOnlyObjectProperty.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unbindImage(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getImageProperty, javafx.scene.ImageCursor.getImageListener, javafx.beans.property.ReadOnlyObjectProperty.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean needsDelayedInitialization(javafx.scene.image.Image[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.image.Image.getProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static javafx.scene.image.Image findBestImage(javafx.scene.image.Image[] arg0) {
        // Байткод инструкций: 215
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.scene.image.Image.getWidth, javafx.scene.image.Image.getHeight, javafx.scene.ImageCursor.getBestSize, javafx.geometry.Dimension2D.getWidth, javafx.geometry.Dimension2D.getHeight и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$getImageListener$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.ImageCursor.invalidateCurrentFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
