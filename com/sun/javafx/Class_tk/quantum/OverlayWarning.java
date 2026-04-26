package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/OverlayWarning.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class OverlayWarning extends javafx.scene.Group {

    // ========== ПОЛЯ ==========
    private static final float PAD = 40.0;
    private static final float RECTW = 600.0;
    private static final float RECTH = 100.0;
    private static final float ARC = 20.0;
    private static final int FONTSIZE = 24;
    private com.sun.javafx.tk.quantum.ViewScene view;
    private javafx.animation.SequentialTransition overlayTransition;
    private boolean warningTransition;
    private javafx.scene.text.Text text;
    private javafx.scene.shape.Rectangle background;

    // ========== МЕТОДЫ ==========

    public OverlayWarning(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 4000.0, 1000.0
        // Вызовы методов: javafx.scene.Group.<init>, com.sun.javafx.tk.quantum.OverlayWarningHelper.initHelper, javafx.scene.text.Text.<init>, com.sun.javafx.tk.quantum.OverlayWarning.createOverlayGroup, javafx.util.Duration.millis и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.text, com.sun.javafx.tk.quantum.OverlayWarning.view, com.sun.javafx.tk.quantum.OverlayWarning.overlayTransition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.tk.quantum.ViewScene getView() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setView(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setWarning, com.sun.javafx.tk.quantum.ViewScene.entireSceneNeedsRepaint
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void warn(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.text.Text.setText, javafx.animation.SequentialTransition.play
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.text, com.sun.javafx.tk.quantum.OverlayWarning.warningTransition, com.sun.javafx.tk.quantum.OverlayWarning.overlayTransition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void cancel() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.animation.SequentialTransition.getStatus, javafx.animation.SequentialTransition.stop, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setWarning
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.overlayTransition, javafx.animation.Animation$Status.RUNNING, com.sun.javafx.tk.quantum.OverlayWarning.warningTransition, com.sun.javafx.tk.quantum.OverlayWarning.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean inWarningTransition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.warningTransition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void createOverlayGroup() {
        // Байткод инструкций: 69
        // Строковые константы: "-fx-effect: dropshadow(two-pas..."
        // Числовые константы: 24.0, 520.0
        // Вызовы методов: javafx.scene.text.Font.getDefault, javafx.scene.text.Font.getFamily, javafx.scene.text.Font.<init>, com.sun.javafx.tk.quantum.ViewScene.getSceneState, com.sun.javafx.tk.quantum.SceneState.getScreenWidth и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.view, com.sun.javafx.tk.quantum.OverlayWarning.text, javafx.scene.paint.Color.WHITE, javafx.scene.text.TextAlignment.CENTER, com.sun.javafx.tk.quantum.OverlayWarning.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.shape.Rectangle createBackground(javafx.scene.text.Text arg0, javafx.geometry.Rectangle2D arg1) {
        // Байткод инструкций: 72
        // Числовые константы: 600.0, 2.0, 2.0, 600.0, 100.0 и еще 8
        // Вызовы методов: javafx.scene.shape.Rectangle.<init>, javafx.scene.text.Text.getLayoutBounds, javafx.geometry.Bounds.getWidth, javafx.geometry.Bounds.getHeight, javafx.geometry.Rectangle2D.getWidth и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.updatePeer
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.text, com.sun.javafx.tk.quantum.OverlayWarning.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateBounds() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Group.updateBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doMarkDirty(com.sun.javafx.scene.DirtyBits arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.synchroniseOverlayWarning
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.event.ActionEvent arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setWarning
        // Доступ к полям: com.sun.javafx.tk.quantum.OverlayWarning.warningTransition, com.sun.javafx.tk.quantum.OverlayWarning.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
