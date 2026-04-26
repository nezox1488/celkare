package org.apache.commons.compress.archivers.cpio;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/cpio/CpioArchiveEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CpioArchiveEntry implements org.apache.commons.compress.archivers.cpio.CpioConstants, org.apache.commons.compress.archivers.ArchiveEntry {

    // ========== ПОЛЯ ==========
    private final short fileFormat;
    private final int headerSize;
    private final int alignmentBoundary;
    private long chksum;
    private long filesize;
    private long gid;
    private long inode;
    private long maj;
    private long min;
    private long mode;
    private long mtime;
    private java.lang.String name;
    private long nlink;
    private long rmaj;
    private long rmin;
    private long uid;

    // ========== МЕТОДЫ ==========

    public CpioArchiveEntry(short arg0) {
        // Байткод инструкций: 83
        // Строковые константы: "Unknown header type"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.chksum, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.filesize, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.gid, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.inode, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.maj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveEntry(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveEntry(short arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveEntry(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveEntry(short arg0, java.lang.String arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveEntry(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveEntry(short arg0, java.io.File arg1, java.lang.String arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "Cannot determine type of file "
        // Числовые константы: 16384, 32768, 1000
        // Вызовы методов: java.io.File.isFile, java.io.File.length, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>, java.io.File.isDirectory, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkNewFormat() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.fileFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkOldFormat() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.fileFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getChksum() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.chksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getDevice() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkOldFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getDeviceMaj() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.maj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getDeviceMin() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.filesize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public short getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.fileFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getGID() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getHeaderSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.headerSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAlignmentBoundary() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.alignmentBoundary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeaderPadCount() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.alignmentBoundary, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.headerSize, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDataPadCount() {
        // Байткод инструкций: 26
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.alignmentBoundary, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.filesize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getInode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.inode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMode() {
        // Байткод инструкций: 17
        // Строковые константы: "TRAILER!!!"
        // Числовые константы: 32768
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getNumberOfLinks() {
        // Байткод инструкций: 18
        // Числовые константы: 2
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.isDirectory
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.nlink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRemoteDevice() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkOldFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.rmin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRemoteDeviceMaj() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.rmaj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRemoteDeviceMin() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.rmin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mtime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Date getLastModifiedDate() {
        // Байткод инструкций: 8
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getTime, java.util.Date.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getUID() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isBlockDevice() {
        // Байткод инструкций: 12
        // Числовые константы: 24576
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCharacterDevice() {
        // Байткод инструкций: 12
        // Числовые константы: 8192
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDirectory() {
        // Байткод инструкций: 12
        // Числовые константы: 16384
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNetwork() {
        // Байткод инструкций: 12
        // Числовые константы: 36864
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPipe() {
        // Байткод инструкций: 12
        // Числовые константы: 4096
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRegularFile() {
        // Байткод инструкций: 12
        // Числовые константы: 32768
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSocket() {
        // Байткод инструкций: 12
        // Числовые константы: 49152
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSymbolicLink() {
        // Байткод инструкций: 12
        // Числовые константы: 40960
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.fileType
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setChksum(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.chksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDevice(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkOldFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDeviceMaj(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.maj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDeviceMin(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSize(long arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "invalid entry size <", ">"
        // Числовые константы: 4294967295
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.filesize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGID(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setInode(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.inode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMode(long arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Unknown mode. Full: ", " Masked: "
        // Числовые константы: 61440
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Long.toHexString, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNumberOfLinks(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.nlink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRemoteDevice(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkOldFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.rmin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRemoteDeviceMaj(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.rmaj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRemoteDeviceMin(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.checkNewFormat
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.rmin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.mtime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setUID(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
