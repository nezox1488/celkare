package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Clipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Clipboard {

    // ========== ПОЛЯ ==========
    public static final java.lang.String TEXT_TYPE = "text/plain";
    public static final java.lang.String HTML_TYPE = "text/html";
    public static final java.lang.String RTF_TYPE = "text/rtf";
    public static final java.lang.String URI_TYPE = "text/uri-list";
    public static final java.lang.String FILE_LIST_TYPE = "application/x-java-file-list";
    public static final java.lang.String RAW_IMAGE_TYPE = "application/x-java-rawimage";
    public static final java.lang.String DRAG_IMAGE = "application/x-java-drag-image";
    public static final java.lang.String DRAG_IMAGE_OFFSET = "application/x-java-drag-image-offset";
    public static final java.lang.String IE_URL_SHORTCUT_FILENAME = "text/ie-shortcut-filename";
    public static final int ACTION_NONE = 0;
    public static final int ACTION_COPY = 1;
    public static final int ACTION_MOVE = 2;
    public static final int ACTION_REFERENCE = 1073741824;
    public static final int ACTION_COPY_OR_MOVE = 3;
    public static final int ACTION_ANY = 1342177279;
    public static final java.lang.String DND = "DND";
    public static final java.lang.String SYSTEM = "SYSTEM";
    public static final java.lang.String SELECTION = "SELECTION";
    private static final java.util.Map clipboards;
    private static final com.sun.glass.ui.delegate.ClipboardDelegate delegate;
    private final java.util.HashSet assistants;
    private final java.lang.String name;
    private final java.lang.Object localDataProtector;
    private java.util.HashMap localSharedData;
    private com.sun.glass.ui.ClipboardAssistance dataSource;
    protected int supportedActions;

    // ========== МЕТОДЫ ==========

    protected Clipboard(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Clipboard.assistants, com.sun.glass.ui.Clipboard.localDataProtector, com.sun.glass.ui.Clipboard.supportedActions, com.sun.glass.ui.Clipboard.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(com.sun.glass.ui.ClipboardAssistance arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashSet.add
        // Доступ к полям: com.sun.glass.ui.Clipboard.assistants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.sun.glass.ui.ClipboardAssistance arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashSet.remove, java.util.HashSet.isEmpty, java.util.Map.remove, com.sun.glass.ui.Clipboard.close и другие...
        // Доступ к полям: com.sun.glass.ui.Clipboard.localDataProtector, com.sun.glass.ui.Clipboard.dataSource, com.sun.glass.ui.Clipboard.assistants, com.sun.glass.ui.Clipboard.clipboards, com.sun.glass.ui.Clipboard.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setSharedData(com.sun.glass.ui.ClipboardAssistance arg0, java.util.HashMap arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashMap.clone
        // Доступ к полям: com.sun.glass.ui.Clipboard.localDataProtector, com.sun.glass.ui.Clipboard.localSharedData, com.sun.glass.ui.Clipboard.supportedActions, com.sun.glass.ui.Clipboard.dataSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(com.sun.glass.ui.ClipboardAssistance arg0, java.util.HashMap arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.setSharedData, com.sun.glass.ui.Clipboard.contentChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSupportedSourceActions() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Clipboard.supportedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setTargetAction(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.actionPerformed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contentChanged() {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashSet.clone, java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.glass.ui.Clipboard.assistants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void actionPerformed(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.ClipboardAssistance.actionPerformed
        // Доступ к полям: com.sun.glass.ui.Clipboard.localDataProtector, com.sun.glass.ui.Clipboard.dataSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getData(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashMap.get, com.sun.glass.ui.DelayedCallback.providedData
        // Доступ к полям: com.sun.glass.ui.Clipboard.localDataProtector, com.sun.glass.ui.Clipboard.localSharedData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getMimeTypes() {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashMap.keySet, java.util.Set.size, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.glass.ui.Clipboard.localDataProtector, com.sun.glass.ui.Clipboard.localSharedData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static com.sun.glass.ui.Clipboard get(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.Map.keySet, java.util.Set.contains, com.sun.glass.ui.delegate.ClipboardDelegate.createClipboard, com.sun.glass.ui.Clipboard.<init>
        // Доступ к полям: com.sun.glass.ui.Clipboard.clipboards, com.sun.glass.ui.Clipboard.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Pixels getPixelsForRawImage(byte[] arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.getInt, com.sun.glass.ui.Application.GetApplication, java.nio.ByteBuffer.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.sun.glass.ui.Clipboard.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void close() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Clipboard.localDataProtector, com.sun.glass.ui.Clipboard.dataSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Clipboard.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getActionString(int arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "", "copy", "move" и еще 2
        // Числовые константы: 1073741824
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.StringBuilder.<init>, java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
