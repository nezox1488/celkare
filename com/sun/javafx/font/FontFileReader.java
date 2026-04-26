package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontFileReader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FontFileReader implements com.sun.javafx.font.FontConstants {

    // ========== ПОЛЯ ==========
    java.lang.String filename;
    long filesize;
    java.io.RandomAccessFile raFile;
    private static final int READBUFFERSIZE = 1024;
    private byte[] readBuffer;
    private int readBufferLen;
    private int readBufferStart;

    // ========== МЕТОДЫ ==========

    public FontFileReader(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.FontFileReader.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFilename() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.FontFileReader.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized boolean openFile() throws java.security.PrivilegedActionException {
        // Байткод инструкций: 29
        // Вызовы методов: java.security.AccessController.doPrivileged, java.io.RandomAccessFile.length
        // Доступ к полям: com.sun.javafx.font.FontFileReader.raFile, com.sun.javafx.font.FontFileReader.filesize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void closeFile() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.RandomAccessFile.close
        // Доступ к полям: com.sun.javafx.font.FontFileReader.raFile, com.sun.javafx.font.FontFileReader.readBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized long getLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.FontFileReader.filesize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.RandomAccessFile.seek
        // Доступ к полям: com.sun.javafx.font.FontFileReader.raFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized int readFromFile(byte[] arg0, long arg1, int arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.RandomAccessFile.seek, java.io.RandomAccessFile.read, java.io.IOException.printStackTrace
        // Доступ к полям: com.sun.javafx.font.FontFileReader.raFile, com.sun.javafx.font.PrismFontFactory.debugFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized com.sun.javafx.font.FontFileReader$Buffer readBlock(int arg0, int arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: com.sun.javafx.font.FontFileReader$Buffer.<init>, com.sun.javafx.font.FontFileReader.readFromFile и другие...
        // Доступ к полям: com.sun.javafx.font.FontFileReader.readBuffer, com.sun.javafx.font.FontFileReader.readBufferLen, com.sun.javafx.font.FontFileReader.readBufferStart, com.sun.javafx.font.FontFileReader.filesize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.io.RandomAccessFile lambda$openFile$0() {
        // Байткод инструкций: 13
        // Строковые константы: "r"
        // Вызовы методов: java.io.RandomAccessFile.<init>
        // Доступ к полям: com.sun.javafx.font.FontFileReader.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
