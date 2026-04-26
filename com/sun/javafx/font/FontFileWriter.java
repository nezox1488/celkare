package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontFileWriter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FontFileWriter implements com.sun.javafx.font.FontConstants {

    // ========== ПОЛЯ ==========
    byte[] header;
    int pos;
    int headerPos;
    int writtenBytes;
    com.sun.javafx.font.FontFileWriter$FontTracker tracker;
    java.io.File file;
    java.io.RandomAccessFile raFile;

    // ========== МЕТОДЫ ==========

    public FontFileWriter() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.font.FontFileWriter.hasTempPermission, com.sun.javafx.font.FontFileWriter$FontTracker.getTracker
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setLength(int arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "File not open"
        // Вызовы методов: java.io.IOException.<init>, com.sun.javafx.font.FontFileWriter.checkTracker, java.io.RandomAccessFile.setLength
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.raFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void seek(int arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "File not open"
        // Вызовы методов: java.io.IOException.<init>, java.io.RandomAccessFile.seek
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.raFile, com.sun.javafx.font.FontFileWriter.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.File getFile() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File openFile() throws java.security.PrivilegedActionException {
        // Байткод инструкций: 49
        // Вызовы методов: java.security.AccessController.doPrivileged, com.sun.javafx.font.FontFileWriter$FontTracker.add, com.sun.javafx.font.FontFileWriter$FontTracker.set, java.io.File.getPath, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.pos, com.sun.javafx.font.FontFileWriter.writtenBytes, com.sun.javafx.font.FontFileWriter.file, com.sun.javafx.font.FontFileWriter.tracker, com.sun.javafx.font.FontFileWriter.raFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void closeFile() throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.io.RandomAccessFile.seek, java.io.RandomAccessFile.write, java.io.RandomAccessFile.close, com.sun.javafx.font.FontFileWriter$FontTracker.remove
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.header, com.sun.javafx.font.FontFileWriter.raFile, com.sun.javafx.font.FontFileWriter.tracker, com.sun.javafx.font.FontFileWriter.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deleteFile() {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker.subBytes, com.sun.javafx.font.FontFileWriter.closeFile, java.security.AccessController.doPrivileged, java.io.File.getPath, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.file, com.sun.javafx.font.FontFileWriter.tracker, com.sun.javafx.font.FontFileWriter.writtenBytes, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTracking() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void checkTracker(int arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Строковые константы: "File too big.", "Total files too big."
        // Числовые константы: 33554432, 335544320
        // Вызовы методов: java.io.IOException.<init>, com.sun.javafx.font.FontFileWriter$FontTracker.getNumBytes
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.tracker, com.sun.javafx.font.FontFileWriter.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.checkTracker, com.sun.javafx.font.FontFileWriter$FontTracker.addBytes
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.tracker, com.sun.javafx.font.FontFileWriter.writtenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setHeaderPos(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.headerPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeHeader(int arg0, short arg1) throws java.io.IOException {
        // Байткод инструкций: 101
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.checkSize, com.sun.javafx.font.FontFileWriter.setHeaderPos, com.sun.javafx.font.FontFileWriter.writeInt, com.sun.javafx.font.FontFileWriter.writeShort и другие...
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeDirectoryEntry(int arg0, int arg1, int arg2, int arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.setHeaderPos, com.sun.javafx.font.FontFileWriter.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeInt(int arg0) throws java.io.IOException {
        // Байткод инструкций: 63
        // Числовые константы: -16777216, 16711680, 65280
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.header, com.sun.javafx.font.FontFileWriter.headerPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeShort(short arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Числовые константы: 65280
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.header, com.sun.javafx.font.FontFileWriter.headerPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeBytes(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeBytes(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.checkSize, java.io.RandomAccessFile.write
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.raFile, com.sun.javafx.font.FontFileWriter.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean hasTempPermission() {
        // Байткод инструкций: 31
        // Строковые константы: "+JXF", ".tmp"
        // Вызовы методов: java.lang.System.getSecurityManager, java.nio.file.Files.createTempFile, java.nio.file.Path.toFile, java.io.File.delete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Void lambda$deleteFile$2() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.File.delete
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.io.RandomAccessFile lambda$openFile$1() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Строковые константы: "rw"
        // Вызовы методов: java.io.RandomAccessFile.<init>
        // Доступ к полям: com.sun.javafx.font.FontFileWriter.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.File lambda$openFile$0() throws java.lang.Exception {
        // Байткод инструкций: 16
        // Строковые константы: "+JXF", ".tmp", "Unable to create temporary fil..."
        // Вызовы методов: java.nio.file.Files.createTempFile, java.nio.file.Path.toFile, java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
