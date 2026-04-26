package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/FileChooser.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class FileChooser {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.StringProperty title;
    private javafx.beans.property.ObjectProperty initialDirectory;
    private javafx.beans.property.ObjectProperty initialFileName;
    private javafx.collections.ObservableList extensionFilters;
    private javafx.beans.property.ObjectProperty selectedExtensionFilter;

    // ========== МЕТОДЫ ==========

    public FileChooser() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, javafx.collections.FXCollections.observableArrayList
        // Доступ к полям: javafx.stage.FileChooser.extensionFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.FileChooser.titleProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getTitle() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.stage.FileChooser.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.StringProperty titleProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "title"
        // Вызовы методов: javafx.beans.property.SimpleStringProperty.<init>
        // Доступ к полям: javafx.stage.FileChooser.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInitialDirectory(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.FileChooser.initialDirectoryProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.io.File getInitialDirectory() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.FileChooser.initialDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty initialDirectoryProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "initialDirectory"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.stage.FileChooser.initialDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInitialFileName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.FileChooser.initialFileNameProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getInitialFileName() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.FileChooser.initialFileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty initialFileNameProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "initialFileName"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.stage.FileChooser.initialFileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableList getExtensionFilters() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.FileChooser.extensionFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty selectedExtensionFilterProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "selectedExtensionFilter"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.stage.FileChooser.selectedExtensionFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSelectedExtensionFilter(javafx.stage.FileChooser$ExtensionFilter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.FileChooser.selectedExtensionFilterProperty, javafx.beans.property.ObjectProperty.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.stage.FileChooser$ExtensionFilter getSelectedExtensionFilter() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.FileChooser.selectedExtensionFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File showOpenDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.stage.FileChooser.showDialog, java.util.List.size, java.util.List.get
        // Доступ к полям: com.sun.javafx.tk.FileChooserType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List showOpenMultipleDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.stage.FileChooser.showDialog, java.util.List.size, java.util.Collections.unmodifiableList
        // Доступ к полям: com.sun.javafx.tk.FileChooserType.OPEN_MULTIPLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File showSaveDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.stage.FileChooser.showDialog, java.util.List.size, java.util.List.get
        // Доступ к полям: com.sun.javafx.tk.FileChooserType.SAVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.stage.FileChooser$ExtensionFilter findSelectedFilter(com.sun.glass.ui.CommonDialogs$ExtensionFilter arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.glass.ui.CommonDialogs$ExtensionFilter.getDescription, com.sun.glass.ui.CommonDialogs$ExtensionFilter.getExtensions, javafx.collections.ObservableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: javafx.stage.FileChooser.extensionFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List showDialog(javafx.stage.Window arg0, com.sun.javafx.tk.FileChooserType arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, javafx.stage.Window.getPeer, javafx.stage.FileChooser.getTitle, javafx.stage.FileChooser.getInitialDirectory, javafx.stage.FileChooser.getInitialFileName
        // Доступ к полям: javafx.stage.FileChooser.extensionFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
