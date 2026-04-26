package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/DirectoryChooser.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class DirectoryChooser {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.StringProperty title;
    private javafx.beans.property.ObjectProperty initialDirectory;

    // ========== МЕТОДЫ ==========

    public DirectoryChooser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.DirectoryChooser.titleProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getTitle() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.stage.DirectoryChooser.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.StringProperty titleProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "title"
        // Вызовы методов: javafx.beans.property.SimpleStringProperty.<init>
        // Доступ к полям: javafx.stage.DirectoryChooser.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInitialDirectory(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.DirectoryChooser.initialDirectoryProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.io.File getInitialDirectory() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.DirectoryChooser.initialDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty initialDirectoryProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "initialDirectory"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.stage.DirectoryChooser.initialDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File showDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, javafx.stage.Window.getPeer, javafx.stage.DirectoryChooser.getTitle, javafx.stage.DirectoryChooser.getInitialDirectory, com.sun.javafx.tk.Toolkit.showDirectoryChooser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
