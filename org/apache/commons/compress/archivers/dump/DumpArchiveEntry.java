package org.apache.commons.compress.archivers.dump;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/dump/DumpArchiveEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DumpArchiveEntry implements org.apache.commons.compress.archivers.ArchiveEntry {

    // ========== ПОЛЯ ==========
    private java.lang.String name;
    private org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE type;
    private int mode;
    private java.util.Set permissions;
    private long size;
    private long atime;
    private long mtime;
    private int uid;
    private int gid;
    private final org.apache.commons.compress.archivers.dump.DumpArchiveSummary summary;
    private final org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader header;
    private java.lang.String simpleName;
    private java.lang.String originalName;
    private int volume;
    private long offset;
    private int ino;
    private int nlink;
    private long ctime;
    private int generation;
    private boolean isDeleted;

    // ========== МЕТОДЫ ==========

    public DumpArchiveEntry() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptySet, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.UNKNOWN, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.permissions, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.summary, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DumpArchiveEntry(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptySet, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.<init>, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.setName
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.UNKNOWN, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.permissions, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.summary, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DumpArchiveEntry(java.lang.String arg0, java.lang.String arg1, int arg2, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptySet, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.<init>, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.setType, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.setName
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.UNKNOWN, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.permissions, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.summary, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getSimpleName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.simpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setSimpleName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.simpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIno() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.getIno
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNlink() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.nlink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setNlink(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.nlink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getCreationTime() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.ctime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCreationTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Date.getTime
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.ctime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGeneration() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.generation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setGeneration(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.generation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDeleted() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.isDeleted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDeleted(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.isDeleted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setOffset(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVolume() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.volume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setVolume(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.volume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.dump.DumpArchiveConstants$SEGMENT_TYPE getHeaderType() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.getType
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getHeaderCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.getCount
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeaderHoles() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.getHoles
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSparseRecord(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.getCdata
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.ino
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals, org.apache.commons.compress.archivers.dump.DumpArchiveSummary.equals и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.ino, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.summary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.commons.compress.archivers.dump.DumpArchiveEntry parse(byte[] arg0) {
        // Байткод инструкций: 170
        // Числовые константы: 1000, 1000, 1000
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.<init>, org.apache.commons.compress.archivers.dump.DumpArchiveUtil.convert32, org.apache.commons.compress.archivers.dump.DumpArchiveConstants$SEGMENT_TYPE.find, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.access$002, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.access$102 и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.ino, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.nlink, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.ctime, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.generation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update(byte[] arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveUtil.convert32, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.access$102, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.access$302, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.access$402, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TapeSegmentHeader.access$300 и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getOriginalName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.originalName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setName(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "/", "/", "./"
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.isDirectory, java.lang.String.endsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.originalName, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getLastModifiedDate() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.mtime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirectory() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.DIRECTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFile() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.FILE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSocket() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.SOCKET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isChrDev() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.CHRDEV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBlkDev() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.BLKDEV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFifo() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type, org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE.FIFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE getType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setType(org.apache.commons.compress.archivers.dump.DumpArchiveEntry$TYPE arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMode(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry$PERMISSION.find
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.mode, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.permissions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getPermissions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.permissions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getSize() {
        // Байткод инструкций: 10
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.isDirectory
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getEntrySize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setSize(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLastModifiedDate(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Date.getTime
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.mtime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getAccessTime() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.atime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAccessTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Date.getTime
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.atime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getUserId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setUserId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGroupId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setGroupId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
