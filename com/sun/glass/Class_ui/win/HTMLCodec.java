package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/HTMLCodec.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class HTMLCodec extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ENCODING = "UTF-8";
    public static final java.lang.String VERSION = "Version:";
    public static final java.lang.String START_HTML = "StartHTML:";
    public static final java.lang.String END_HTML = "EndHTML:";
    public static final java.lang.String START_FRAGMENT = "StartFragment:";
    public static final java.lang.String END_FRAGMENT = "EndFragment:";
    public static final java.lang.String START_SELECTION = "StartSelection:";
    public static final java.lang.String END_SELECTION = "EndSelection:";
    public static final java.lang.String START_FRAGMENT_CMT = "<!--StartFragment-->";
    public static final java.lang.String END_FRAGMENT_CMT = "<!--EndFragment-->";
    public static final java.lang.String SOURCE_URL = "SourceURL:";
    public static final java.lang.String DEF_SOURCE_URL = "about:blank";
    public static final java.lang.String EOLN = "
";
    private static final java.lang.String VERSION_NUM = "1.0";
    private static final int PADDED_WIDTH = 10;
    private final java.io.BufferedInputStream bufferedStream;
    private boolean descriptionParsed;
    private boolean closed;
    public static final int BYTE_BUFFER_LEN = 8192;
    public static final int CHAR_BUFFER_LEN = 2730;
    private static final java.lang.String FAILURE_MSG = "Unable to parse HTML description: ";
    private static final java.lang.String INVALID_MSG = " invalid";
    private long iHTMLStart;
    private long iHTMLEnd;
    private long iFragStart;
    private long iFragEnd;
    private long iSelStart;
    private long iSelEnd;
    private java.lang.String stBaseURL;
    private java.lang.String stVersion;
    private long iStartOffset;
    private long iEndOffset;
    private long iReadCount;
    private com.sun.glass.ui.win.EHTMLReadMode readMode;

    // ========== МЕТОДЫ ==========

    private static java.lang.String toPaddedString(int arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, java.util.Arrays.fill, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] convertToHTMLFormat(byte[] arg0) {
        // Байткод инструкций: 270
        // Строковые константы: "", "", "<HTML" и еще 33
        // Вызовы методов: java.lang.String.<init>, java.lang.String.toUpperCase, java.lang.String.indexOf, java.lang.String.length, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public HTMLCodec(java.io.InputStream arg0, com.sun.glass.ui.win.EHTMLReadMode arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.InputStream.<init>, java.io.BufferedInputStream.<init>
        // Доступ к полям: com.sun.glass.ui.win.HTMLCodec.descriptionParsed, com.sun.glass.ui.win.HTMLCodec.closed, com.sun.glass.ui.win.HTMLCodec.bufferedStream, com.sun.glass.ui.win.HTMLCodec.readMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.lang.String getBaseURL() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.win.HTMLCodec.parseDescription
        // Доступ к полям: com.sun.glass.ui.win.HTMLCodec.descriptionParsed, com.sun.glass.ui.win.HTMLCodec.stBaseURL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.String getVersion() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.win.HTMLCodec.parseDescription
        // Доступ к полям: com.sun.glass.ui.win.HTMLCodec.descriptionParsed, com.sun.glass.ui.win.HTMLCodec.stVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parseDescription() throws java.io.IOException {
        // Байткод инструкций: 346
        // Строковые константы: "Version:", "StartHTML:", "EndHTML:" и еще 9
        // Числовые константы: -1, -1, -1, -1, -1 и еще 2
        // Вызовы методов: java.io.BufferedInputStream.mark, java.io.InputStreamReader.<init>, java.io.BufferedReader.<init>, java.lang.String.length, java.io.BufferedReader.readLine и другие...
        // Доступ к полям: com.sun.glass.ui.win.HTMLCodec.stBaseURL, com.sun.glass.ui.win.HTMLCodec.stVersion, com.sun.glass.ui.win.HTMLCodec.iSelStart, com.sun.glass.ui.win.HTMLCodec.iSelEnd, com.sun.glass.ui.win.HTMLCodec.iFragStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int read() throws java.io.IOException {
        // Байткод инструкций: 47
        // Строковые константы: "Stream closed"
        // Числовые константы: -1
        // Вызовы методов: java.io.IOException.<init>, com.sun.glass.ui.win.HTMLCodec.parseDescription, java.io.BufferedInputStream.read
        // Доступ к полям: com.sun.glass.ui.win.HTMLCodec.closed, com.sun.glass.ui.win.HTMLCodec.descriptionParsed, com.sun.glass.ui.win.HTMLCodec.iEndOffset, com.sun.glass.ui.win.HTMLCodec.iReadCount, com.sun.glass.ui.win.HTMLCodec.bufferedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.BufferedInputStream.close
        // Доступ к полям: com.sun.glass.ui.win.HTMLCodec.closed, com.sun.glass.ui.win.HTMLCodec.bufferedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
