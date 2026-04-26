package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$DropTargetListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$DropTargetListener implements com.sun.javafx.tk.TKDropTargetListener {

    // ========== ПОЛЯ ==========
    final javafx.scene.Scene this$0;

    // ========== МЕТОДЫ ==========

    Scene$DropTargetListener(javafx.scene.Scene arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.Scene$DropTargetListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.input.TransferMode dragEnter(double arg0, double arg1, double arg2, double arg3, javafx.scene.input.TransferMode arg4, com.sun.javafx.tk.TKClipboard arg5) {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.scene.Scene$DnDGesture.<init>, com.sun.javafx.scene.input.DragboardHelper.createDragboard, javafx.scene.Scene.pick, javafx.scene.input.DragEvent.<init>, javafx.scene.Scene$DnDGesture.processTargetEnterOver
        // Доступ к полям: javafx.scene.Scene$DropTargetListener.this$0, javafx.scene.Scene.dndGesture, javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.input.DragEvent.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.TransferMode dragOver(double arg0, double arg1, double arg2, double arg3, javafx.scene.input.TransferMode arg4) {
        // Байткод инструкций: 48
        // Строковые константы: "GOT A dragOver when dndGesture...", "dndGesture.dragboard is null i..."
        // Вызовы методов: java.io.PrintStream.println, java.lang.RuntimeException.<init>, javafx.scene.Scene.pick, javafx.scene.input.DragEvent.<init>, javafx.scene.Scene$DnDGesture.processTargetEnterOver
        // Доступ к полям: javafx.scene.Scene$DropTargetListener.this$0, javafx.scene.Scene.dndGesture, java.lang.System.err, javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.input.DragEvent.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dragExit(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 62
        // Строковые константы: "GOT A dragExit when dndGesture...", "dndGesture.dragboard is null i..."
        // Вызовы методов: java.io.PrintStream.println, java.lang.RuntimeException.<init>, javafx.scene.Scene.pick, javafx.scene.input.DragEvent.<init>, javafx.scene.Scene$DnDGesture.processTargetExit и другие...
        // Доступ к полям: javafx.scene.Scene$DropTargetListener.this$0, javafx.scene.Scene.dndGesture, java.lang.System.err, javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.input.DragEvent.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.input.TransferMode drop(double arg0, double arg1, double arg2, double arg3, javafx.scene.input.TransferMode arg4) {
        // Байткод инструкций: 92
        // Строковые константы: "GOT A drop when dndGesture is ...", "dndGesture.dragboard is null i..."
        // Вызовы методов: java.io.PrintStream.println, java.lang.RuntimeException.<init>, javafx.scene.Scene.pick, javafx.scene.input.DragEvent.<init>, com.sun.javafx.scene.input.DragboardHelper.setDataAccessRestriction и другие...
        // Доступ к полям: javafx.scene.Scene$DropTargetListener.this$0, javafx.scene.Scene.dndGesture, java.lang.System.err, javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.input.DragEvent.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
