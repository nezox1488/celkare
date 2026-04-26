package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinSystemClipboard$MimeTypeParser.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinSystemClipboard$MimeTypeParser {

    // ========== ПОЛЯ ==========
    protected static final java.lang.String externalBodyMime = "message/external-body";
    protected java.lang.String mime;
    protected boolean bInMemoryFile;
    protected int index;

    // ========== МЕТОДЫ ==========

    public WinSystemClipboard$MimeTypeParser() {
        // Байткод инструкций: 6
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinSystemClipboard$MimeTypeParser(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(java.lang.String arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "message/external-body", ";", "" и еще 4
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.split, java.lang.String.trim, java.lang.String.equalsIgnoreCase, java.lang.Integer.parseInt и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.mime, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.bInMemoryFile, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.mime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isInMemoryFile() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.bInMemoryFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
