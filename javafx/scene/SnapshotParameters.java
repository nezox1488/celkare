package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/SnapshotParameters.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SnapshotParameters {

    // ========== ПОЛЯ ==========
    private boolean depthBuffer;
    private javafx.scene.Camera camera;
    private javafx.scene.transform.Transform transform;
    private javafx.scene.paint.Paint fill;
    private javafx.geometry.Rectangle2D viewport;
    javafx.scene.Camera defaultCamera;

    // ========== МЕТОДЫ ==========

    public SnapshotParameters() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDepthBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.SnapshotParameters.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isDepthBufferInternal() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.application.Platform.isSupported
        // Доступ к полям: javafx.application.ConditionalFeature.SCENE3D, javafx.scene.SnapshotParameters.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDepthBuffer(boolean arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "System can't support Condition..."
        // Вызовы методов: javafx.application.Platform.isSupported, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger, com.sun.javafx.logging.PlatformLogger.warning
        // Доступ к полям: javafx.application.ConditionalFeature.SCENE3D, javafx.scene.SnapshotParameters.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.Camera getCamera() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.SnapshotParameters.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.Camera getEffectiveCamera() {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.application.Platform.isSupported, javafx.scene.ParallelCamera.<init>
        // Доступ к полям: javafx.scene.SnapshotParameters.camera, javafx.application.ConditionalFeature.SCENE3D, javafx.scene.SnapshotParameters.defaultCamera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCamera(javafx.scene.Camera arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "System can't support Condition..."
        // Вызовы методов: javafx.application.Platform.isSupported, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger, com.sun.javafx.logging.PlatformLogger.warning
        // Доступ к полям: javafx.application.ConditionalFeature.SCENE3D, javafx.scene.SnapshotParameters.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.transform.Transform getTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.SnapshotParameters.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTransform(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.SnapshotParameters.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.paint.Paint getFill() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.SnapshotParameters.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFill(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.SnapshotParameters.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Rectangle2D getViewport() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.SnapshotParameters.viewport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setViewport(javafx.geometry.Rectangle2D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.SnapshotParameters.viewport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.SnapshotParameters copy() {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.SnapshotParameters.<init>, javafx.scene.Camera.copy, javafx.scene.transform.Transform.clone
        // Доступ к полям: javafx.scene.SnapshotParameters.camera, javafx.scene.SnapshotParameters.depthBuffer, javafx.scene.SnapshotParameters.fill, javafx.scene.SnapshotParameters.viewport, javafx.scene.SnapshotParameters.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
