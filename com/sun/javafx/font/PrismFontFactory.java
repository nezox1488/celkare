package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PrismFontFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PrismFontFactory implements com.sun.javafx.font.FontFactory {

    // ========== ПОЛЯ ==========
    public static final boolean debugFonts;
    public static final boolean isWindows;
    public static final boolean isLinux;
    public static final boolean isMacOSX;
    public static final boolean isIOS;
    public static final boolean isAndroid;
    public static final boolean isEmbedded;
    public static final int cacheLayoutSize;
    private static int subPixelMode;
    public static final int SUB_PIXEL_ON = 1;
    public static final int SUB_PIXEL_Y = 2;
    public static final int SUB_PIXEL_NATIVE = 4;
    private static float fontSizeLimit;
    private static boolean lcdEnabled;
    private static float lcdContrast;
    private static java.lang.String jreFontDir;
    private static final java.lang.String jreDefaultFont = "Lucida Sans Regular";
    private static final java.lang.String jreDefaultFontLC = "lucida sans regular";
    private static final java.lang.String jreDefaultFontFile = "LucidaSansRegular.ttf";
    private static final java.lang.String CT_FACTORY = "com.sun.javafx.font.coretext.CTFactory";
    private static final java.lang.String DW_FACTORY = "com.sun.javafx.font.directwrite.DWFactory";
    private static final java.lang.String FT_FACTORY = "com.sun.javafx.font.freetype.FTFactory";
    java.util.HashMap fontResourceMap;
    java.util.HashMap compResourceMap;
    private static com.sun.javafx.font.PrismFontFactory theFontFactory;
    private java.util.HashMap fileNameToFontResourceMap;
    private java.util.ArrayList tmpFonts;
    private static final java.lang.String[] STR_ARRAY;
    private volatile java.util.HashMap fontToFileMap;
    private java.util.HashMap fileToFontMap;
    private java.util.HashMap fontToFamilyNameMap;
    private java.util.HashMap familyToFontListMap;
    private static java.lang.String sysFontDir;
    private static java.lang.String userFontDir;
    private static java.util.ArrayList allFamilyNames;
    private static java.util.ArrayList allFontNames;
    private static java.lang.Thread fileCloser;
    private java.util.HashMap embeddedFonts;
    private int numEmbeddedFonts;
    private static float systemFontSize;
    private static java.lang.String systemFontFamily;
    private static java.lang.String monospaceFontFamily;

    // ========== МЕТОДЫ ==========

    public PrismFontFactory() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fontResourceMap, com.sun.javafx.font.PrismFontFactory.compResourceMap, com.sun.javafx.font.PrismFontFactory.fileNameToFontResourceMap, com.sun.javafx.font.PrismFontFactory.fontToFileMap, com.sun.javafx.font.PrismFontFactory.fileToFontMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getJDKFontDir() {
        // Байткод инструкций: 7
        // Строковые константы: "java.home", ""
        // Вызовы методов: java.lang.System.getProperty
        // Доступ к полям: java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getNativeFactoryName() {
        // Байткод инструкций: 23
        // Строковые константы: "com.sun.javafx.font.directwrit...", "com.sun.javafx.font.coretext.C...", "com.sun.javafx.font.freetype.F..."
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.isWindows, com.sun.javafx.font.PrismFontFactory.isMacOSX, com.sun.javafx.font.PrismFontFactory.isIOS, com.sun.javafx.font.PrismFontFactory.isLinux, com.sun.javafx.font.PrismFontFactory.isAndroid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float getFontSizeLimit() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fontSizeLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static synchronized com.sun.javafx.font.PrismFontFactory getFontFactory() {
        // Байткод инструкций: 59
        // Строковые константы: "cannot find a native font fact...", "Subpixel: enabled"
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getNativeFactoryName, java.lang.InternalError.<init>, java.io.PrintStream.println, com.sun.javafx.font.PrismFontFactory.getFontFactory и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.theFontFactory, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err, com.sun.javafx.font.PrismFontFactory.subPixelMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized com.sun.javafx.font.PrismFontFactory getFontFactory(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "getFactory"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.javafx.font.PrismFontFile createFontFile(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) throws java.lang.Exception;

    public abstract com.sun.javafx.text.GlyphLayout createGlyphLayout();

    private com.sun.javafx.font.PrismFontFile createFontResource(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.createFontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.PrismFontFile createFontResource(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.String.toLowerCase, java.util.HashMap.get, com.sun.javafx.font.PrismFontFactory.createFontFile, com.sun.javafx.font.PrismFontFile.getFullName, com.sun.javafx.font.PrismFontFactory.storeInMap и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fileNameToFontResourceMap, com.sun.javafx.font.PrismFontFactory.debugFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.PrismFontFile createFontResource(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.createFontResources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.PrismFontFile[] createFontResources(java.lang.String arg0, java.lang.String arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 135
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.createFontResource, com.sun.javafx.font.PrismFontFile.getFontCount, com.sun.javafx.font.PrismFontFile.createFileRefCounter, java.lang.String.toLowerCase, java.util.HashMap.get и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fileNameToFontResourceMap, com.sun.javafx.font.PrismFontFactory.debugFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String dotStyleStr(boolean arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "", ".italic", ".bold" и еще 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void storeInMap(java.lang.String arg0, com.sun.javafx.font.FontResource arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.PrintStream.println, java.lang.Thread.dumpStack, java.lang.String.toLowerCase, java.util.HashMap.put
        // Доступ к полям: java.lang.System.err, com.sun.javafx.font.PrismFontFactory.fontResourceMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void addDecodedFont(com.sun.javafx.font.PrismFontFile arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.setIsDecoded, com.sun.javafx.font.PrismFontFactory.addTmpFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void addTmpFont(com.sun.javafx.font.PrismFontFile arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.font.PrismFontFile.isRegistered, java.lang.ref.WeakReference.<init>, com.sun.javafx.font.PrismFontFile.getFileRefCounter, com.sun.javafx.font.PrismFontFile.createFileDisposer
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.tmpFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void removeTmpFont(java.lang.ref.WeakReference arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.ArrayList.remove
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.tmpFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.sun.javafx.font.FontResource getFontResource(java.lang.String arg0, boolean arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 362
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.toLowerCase, com.sun.javafx.font.PrismFontFactory.dotStyleStr, com.sun.javafx.font.PrismFontFactory.lookupResource, com.sun.javafx.font.PrismCompositeFontResource.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.isWindows, com.sun.javafx.font.PrismFontFactory.familyToFontListMap, com.sun.javafx.font.PrismFontFactory.fontResourceMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.sun.javafx.font.PGFont createFont(java.lang.String arg0, boolean arg1, boolean arg2, float arg3) {
        // Байткод инструкций: 43
        // Строковые константы: "System"
        // Вызовы методов: java.lang.String.isEmpty, com.sun.javafx.font.LogicalFont.getLogicalFont, com.sun.javafx.font.PrismFontFactory.getFontResource, com.sun.javafx.font.FontResource.getFullName, com.sun.javafx.font.PrismFont.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.sun.javafx.font.PGFont createFont(java.lang.String arg0, float arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "System Regular"
        // Вызовы методов: java.lang.String.isEmpty, com.sun.javafx.font.LogicalFont.getLogicalFont, com.sun.javafx.font.PrismFontFactory.getFontResource, com.sun.javafx.font.FontResource.getFullName, com.sun.javafx.font.PrismFont.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.PrismFontFile getFontResource(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 74
        // Строковые константы: ".dfont"
        // Вызовы методов: java.lang.String.endsWith, com.sun.javafx.font.DFontDecoder.<init>, com.sun.javafx.font.DFontDecoder.openFile, com.sun.javafx.font.DFontDecoder.decode, com.sun.javafx.font.DFontDecoder.closeFile и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.isMacOSX, com.sun.javafx.font.PrismFontFactory.debugFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.sun.javafx.font.PGFont deriveFont(com.sun.javafx.font.PGFont arg0, boolean arg1, boolean arg2, float arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.font.PGFont.getFontResource, com.sun.javafx.font.FontResource.getFullName, com.sun.javafx.font.PrismFont.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.FontResource lookupResource(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.HashMap.get
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.compResourceMap, com.sun.javafx.font.PrismFontFactory.fontResourceMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.sun.javafx.font.FontResource getFontResource(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 126
        // Вызовы методов: java.lang.String.toLowerCase, com.sun.javafx.font.PrismFontFactory.lookupResource, com.sun.javafx.font.PrismCompositeFontResource.<init>, com.sun.javafx.font.WindowsFontMap.findFontFile, com.sun.javafx.font.PrismFontFactory.createFontResource и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.isWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isInstalledFont(java.lang.String arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "\windows\fonts", "/library/fonts"
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.contains, java.io.File.<init>, java.io.File.getName, java.io.File.getPath и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.isWindows, com.sun.javafx.font.PrismFontFactory.isMacOSX, com.sun.javafx.font.PrismFontFactory.fileToFontMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private synchronized com.sun.javafx.font.FontResource getFontResourceByFileName(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.util.HashMap.size, java.lang.String.toLowerCase, java.util.HashMap.get, com.sun.javafx.font.PrismFontFactory.createFontResource, com.sun.javafx.font.FontResource.getFullName и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fontToFileMap, com.sun.javafx.font.PrismFontFactory.fileToFontMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized com.sun.javafx.font.FontResource getFontResourceByFullName(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "Lucida Sans Regular"
        // Вызовы методов: java.lang.String.toLowerCase, java.util.HashMap.size, com.sun.javafx.font.PrismFontFactory.findFile, com.sun.javafx.font.PrismFontFactory.getFontResource, com.sun.javafx.font.PrismFontFactory.storeInMap
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fontToFileMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.FontResource getDefaultFontResource(boolean arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "lucida sans regular", "Lucida Sans Regular", "lucida sans regular" и еще 3
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.lookupResource, com.sun.javafx.font.PrismFontFactory.createFontResource, java.util.HashMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.jreFontDir, com.sun.javafx.font.PrismFontFactory.fontToFileMap, com.sun.javafx.font.PrismFontFactory.isLinux
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String findFile(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "lucida sans regular"
        // Вызовы методов: java.lang.String.equals, com.sun.javafx.font.PrismFontFactory.getFullNameToFileMap, java.util.HashMap.get, com.sun.javafx.font.PrismFontFactory.getPathNameWindows
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.jreFontDir, com.sun.javafx.font.PrismFontFactory.fontToFileMap, com.sun.javafx.font.PrismFontFactory.isWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native byte[] getFontPath();

    private static native java.lang.String regReadFontLink(java.lang.String arg0);

    private static native java.lang.String getEUDCFontFile();

    private static void getPlatformFontDirs() {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getFontPath, java.lang.String.<init>, java.lang.String.indexOf, java.lang.String.substring, java.lang.String.length
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.userFontDir, com.sun.javafx.font.PrismFontFactory.sysFontDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.ArrayList[] getLinkedFonts(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 261
        // Строковые константы: "/Library/Fonts/Arial Unicode.t...", "Arial Unicode MS", "Lucida Sans Regular" и еще 15
        // Вызовы методов: java.util.ArrayList.<init>, java.util.ArrayList.add, com.sun.javafx.font.PrismFontFactory.regReadFontLink, java.lang.String.length, java.lang.String.split и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.isMacOSX, com.sun.javafx.font.PrismFontFactory.jreFontDir, com.sun.javafx.font.PrismFontFactory.isWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resolveWindowsFonts(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2) {
        // Байткод инструкций: 221
        // Строковые константы: "  ", "marlett", "marlett.ttf" и еще 4
        // Вызовы методов: java.util.HashMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.HashMap.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resolveFontFiles(java.util.HashSet arg0, java.util.ArrayList arg1, java.util.HashMap arg2, java.util.HashMap arg3, java.util.HashMap arg4) {
        // Байткод инструкций: 139
        // Вызовы методов: java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.font.PrismFontFactory.getPathNameWindows, com.sun.javafx.font.PrismFontFactory.createFontResource и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.debugFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native void populateFontFileNameMap(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.Locale arg3);

    static java.lang.String getPathNameWindows(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getPlatformFontDirs, java.io.File.<init>, java.io.File.isAbsolute, com.sun.javafx.font.PrismFontFactory$1.<init>, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.userFontDir, com.sun.javafx.font.PrismFontFactory.sysFontDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getFontFamilyNames() {
        // Байткод инструкций: 77
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.font.LogicalFont.addFamilies, java.util.HashMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.allFamilyNames, com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.fontToFamilyNameMap, com.sun.javafx.font.PrismFontFactory.STR_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getFontFullNames() {
        // Байткод инструкций: 82
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.font.LogicalFont.addFullNames, java.util.HashMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.allFontNames, com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.familyToFontListMap, com.sun.javafx.font.PrismFontFactory.STR_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getFontFullNames(java.lang.String arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getFontsInFamily, java.util.HashMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.STR_ARRAY, com.sun.javafx.font.PrismFontFactory.familyToFontListMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getSubPixelMode() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.subPixelMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isLCDTextSupported() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.lcdEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPlatformFont(java.lang.String arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "lucida sans", "System"
        // Вызовы методов: java.lang.String.toLowerCase, com.sun.javafx.font.LogicalFont.isLogicalFont, java.lang.String.startsWith, com.sun.javafx.font.PrismFontFactory.getSystemFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isJreFont(com.sun.javafx.font.FontResource arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.FontResource.getFileName, java.lang.String.startsWith
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.jreFontDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static float getLCDContrast() {
        // Байткод инструкций: 18
        // Числовые константы: -1.0, 1000.0, 1.3
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getLCDContrastWin32
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.lcdContrast, com.sun.javafx.font.PrismFontFactory.isWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private synchronized void addFileCloserHook() {
        // Байткод инструкций: 11
        // Вызовы методов: java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fileCloser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.font.PGFont[] loadEmbeddedFont(java.lang.String arg0, java.io.InputStream arg1, float arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 84
        // Строковые константы: "System Regular"
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.hasPermission, com.sun.javafx.font.PrismFontFactory.createFont, com.sun.javafx.font.FontFileWriter.hasTempPermission, com.sun.javafx.font.PrismFontFactory.loadEmbeddedFont0, com.sun.javafx.font.FontFileWriter$FontTracker.getTracker и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.PGFont[] loadEmbeddedFont0(java.lang.String arg0, java.io.InputStream arg1, float arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 130
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.<init>, com.sun.javafx.font.FontFileWriter.openFile, java.io.InputStream.read, com.sun.javafx.font.FontFileWriter.writeBytes, com.sun.javafx.font.FontFileWriter.closeFile и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.PGFont[] loadEmbeddedFont(java.lang.String arg0, java.lang.String arg1, float arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 71
        // Строковые константы: "System Regular"
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.hasPermission, com.sun.javafx.font.PrismFontFactory.createFont, com.sun.javafx.font.PrismFontFactory.addFileCloserHook, com.sun.javafx.font.PrismFontFactory.loadEmbeddedFont1, com.sun.javafx.font.PrismFontFactory.getSystemFontSize и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void removeEmbeddedFont(java.lang.String arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.HashMap.get, java.util.HashMap.remove, java.lang.String.toLowerCase, java.util.HashMap.values, java.util.Collection.iterator и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.fontResourceMap, com.sun.javafx.font.PrismFontFactory.compResourceMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean registerEmbeddedFont(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int test_getNumEmbeddedFonts() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.numEmbeddedFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private synchronized com.sun.javafx.font.PrismFontFile[] loadEmbeddedFont1(java.lang.String arg0, java.lang.String arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 205
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.createFontResources, java.util.HashMap.<init>, com.sun.javafx.font.PrismFontFile.getFamilyName, java.lang.String.length, com.sun.javafx.font.PrismFontFile.getFullName и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.numEmbeddedFonts, com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.compResourceMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void logFontInfo(java.lang.String arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.HashMap arg3) {
        // Байткод инструкций: 69
        // Вызовы методов: java.io.PrintStream.println, java.util.HashMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized java.util.HashMap getFullNameToFileMap() {
        // Байткод инструкций: 166
        // Строковые константы: " *** WINDOWS FONTS BEFORE RESO...", " *** WINDOWS FONTS AFTER RESOL...", " *** FONTCONFIG LOCATED FONTS:"
        // Вызовы методов: java.util.HashMap.<init>, com.sun.javafx.font.PrismFontFactory.getPlatformFontDirs, com.sun.javafx.font.PrismFontFactory.populateFontFileNameMap, com.sun.javafx.font.PrismFontFactory.getSystemLCID, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fontToFileMap, com.sun.javafx.font.PrismFontFactory.fontToFamilyNameMap, com.sun.javafx.font.PrismFontFactory.familyToFontListMap, com.sun.javafx.font.PrismFontFactory.fileToFontMap, com.sun.javafx.font.PrismFontFactory.isWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasPermission() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPermission
        // Доступ к полям: com.sun.javafx.FXPermissions.LOAD_FONT_PERMISSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void addToMaps(com.sun.javafx.font.PrismFontFile arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getFullName, com.sun.javafx.font.PrismFontFile.getFamilyName, java.lang.String.toLowerCase, com.sun.javafx.font.PrismFontFile.getFileName, java.util.HashMap.put и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fontToFileMap, com.sun.javafx.font.PrismFontFactory.fontToFamilyNameMap, com.sun.javafx.font.PrismFontFactory.familyToFontListMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void populateFontFileNameMapGeneric(java.lang.String arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: java.io.File.<init>, java.security.AccessController.doPrivileged, com.sun.javafx.font.PrismFontFactory.registerEmbeddedFont, com.sun.javafx.font.PrismFontFactory.createFontResource, com.sun.javafx.font.PrismFontFactory.addToMaps и другие...
        // Доступ к полям: java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native int getLCDContrastWin32();

    private static native float getSystemFontSizeNative();

    private static native java.lang.String getSystemFontNative();

    public static float getSystemFontSize() {
        // Байткод инструкций: 49
        // Числовые константы: -1.0, 6.0, 13.0, 13.0
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getSystemFontSizeNative, com.sun.javafx.font.MacFontFinder.getSystemFontSize, com.sun.javafx.font.AndroidFontFinder.getSystemFontSize, com.sun.glass.ui.Screen.getMainScreen, com.sun.glass.ui.Screen.getResolutionY
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.systemFontSize, com.sun.javafx.font.PrismFontFactory.isWindows, com.sun.javafx.font.PrismFontFactory.isMacOSX, com.sun.javafx.font.PrismFontFactory.isIOS, com.sun.javafx.font.PrismFontFactory.isAndroid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static java.lang.String getSystemFont(java.lang.String arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "System", "Arial", "Lucida Grande" и еще 6
        // Вызовы методов: java.lang.String.equals, com.sun.javafx.font.PrismFontFactory.getSystemFontNative, com.sun.javafx.font.MacFontFinder.getSystemFont, com.sun.javafx.font.AndroidFontFinder.getSystemFont и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.systemFontFamily, com.sun.javafx.font.PrismFontFactory.isWindows, com.sun.javafx.font.PrismFontFactory.isMacOSX, com.sun.javafx.font.PrismFontFactory.isIOS, com.sun.javafx.font.PrismFontFactory.isAndroid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static native short getSystemLCID();

    private static java.lang.String[] lambda$populateFontFileNameMapGeneric$3(java.io.File arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory$TTFilter.getInstance, java.io.File.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$addFileCloserHook$2(java.lang.Runnable arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getThreadGroup, java.lang.ThreadGroup.getParent, java.lang.Thread.<init>, java.lang.Thread.setContextClassLoader
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.fileCloser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$addFileCloserHook$1() {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.HashMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.font.PrismFontFile.disposeOnShutdown
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.embeddedFonts, com.sun.javafx.font.PrismFontFactory.tmpFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Boolean lambda$static$0(int[] arg0) {
        // Байткод инструкций: 154
        // Строковые константы: "javafx_font", "prism.debugfonts", "" и еще 14
        // Числовые константы: -1.0, Infinity
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary, java.lang.System.getProperty, java.lang.String.equals, com.sun.javafx.font.PrismFontFactory.getJDKFontDir, java.lang.Float.parseFloat и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.jreFontDir, com.sun.javafx.font.PrismFontFactory.systemFontSize, java.lang.System.err, com.sun.javafx.font.PrismFontFactory.subPixelMode, com.sun.javafx.font.PrismFontFactory.fontSizeLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
