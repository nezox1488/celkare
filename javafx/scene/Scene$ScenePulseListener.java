package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$ScenePulseListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$ScenePulseListener implements com.sun.javafx.tk.TKPulseListener {

    // ========== ПОЛЯ ==========
    private boolean firstPulse;
    final javafx.scene.Scene this$0;

    // ========== МЕТОДЫ ==========

    Scene$ScenePulseListener(javafx.scene.Scene arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.Scene$ScenePulseListener.this$0, javafx.scene.Scene$ScenePulseListener.firstPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void synchronizeSceneNodes() {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.scene.Scene.getRoot, javafx.scene.Scene$ScenePulseListener.syncAll, javafx.scene.Node.getScene и другие...
        // Доступ к полям: javafx.scene.Scene.inSynchronizer, javafx.scene.Scene$ScenePulseListener.this$0, javafx.scene.Scene.dirtyNodes, javafx.scene.Scene.dirtyNodesSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int syncAll(javafx.scene.Node arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: javafx.scene.Node.syncPeer, javafx.scene.Parent.getChildren, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Scene$ScenePulseListener.syncAll и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void synchronizeSceneProperties() {
        // Байткод инструкций: 83
        // Вызовы методов: javafx.scene.Scene.isDirty, javafx.scene.Scene.getRoot, javafx.scene.Parent.getPeer, com.sun.javafx.tk.TKScene.setRoot, com.sun.javafx.tk.Toolkit.getToolkit и другие...
        // Доступ к полям: javafx.scene.Scene.inSynchronizer, javafx.scene.Scene$ScenePulseListener.this$0, javafx.scene.Scene$DirtyBits.ROOT_DIRTY, javafx.scene.Scene.peer, javafx.scene.Scene$DirtyBits.FILL_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void focusCleanup() {
        // Байткод инструкций: 47
        // Вызовы методов: javafx.scene.Scene.isFocusDirty, javafx.scene.Scene.getFocusOwner, javafx.scene.Scene.focusInitial, javafx.scene.Node.getScene, javafx.scene.Scene.requestFocus
        // Доступ к полям: javafx.scene.Scene$ScenePulseListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pulse() {
        // Байткод инструкций: 223
        // Строковые константы: "Scene - first repaint", "CSS Pass", "Layout Pass" и еще 5
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.pulse, com.sun.javafx.perf.PerformanceTracker.logEvent, javafx.scene.Scene$ScenePulseListener.focusCleanup, javafx.scene.Scene.disposeAccessibles, java.util.List.iterator и другие...
        // Доступ к полям: javafx.scene.Scene$ScenePulseListener.this$0, javafx.scene.Scene.tracker, javafx.scene.Scene$ScenePulseListener.firstPulse, javafx.scene.Scene.preLayoutPulseListeners, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
