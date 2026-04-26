package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/Dragboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Dragboard extends javafx.scene.input.Clipboard {

    // ========== ПОЛЯ ==========
    private boolean dataAccessRestricted;

    // ========== МЕТОДЫ ==========

    Dragboard(com.sun.javafx.tk.TKClipboard arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.input.Clipboard.<init>
        // Доступ к полям: javafx.scene.input.Dragboard.dataAccessRestricted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object getContentImpl(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.PermissionHelper.checkClipboardPermission, javafx.scene.input.Clipboard.getContentImpl
        // Доступ к полям: javafx.scene.input.Dragboard.dataAccessRestricted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Set getTransferModes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.getTransferModes
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.tk.TKClipboard getPeer() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.scene.input.Dragboard createDragboard(com.sun.javafx.tk.TKClipboard arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Dragboard.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDragView(javafx.scene.image.Image arg0, double arg1, double arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.setDragView, com.sun.javafx.tk.TKClipboard.setDragViewOffsetX, com.sun.javafx.tk.TKClipboard.setDragViewOffsetY
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragView(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.setDragView
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragViewOffsetX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.setDragViewOffsetX
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragViewOffsetY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.setDragViewOffsetY
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.Image getDragView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.getDragView
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDragViewOffsetX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.getDragViewOffsetX
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDragViewOffsetY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.getDragViewOffsetY
        // Доступ к полям: javafx.scene.input.Dragboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
