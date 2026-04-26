package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/SevenZArchiveEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SevenZArchiveEntry implements org.apache.commons.compress.archivers.ArchiveEntry {

    // ========== ПОЛЯ ==========
    private java.lang.String name;
    private boolean hasStream;
    private boolean isDirectory;
    private boolean isAntiItem;
    private boolean hasCreationDate;
    private boolean hasLastModifiedDate;
    private boolean hasAccessDate;
    private long creationDate;
    private long lastModifiedDate;
    private long accessDate;
    private boolean hasWindowsAttributes;
    private int windowsAttributes;
    private boolean hasCrc;
    private long crc;
    private long compressedCrc;
    private long size;
    private long compressedSize;
    private java.lang.Iterable contentMethods;

    // ========== МЕТОДЫ ==========

    public SevenZArchiveEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasStream() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHasStream(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDirectory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDirectory(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAntiItem() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.isAntiItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAntiItem(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.isAntiItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getHasCreationDate() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasCreationDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHasCreationDate(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasCreationDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getCreationDate() {
        // Байткод инструкций: 13
        // Строковые константы: "The entry doesn't have this ti..."
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.ntfsTimeToJavaTime, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasCreationDate, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.creationDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCreationDate(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.creationDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCreationDate(java.util.Date arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.javaTimeToNtfsTime
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasCreationDate, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.creationDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getHasLastModifiedDate() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasLastModifiedDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHasLastModifiedDate(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasLastModifiedDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getLastModifiedDate() {
        // Байткод инструкций: 13
        // Строковые константы: "The entry doesn't have this ti..."
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.ntfsTimeToJavaTime, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasLastModifiedDate, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.lastModifiedDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLastModifiedDate(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.lastModifiedDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLastModifiedDate(java.util.Date arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.javaTimeToNtfsTime
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasLastModifiedDate, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.lastModifiedDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getHasAccessDate() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasAccessDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHasAccessDate(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasAccessDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getAccessDate() {
        // Байткод инструкций: 13
        // Строковые константы: "The entry doesn't have this ti..."
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.ntfsTimeToJavaTime, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasAccessDate, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.accessDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAccessDate(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.accessDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAccessDate(java.util.Date arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.javaTimeToNtfsTime
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasAccessDate, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.accessDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getHasWindowsAttributes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasWindowsAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHasWindowsAttributes(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasWindowsAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWindowsAttributes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.windowsAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setWindowsAttributes(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.windowsAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getHasCrc() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHasCrc(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCrc() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setCrc(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCrcValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setCrcValue(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getCompressedCrc() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.compressedCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setCompressedCrc(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.compressedCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getCompressedCrcValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.compressedCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void setCompressedCrcValue(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.compressedCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setSize(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getCompressedSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.compressedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void setCompressedSize(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.compressedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentMethods(java.lang.Iterable arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.LinkedList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.LinkedList.addLast
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.contentMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Iterable getContentMethods() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.contentMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date ntfsTimeToJavaTime(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "GMT+0"
        // Числовые константы: 10000
        // Вызовы методов: java.util.Calendar.getInstance, java.util.TimeZone.getTimeZone, java.util.Calendar.setTimeZone, java.util.Calendar.set, java.util.Calendar.getTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long javaTimeToNtfsTime(java.util.Date arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "GMT+0"
        // Числовые константы: 1000, 10
        // Вызовы методов: java.util.Calendar.getInstance, java.util.TimeZone.getTimeZone, java.util.Calendar.setTimeZone, java.util.Calendar.set, java.util.Date.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
