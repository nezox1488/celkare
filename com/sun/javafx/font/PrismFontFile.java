package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PrismFontFile.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PrismFontFile implements com.sun.javafx.font.FontResource, com.sun.javafx.font.FontConstants {

    // ========== ПОЛЯ ==========
    private int fontInstallationType;
    java.lang.String familyName;
    java.lang.String fullName;
    java.lang.String psName;
    java.lang.String localeFamilyName;
    java.lang.String localeFullName;
    java.lang.String styleName;
    java.lang.String localeStyleName;
    java.lang.String filename;
    int filesize;
    com.sun.javafx.font.FontFileReader filereader;
    int numGlyphs;
    short indexToLocFormat;
    int fontIndex;
    boolean isCFF;
    boolean isEmbedded;
    boolean isCopy;
    boolean isTracked;
    boolean isDecoded;
    boolean isRegistered;
    java.util.Map strikeMap;
    private com.sun.javafx.font.PrismFontFile$FileRefCounter refCounter;
    java.util.HashMap bbCache;
    static final int[] EMPTY_BOUNDS;
    private java.lang.Object peer;
    int directoryCount;
    int numTables;
    com.sun.javafx.font.PrismFontFile$DirectoryEntry[] tableDirectory;
    private static final int fsSelectionItalicBit = 1;
    private static final int fsSelectionBoldBit = 32;
    private static final int MACSTYLE_BOLD_BIT = 1;
    private static final int MACSTYLE_ITALIC_BIT = 2;
    private boolean isBold;
    private boolean isItalic;
    private float upem;
    private float ascent;
    private float descent;
    private float linegap;
    private int numHMetrics;
    public static final int MAC_PLATFORM_ID = 1;
    public static final int MACROMAN_SPECIFIC_ID = 0;
    public static final int MACROMAN_ENGLISH_LANG = 0;
    public static final int MS_PLATFORM_ID = 3;
    public static final short MS_ENGLISH_LOCALE_ID = 1033;
    public static final int FAMILY_NAME_ID = 1;
    public static final int STYLE_NAME_ID = 2;
    public static final int FULL_NAME_ID = 4;
    public static final int PS_NAME_ID = 6;
    private static java.util.Map lcidMap;
    static short nameLocaleID;
    private com.sun.javafx.font.OpenTypeGlyphMapper mapper;
    char[] advanceWidths;
    private float[] styleMetrics;

    // ========== МЕТОДЫ ==========

    protected PrismFontFile(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) throws java.lang.Exception {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, com.sun.javafx.font.PrismFontFile.init и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.fontInstallationType, com.sun.javafx.font.PrismFontFile.numGlyphs, com.sun.javafx.font.PrismFontFile.isEmbedded, com.sun.javafx.font.PrismFontFile.isCopy, com.sun.javafx.font.PrismFontFile.isTracked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.ref.WeakReference createFileDisposer(com.sun.javafx.font.PrismFontFactory arg0, com.sun.javafx.font.PrismFontFile$FileRefCounter arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.font.PrismFontFile$FileDisposer.<init>, com.sun.javafx.font.Disposer.addRecord, com.sun.javafx.font.PrismFontFile$FileDisposer.setFactory
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filename, com.sun.javafx.font.PrismFontFile.isTracked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setIsDecoded(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isDecoded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void disposeOnShutdown() {
        // Байткод инструкций: 20
        // Вызовы методов: java.security.AccessController.doPrivileged, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isCopy, com.sun.javafx.font.PrismFontFile.isDecoded, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err, com.sun.javafx.font.PrismFontFile.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDefaultAAMode() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isInstalledFont() {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.PrismFontFactory.isInstalledFont
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.fontInstallationType, com.sun.javafx.font.PrismFontFile.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.sun.javafx.font.PrismFontFile$FileRefCounter getFileRefCounter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.refCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.PrismFontFile$FileRefCounter createFileRefCounter() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.PrismFontFile$FileRefCounter.<init>
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.refCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setAndIncFileRefCounter(com.sun.javafx.font.PrismFontFile$FileRefCounter arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.PrismFontFile$FileRefCounter.increment
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.refCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int decFileRefCount() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.PrismFontFile$FileRefCounter.decrement
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.refCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int getFileSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filesize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getFontIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.fontIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getFullName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPSName() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.psName, com.sun.javafx.font.PrismFontFile.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFamilyName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.familyName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStyleName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.styleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFullName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.localeFullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFamilyName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.localeFamilyName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleStyleName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.localeStyleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFeatures() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Map getStrikeMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.strikeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.javafx.font.PrismFontStrike createStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2, com.sun.javafx.font.FontStrikeDesc arg3);

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.javafx.font.FontStrikeDesc.<init>, java.util.Map.get, java.lang.ref.WeakReference.get, com.sun.javafx.font.PrismFontFile.createStrike, com.sun.javafx.font.PrismFontStrike.getDisposer и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.strikeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract int[] createGlyphBoundingBox(int arg0);

    public float[] getGlyphBoundingBox(int arg0, float arg1, float[] arg2) {
        // Байткод инструкций: 113
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getNumGlyphs, java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.get, com.sun.javafx.font.PrismFontFile.createGlyphBoundingBox и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.bbCache, com.sun.javafx.font.PrismFontFile.EMPTY_BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getNumGlyphs() {
        // Байткод инструкций: 17
        // Числовые константы: 1835104368
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.readTable, com.sun.javafx.font.FontFileReader$Buffer.getChar
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.numGlyphs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean isCFF() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isCFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getPeer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPeer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getTableLength(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getDirectoryEntry
        // Доступ к полям: com.sun.javafx.font.PrismFontFile$DirectoryEntry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    synchronized com.sun.javafx.font.FontFileReader$Buffer readTable(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.javafx.font.FontFileReader.openFile, com.sun.javafx.font.PrismFontFile.getDirectoryEntry, com.sun.javafx.font.FontFileReader.readBlock, com.sun.javafx.font.FontFileReader.closeFile, java.lang.Exception.printStackTrace и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filereader, com.sun.javafx.font.PrismFontFile$DirectoryEntry.offset, com.sun.javafx.font.PrismFontFile$DirectoryEntry.length, com.sun.javafx.font.PrismFontFactory.debugFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFontCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.directoryCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.sun.javafx.font.PrismFontFile$DirectoryEntry getDirectoryEntry(int arg0) {
        // Байткод инструкций: 25
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.numTables, com.sun.javafx.font.PrismFontFile.tableDirectory, com.sun.javafx.font.PrismFontFile$DirectoryEntry.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void init(java.lang.String arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 434
        // Строковые константы: "Bad collection index", "Bad indexToLocFormat", "" и еще 1
        // Числовые константы: 2001684038, 1953784678, 1751474532, 65535, 16.0 и еще 5
        // Вызовы методов: com.sun.javafx.font.FontFileReader.<init>, com.sun.javafx.font.FontFileReader.openFile, java.io.FileNotFoundException.<init>, com.sun.javafx.font.FontFileReader.readBlock, com.sun.javafx.font.FontFileReader$Buffer.getInt и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filename, com.sun.javafx.font.PrismFontFile.filereader, com.sun.javafx.font.PrismFontFile.filesize, com.sun.javafx.font.PrismFontFile.directoryCount, com.sun.javafx.font.PrismFontFile.fontIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setStyle() {
        // Байткод инструкций: 84
        // Числовые константы: 1330851634, 65535, 1751474532
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getDirectoryEntry, com.sun.javafx.font.FontFileReader.readBlock, com.sun.javafx.font.FontFileReader$Buffer.getChar, com.sun.javafx.font.FontFileReader$Buffer.getShort и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filereader, com.sun.javafx.font.PrismFontFile$DirectoryEntry.offset, com.sun.javafx.font.PrismFontFile$DirectoryEntry.length, com.sun.javafx.font.PrismFontFile.isItalic, com.sun.javafx.font.PrismFontFile.isBold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isBold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isItalic() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isItalic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDecoded() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isDecoded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRegistered() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmbeddedFont() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.isEmbedded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getUnitsPerEm() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.upem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getIndexToLocFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.indexToLocFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNumHMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.numHMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void initNames() throws java.lang.Exception {
        // Байткод инструкций: 317
        // Строковые константы: "US-ASCII", "UTF-16BE", "US-ASCII" и еще 5
        // Числовые константы: 1851878757, 65535, 65535, 65535
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getDirectoryEntry, com.sun.javafx.font.FontFileReader.readBlock, com.sun.javafx.font.FontFileReader$Buffer.skip, com.sun.javafx.font.FontFileReader$Buffer.getShort, com.sun.javafx.font.FontFileReader$Buffer.get и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filereader, com.sun.javafx.font.PrismFontFile$DirectoryEntry.offset, com.sun.javafx.font.PrismFontFile$DirectoryEntry.length, com.sun.javafx.font.PrismFontFile.familyName, com.sun.javafx.font.PrismFontFile.nameLocaleID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkCMAP() throws java.lang.Exception {
        // Байткод инструкций: 89
        // Строковые константы: "Invalid cmap table length", "Invalid cmap subtables count", "Invalid cmap subtable offset"
        // Числовые константы: 1668112752
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getDirectoryEntry, java.lang.Exception.<init>, com.sun.javafx.font.FontFileReader.readBlock, com.sun.javafx.font.FontFileReader$Buffer.getShort, com.sun.javafx.font.FontFileReader$Buffer.getInt и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile$DirectoryEntry.length, com.sun.javafx.font.PrismFontFile.filereader, com.sun.javafx.font.PrismFontFile$DirectoryEntry.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addLCIDMapEntry(java.util.Map arg0, java.lang.String arg1, short arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Short.valueOf, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static synchronized void createLCIDMap() {
        // Байткод инструкций: 616
        // Строковые константы: "ar", "bg", "ca" и еще 148
        // Вызовы методов: java.util.HashMap.<init>, com.sun.javafx.font.PrismFontFile.addLCIDMapEntry и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.lcidMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static short getLCIDFromLocale(java.util.Locale arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "en"
        // Вызовы методов: java.util.Locale.equals, java.util.Locale.getLanguage, java.lang.String.equals, com.sun.javafx.font.PrismFontFile.createLCIDMap, java.util.Locale.toString и другие...
        // Доступ к полям: java.util.Locale.US, com.sun.javafx.font.PrismFontFile.lcidMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short getSystemLCID() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getSystemLCID, java.util.Locale.getDefault, com.sun.javafx.font.PrismFontFile.getLCIDFromLocale
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.isWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.font.CharToGlyphMapper getGlyphMapper() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.OpenTypeGlyphMapper.<init>
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getDefaultAAMode, com.sun.javafx.font.PrismFontFile.getStrike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAdvance(int arg0, float arg1) {
        // Байткод инструкций: 105
        // Числовые константы: 65535, 1752003704, 65535
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.readTable, com.sun.javafx.font.FontFileReader$Buffer.getChar и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.advanceWidths, com.sun.javafx.font.PrismFontFile.numHMetrics, com.sun.javafx.font.PrismFontFile.upem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.font.PrismMetrics getFontMetrics(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.<init>
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.ascent, com.sun.javafx.font.PrismFontFile.upem, com.sun.javafx.font.PrismFontFile.descent, com.sun.javafx.font.PrismFontFile.linegap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    float[] getStyleMetrics(float arg0) {
        // Байткод инструкций: 377
        // Числовые константы: 1330851634, 0.05, -0.4, 0.05, -0.4 и еще 8
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.readTable, com.sun.javafx.font.FontFileReader$Buffer.capacity, com.sun.javafx.font.FontFileReader$Buffer.getShort, java.lang.Math.abs, com.sun.javafx.font.PrismFontFile.getStrike и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.styleMetrics, com.sun.javafx.font.PrismFontFile.upem, com.sun.javafx.font.PrismFontFile.ascent, com.sun.javafx.font.PrismFontFile.descent, com.sun.javafx.font.PrismFontFile.linegap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] getTableBytes(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.readTable, com.sun.javafx.font.FontFileReader$Buffer.capacity, com.sun.javafx.font.FontFileReader$Buffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filename, com.sun.javafx.font.PrismFontFile.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filename, com.sun.javafx.font.PrismFontFile.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.Void lambda$disposeOnShutdown$0() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.decFileRefCount, java.io.File.<init>, java.io.File.delete, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.PrismFontFile.filename, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err, com.sun.javafx.font.PrismFontFile.isDecoded, com.sun.javafx.font.PrismFontFile.isCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
