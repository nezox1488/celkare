package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/Stage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Stage extends javafx.stage.Window {

    // ========== ПОЛЯ ==========
    private boolean inNestedEventLoop;
    private static final com.sun.javafx.stage.StagePeerListener$StageAccessor STAGE_ACCESSOR;
    private boolean primary;
    private boolean securityDialog;
    private boolean important;
    private javafx.stage.StageStyle style;
    private javafx.stage.Modality modality;
    private javafx.stage.Window owner;
    private javafx.beans.property.ReadOnlyBooleanWrapper fullScreen;
    private javafx.collections.ObservableList icons;
    private javafx.beans.property.StringProperty title;
    private javafx.beans.property.ReadOnlyBooleanWrapper iconified;
    private javafx.beans.property.ReadOnlyBooleanWrapper maximized;
    private javafx.beans.property.ReadOnlyBooleanWrapper alwaysOnTop;
    private javafx.beans.property.BooleanProperty resizable;
    private javafx.beans.property.DoubleProperty minWidth;
    private javafx.beans.property.DoubleProperty minHeight;
    private javafx.beans.property.DoubleProperty maxWidth;
    private javafx.beans.property.DoubleProperty maxHeight;
    private final javafx.beans.property.ObjectProperty fullScreenExitCombination;
    private final javafx.beans.property.ObjectProperty fullScreenExitHint;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Stage() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Stage.<init>
        // Доступ к полям: javafx.stage.StageStyle.DECORATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Stage(javafx.stage.StageStyle arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "fullScreenExitCombination", "fullScreenExitHint"
        // Вызовы методов: javafx.stage.Window.<init>, javafx.stage.Stage$3.<init>, javafx.stage.Stage$4.<init>, javafx.beans.property.SimpleObjectProperty.<init>, com.sun.javafx.tk.Toolkit.getToolkit и другие...
        // Доступ к полям: javafx.stage.Stage.inNestedEventLoop, javafx.stage.Stage.primary, javafx.stage.Stage.securityDialog, javafx.stage.Stage.important, javafx.stage.Modality.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setScene(javafx.scene.Scene arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.stage.Window.setScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void show() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.Window.show
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void initSecurityDialog(boolean arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Cannot set securityDialog once..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: javafx.stage.Stage.hasBeenVisible, javafx.stage.Stage.securityDialog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isSecurityDialog() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.securityDialog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setPrimary(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.stage.Stage.primary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isPrimary() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.primary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setImportant(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.stage.Stage.important
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isImportant() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.important
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void showAndWait() {
        // Байткод инструкций: 49
        // Строковые константы: "Cannot call this method on pri...", "Stage already visible", "showAndWait is not allowed dur..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.stage.Stage.isPrimary, java.lang.IllegalStateException.<init>, javafx.stage.Stage.isShowing
        // Доступ к полям: javafx.stage.Stage.$assertionsDisabled, javafx.stage.Stage.inNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void initStyle(javafx.stage.StageStyle arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Cannot set style once stage ha..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: javafx.stage.Stage.hasBeenVisible, javafx.stage.Stage.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.stage.StageStyle getStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void initModality(javafx.stage.Modality arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Cannot set modality once stage...", "Cannot set modality for the pr..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, javafx.stage.Stage.isPrimary
        // Доступ к полям: javafx.stage.Stage.hasBeenVisible, javafx.stage.Stage.modality
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.stage.Modality getModality() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.modality
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void initOwner(javafx.stage.Window arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Cannot set owner once stage ha...", "Cannot set owner for the prima..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, javafx.stage.Stage.isPrimary, javafx.stage.Stage.getScene, com.sun.javafx.scene.SceneHelper.parentEffectiveOrientationInvalidated
        // Доступ к полям: javafx.stage.Stage.hasBeenVisible, javafx.stage.Stage.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.stage.Window getOwner() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFullScreen(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.stage.Stage.fullScreenPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set, javafx.stage.Stage.getPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFullScreen() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.stage.Stage.fullScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty fullScreenProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Stage.fullScreenPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyBooleanWrapper fullScreenPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "fullScreen"
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.<init>
        // Доступ к полям: javafx.stage.Stage.fullScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getIcons() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.icons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Stage.titleProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getTitle() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.stage.Stage.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.StringProperty titleProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Stage$5.<init>
        // Доступ к полям: javafx.stage.Stage.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setIconified(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Stage.iconifiedPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set, javafx.stage.Stage.getPeer, com.sun.javafx.tk.TKStage.setIconified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isIconified() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.stage.Stage.iconified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty iconifiedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Stage.iconifiedPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final javafx.beans.property.ReadOnlyBooleanWrapper iconifiedPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "iconified"
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.<init>
        // Доступ к полям: javafx.stage.Stage.iconified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMaximized(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Stage.maximizedPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set, javafx.stage.Stage.getPeer, com.sun.javafx.tk.TKStage.setMaximized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isMaximized() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.stage.Stage.maximized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty maximizedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Stage.maximizedPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final javafx.beans.property.ReadOnlyBooleanWrapper maximizedPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "maximized"
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.<init>
        // Доступ к полям: javafx.stage.Stage.maximized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAlwaysOnTop(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Stage.alwaysOnTopPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set, javafx.stage.Stage.getPeer, com.sun.javafx.tk.TKStage.setAlwaysOnTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isAlwaysOnTop() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.stage.Stage.alwaysOnTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty alwaysOnTopProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Stage.alwaysOnTopPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyBooleanWrapper alwaysOnTopPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "alwaysOnTop"
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.<init>
        // Доступ к полям: javafx.stage.Stage.alwaysOnTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setResizable(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Stage.resizableProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isResizable() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.stage.Stage.resizable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty resizableProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Stage$ResizableProperty.<init>
        // Доступ к полям: javafx.stage.Stage.resizable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMinWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Stage.minWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMinWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.stage.Stage.minWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty minWidthProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.stage.Stage$6.<init>
        // Доступ к полям: javafx.stage.Stage.minWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMinHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Stage.minHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMinHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.stage.Stage.minHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty minHeightProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.stage.Stage$7.<init>
        // Доступ к полям: javafx.stage.Stage.minHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMaxWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Stage.maxWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMaxWidth() {
        // Байткод инструкций: 11
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.stage.Stage.maxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty maxWidthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.stage.Stage$8.<init>
        // Доступ к полям: javafx.stage.Stage.maxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMaxHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Stage.maxHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMaxHeight() {
        // Байткод инструкций: 11
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.stage.Stage.maxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty maxHeightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.stage.Stage$9.<init>
        // Доступ к полям: javafx.stage.Stage.maxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doVisibleChanging(boolean arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, javafx.stage.Stage.getPeer, javafx.stage.Stage.getOwner, javafx.stage.Window.getPeer, javafx.stage.Stage.getScene и другие...
        // Доступ к полям: javafx.geometry.NodeOrientation.RIGHT_TO_LEFT, javafx.stage.StageStyle.TRANSPARENT, com.sun.javafx.FXPermissions.CREATE_TRANSPARENT_WINDOW_PERMISSION, javafx.stage.StageStyle.UNDECORATED, javafx.stage.Stage.acc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doVisibleChanged(boolean arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: javafx.stage.Stage.getPeer, javafx.stage.Stage.isImportant, com.sun.javafx.tk.TKStage.setImportant, javafx.stage.Stage.isResizable, com.sun.javafx.tk.TKStage.setResizable и другие...
        // Доступ к полям: javafx.stage.Stage.icons, javafx.stage.Stage.inNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toFront() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.stage.Stage.getPeer, com.sun.javafx.tk.TKStage.toFront
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toBack() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.stage.Stage.getPeer, com.sun.javafx.tk.TKStage.toBack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.Stage.hide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.stage.Window getWindowOwner() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.Stage.getOwner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFullScreenExitKeyCombination(javafx.scene.input.KeyCombination arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.stage.Stage.fullScreenExitCombination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.input.KeyCombination getFullScreenExitKeyCombination() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.Stage.fullScreenExitCombination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fullScreenExitKeyProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.fullScreenExitCombination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFullScreenExitHint(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.stage.Stage.fullScreenExitHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getFullScreenExitHint() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.Stage.fullScreenExitHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fullScreenExitHintProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Stage.fullScreenExitHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
