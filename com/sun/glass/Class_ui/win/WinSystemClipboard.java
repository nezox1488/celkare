package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinSystemClipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WinSystemClipboard extends com.sun.glass.ui.SystemClipboard {

    // ========== ПОЛЯ ==========
    private long ptr;
    static final byte[] terminator;
    static final java.lang.String defaultCharset = "UTF-16LE";
    static final java.lang.String RTFCharset = "US-ASCII";

    // ========== МЕТОДЫ ==========

    private static native void initIDs();

    protected WinSystemClipboard(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.SystemClipboard.<init>, com.sun.glass.ui.win.WinSystemClipboard.create
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final long getPtr() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected native boolean isOwner();

    protected native void create();

    protected native void dispose();

    protected native void push(java.lang.Object[] arg0, int arg1);

    protected native boolean pop();

    private byte[] fosSerialize(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 252
        // Строковые константы: "text/html", "(\n||\n)", "\n" и еще 8
        // Вызовы методов: com.sun.glass.ui.win.WinSystemClipboard.getLocalData, java.nio.ByteBuffer.array, java.lang.String.equals, com.sun.glass.ui.win.WinHTMLCodec.encode, java.lang.String.replaceAll и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard.terminator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void pushToSystem(java.util.HashMap arg0, int arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.HashMap.keySet, java.util.HashSet.<init>, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.<init>, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native byte[] popBytes(java.lang.String arg0, long arg1);

    protected final java.lang.Object popFromSystem(java.lang.String arg0) {
        // Байткод инструкций: 229
        // Строковые константы: "text/plain", "text/uri-list", "UTF-16LE" и еще 17
        // Вызовы методов: com.sun.glass.ui.win.WinSystemClipboard.pop, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.<init>, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.getMime, com.sun.glass.ui.win.WinSystemClipboard$MimeTypeParser.getIndex, com.sun.glass.ui.win.WinSystemClipboard.popBytes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private native java.lang.String[] popMimesFromSystem();

    protected final java.lang.String[] mimesFromSystem() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.win.WinSystemClipboard.pop, com.sun.glass.ui.win.WinSystemClipboard.popMimesFromSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Windows System Clipboard"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void close() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.win.WinSystemClipboard.dispose
        // Доступ к полям: com.sun.glass.ui.win.WinSystemClipboard.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void pushTargetActionToSystem(int arg0);

    private native int popSupportedSourceActions();

    protected int supportedSourceActionsFromSystem() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.win.WinSystemClipboard.pop, com.sun.glass.ui.win.WinSystemClipboard.popSupportedSourceActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
