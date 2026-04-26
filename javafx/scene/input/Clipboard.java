package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/Clipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Clipboard {

    // ========== ПОЛЯ ==========
    private boolean contentPut;
    private final java.security.AccessControlContext acc;
    com.sun.javafx.tk.TKClipboard peer;
    private static javafx.scene.input.Clipboard systemClipboard;
    private static javafx.scene.input.Clipboard localClipboard;

    // ========== МЕТОДЫ ==========

    public static javafx.scene.input.Clipboard getSystemClipboard() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.PermissionHelper.checkClipboardPermission, javafx.scene.input.Clipboard.getSystemClipboardImpl, javafx.scene.input.Clipboard.getLocalClipboardImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Clipboard(com.sun.javafx.tk.TKClipboard arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.security.AccessController.getContext, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.lang.NullPointerException.<init>
        // Доступ к полям: javafx.scene.input.Clipboard.contentPut, javafx.scene.input.Clipboard.acc, javafx.scene.input.Clipboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void clear() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Clipboard.setContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.Set getContentTypes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.getContentTypes
        // Доступ к полям: javafx.scene.input.Clipboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean setContent(java.util.Map arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, com.sun.javafx.tk.TKClipboard.putContent, java.util.Map.size, java.util.Map.entrySet и другие...
        // Доступ к полям: javafx.scene.input.Clipboard.contentPut, javafx.scene.input.Clipboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object getContent(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.scene.input.Clipboard.getContentImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getContentImpl(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.TKClipboard.getContent
        // Доступ к полям: javafx.scene.input.Clipboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasContent(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, com.sun.javafx.tk.TKClipboard.hasContent
        // Доступ к полям: javafx.scene.input.Clipboard.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean hasString() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.input.Clipboard.hasContent
        // Доступ к полям: javafx.scene.input.DataFormat.PLAIN_TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String getString() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Clipboard.getContent
        // Доступ к полям: javafx.scene.input.DataFormat.PLAIN_TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasUrl() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.input.Clipboard.hasContent
        // Доступ к полям: javafx.scene.input.DataFormat.URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String getUrl() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Clipboard.getContent
        // Доступ к полям: javafx.scene.input.DataFormat.URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasHtml() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.input.Clipboard.hasContent
        // Доступ к полям: javafx.scene.input.DataFormat.HTML
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String getHtml() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Clipboard.getContent
        // Доступ к полям: javafx.scene.input.DataFormat.HTML
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasRtf() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.input.Clipboard.hasContent
        // Доступ к полям: javafx.scene.input.DataFormat.RTF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String getRtf() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Clipboard.getContent
        // Доступ к полям: javafx.scene.input.DataFormat.RTF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasImage() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.input.Clipboard.hasContent
        // Доступ к полям: javafx.scene.input.DataFormat.IMAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.image.Image getImage() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Clipboard.getContent
        // Доступ к полям: javafx.scene.input.DataFormat.IMAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasFiles() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.input.Clipboard.hasContent
        // Доступ к полям: javafx.scene.input.DataFormat.FILES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.util.List getFiles() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.Clipboard.getContent
        // Доступ к полям: javafx.scene.input.DataFormat.FILES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean contentPut() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.Clipboard.contentPut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static synchronized javafx.scene.input.Clipboard getSystemClipboardImpl() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getSystemClipboard, javafx.scene.input.Clipboard.<init>
        // Доступ к полям: javafx.scene.input.Clipboard.systemClipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized javafx.scene.input.Clipboard getLocalClipboardImpl() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.createLocalClipboard, javafx.scene.input.Clipboard.<init>
        // Доступ к полям: javafx.scene.input.Clipboard.localClipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
