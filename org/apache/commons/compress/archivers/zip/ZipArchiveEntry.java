package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipArchiveEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ZipArchiveEntry extends java.util.zip.ZipEntry implements org.apache.commons.compress.archivers.ArchiveEntry {

    // ========== ПОЛЯ ==========
    public static final int PLATFORM_UNIX = 3;
    public static final int PLATFORM_FAT = 0;
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_SHIFT = 16;
    private static final byte[] EMPTY;
    private int method;
    private long size;
    private int internalAttributes;
    private int platform;
    private long externalAttributes;
    private java.util.LinkedHashMap extraFields;
    private org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData unparseableExtra;
    private java.lang.String name;
    private byte[] rawName;
    private org.apache.commons.compress.archivers.zip.GeneralPurposeBit gpb;

    // ========== МЕТОДЫ ==========

    public ZipArchiveEntry(java.lang.String arg0) {
        // Байткод инструкций: 39
        // Числовые константы: -1
        // Вызовы методов: java.util.zip.ZipEntry.<init>, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setName
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.method, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.size, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.internalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.platform, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.externalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipArchiveEntry(java.util.zip.ZipEntry arg0) throws java.util.zip.ZipException {
        // Байткод инструкций: 64
        // Числовые константы: -1
        // Вызовы методов: java.util.zip.ZipEntry.<init>, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.<init>, java.util.zip.ZipEntry.getName, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setName, java.util.zip.ZipEntry.getExtra и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.method, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.size, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.internalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.platform, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.externalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipArchiveEntry(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws java.util.zip.ZipException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getInternalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setInternalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExternalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExternalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ZipArchiveEntry() {
        // Байткод инструкций: 4
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipArchiveEntry(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "/", "/"
        // Вызовы методов: java.io.File.isDirectory, java.lang.String.endsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.zip.ZipEntry.clone, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getInternalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setInternalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExternalAttributes, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExternalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMethod(int arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "ZIP compression method can not..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getInternalAttributes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.internalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setInternalAttributes(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.internalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getExternalAttributes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.externalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setExternalAttributes(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.externalAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setUnixMode(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.isDirectory, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExternalAttributes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getUnixMode() {
        // Байткод инструкций: 16
        // Числовые константы: 65535
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExternalAttributes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isUnixSymlink() {
        // Байткод инструкций: 12
        // Числовые константы: 40960, 40960
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getUnixMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getPlatform() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void setPlatform(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setExtraFields(org.apache.commons.compress.archivers.zip.ZipExtraField[] arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.LinkedHashMap.<init>, org.apache.commons.compress.archivers.zip.ZipExtraField.getHeaderId, java.util.LinkedHashMap.put, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExtra
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.extraFields, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.unparseableExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipExtraField[] getExtraFields() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipExtraField[] getExtraFields(boolean arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.LinkedHashMap.values, java.util.ArrayList.<init>, java.util.List.add, java.util.List.toArray
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.extraFields, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.unparseableExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addExtraField(org.apache.commons.compress.archivers.zip.ZipExtraField arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.LinkedHashMap.<init>, org.apache.commons.compress.archivers.zip.ZipExtraField.getHeaderId, java.util.LinkedHashMap.put, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExtra
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.unparseableExtra, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.extraFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAsFirstExtraField(org.apache.commons.compress.archivers.zip.ZipExtraField arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.LinkedHashMap.<init>, org.apache.commons.compress.archivers.zip.ZipExtraField.getHeaderId, java.util.LinkedHashMap.put, java.util.LinkedHashMap.remove, java.util.LinkedHashMap.putAll
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.unparseableExtra, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.extraFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeExtraField(org.apache.commons.compress.archivers.zip.ZipShort arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.NoSuchElementException.<init>, java.util.LinkedHashMap.remove, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExtra
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.extraFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeUnparseableExtraFieldData() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExtra
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.unparseableExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipExtraField getExtraField(org.apache.commons.compress.archivers.zip.ZipShort arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.LinkedHashMap.get
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.extraFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData getUnparseableExtraFieldData() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.unparseableExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setExtra(byte[] arg0) throws java.lang.RuntimeException {
        // Байткод инструкций: 35
        // Строковые константы: "Error parsing extra fields for...", " - "
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.parse, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.mergeExtraFields, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExtraFieldUtils$UnparseableExtraField.READ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setExtra() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraFields, org.apache.commons.compress.archivers.zip.ExtraFieldUtils.mergeLocalFileDataData, java.util.zip.ZipEntry.setExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCentralDirectoryExtra(byte[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.parse, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.mergeExtraFields, java.util.zip.ZipException.getMessage, java.lang.RuntimeException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExtraFieldUtils$UnparseableExtraField.READ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getLocalFileDataExtra() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtra
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryExtra() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraFields, org.apache.commons.compress.archivers.zip.ExtraFieldUtils.mergeCentralDirectoryData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.zip.ZipEntry.getName
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirectory() {
        // Байткод инструкций: 5
        // Строковые константы: "/"
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, java.lang.String.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setName(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "/"
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getPlatform, java.lang.String.indexOf, java.lang.String.replace
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setSize(long arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "invalid entry size"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setName(java.lang.String arg0, byte[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setName
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.rawName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getRawName() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.rawName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.compress.archivers.zip.GeneralPurposeBit getGeneralPurposeBit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.gpb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setGeneralPurposeBit(org.apache.commons.compress.archivers.zip.GeneralPurposeBit arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.gpb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void mergeExtraFields(org.apache.commons.compress.archivers.zip.ZipExtraField[] arg0, boolean arg1) throws java.util.zip.ZipException {
        // Байткод инструкций: 74
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setExtraFields, org.apache.commons.compress.archivers.zip.ZipExtraField.getHeaderId, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraField, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.addExtraField, org.apache.commons.compress.archivers.zip.ZipExtraField.getLocalFileDataData и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.extraFields, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.unparseableExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getLastModifiedDate() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getTime, java.util.Date.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 129
        // Строковые константы: "", ""
        // Вызовы методов: java.lang.Object.getClass, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, java.lang.String.equals, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getComment, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getTime и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.gpb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
