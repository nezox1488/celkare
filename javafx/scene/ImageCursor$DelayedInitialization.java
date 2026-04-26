package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/ImageCursor$DelayedInitialization.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class ImageCursor$DelayedInitialization implements javafx.beans.InvalidationListener {

    // ========== ПОЛЯ ==========
    private final javafx.scene.ImageCursor targetCursor;
    private final javafx.scene.image.Image[] images;
    private final double hotspotX;
    private final double hotspotY;
    private final boolean initAsSingle;
    private int waitForImages;

    // ========== МЕТОДЫ ==========

    private ImageCursor$DelayedInitialization(javafx.scene.ImageCursor arg0, javafx.scene.image.Image[] arg1, double arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.ImageCursor$DelayedInitialization.targetCursor, javafx.scene.ImageCursor$DelayedInitialization.images, javafx.scene.ImageCursor$DelayedInitialization.hotspotX, javafx.scene.ImageCursor$DelayedInitialization.hotspotY, javafx.scene.ImageCursor$DelayedInitialization.initAsSingle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void applyTo(javafx.scene.ImageCursor arg0, javafx.scene.image.Image[] arg1, double arg2, double arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.copyOf, javafx.scene.ImageCursor$DelayedInitialization.<init>, javafx.scene.ImageCursor$DelayedInitialization.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void applyTo(javafx.scene.ImageCursor arg0, javafx.scene.image.Image arg1, double arg2, double arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.ImageCursor$DelayedInitialization.<init>, javafx.scene.ImageCursor$DelayedInitialization.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void start() {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.image.Image.getProgress, javafx.scene.image.Image.progressProperty, javafx.beans.property.ReadOnlyDoubleProperty.addListener
        // Доступ к полям: javafx.scene.ImageCursor$DelayedInitialization.images, javafx.scene.ImageCursor$DelayedInitialization.waitForImages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanupAndFinishInitialization() {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.image.Image.progressProperty, javafx.beans.property.ReadOnlyDoubleProperty.removeListener, javafx.scene.ImageCursor.initialize
        // Доступ к полям: javafx.scene.ImageCursor$DelayedInitialization.images, javafx.scene.ImageCursor$DelayedInitialization.initAsSingle, javafx.scene.ImageCursor$DelayedInitialization.targetCursor, javafx.scene.ImageCursor$DelayedInitialization.hotspotX, javafx.scene.ImageCursor$DelayedInitialization.hotspotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidated(javafx.beans.Observable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleProperty.get, javafx.scene.ImageCursor$DelayedInitialization.cleanupAndFinishInitialization
        // Доступ к полям: javafx.scene.ImageCursor$DelayedInitialization.waitForImages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
