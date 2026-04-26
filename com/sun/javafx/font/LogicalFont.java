package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/LogicalFont.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class LogicalFont implements com.sun.javafx.font.CompositeFontResource {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SYSTEM = "System";
    public static final java.lang.String SERIF = "Serif";
    public static final java.lang.String SANS_SERIF = "SansSerif";
    public static final java.lang.String MONOSPACED = "Monospaced";
    public static final java.lang.String STYLE_REGULAR = "Regular";
    public static final java.lang.String STYLE_BOLD = "Bold";
    public static final java.lang.String STYLE_ITALIC = "Italic";
    public static final java.lang.String STYLE_BOLD_ITALIC = "Bold Italic";
    static final java.util.HashMap canonicalFamilyMap;
    static com.sun.javafx.font.LogicalFont[] logicalFonts;
    boolean isBold;
    boolean isItalic;
    private java.lang.String fullName;
    private java.lang.String familyName;
    private java.lang.String styleName;
    private java.lang.String physicalFamily;
    private java.lang.String physicalFullName;
    private java.lang.String physicalFileName;
    private com.sun.javafx.font.FontResource slot0FontResource;
    private java.util.ArrayList linkedFontFiles;
    private java.util.ArrayList linkedFontNames;
    private com.sun.javafx.font.FontResource[] fallbacks;
    private com.sun.javafx.font.FontResource[] nativeFallbacks;
    com.sun.javafx.font.CompositeGlyphMapper mapper;
    java.util.Map strikeMap;
    private static final int SANS_SERIF_INDEX = 0;
    private static final int SERIF_INDEX = 1;
    private static final int MONOSPACED_INDEX = 2;
    private static final int SYSTEM_INDEX = 3;
    static java.lang.String[][] logFamilies;
    private int hash;

    // ========== МЕТОДЫ ==========

    static boolean isLogicalFont(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.util.HashMap.get
        // Доступ к полям: com.sun.javafx.font.LogicalFont.canonicalFamilyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String getCanonicalFamilyName(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "SansSerif"
        // Вызовы методов: java.lang.String.toLowerCase, java.util.HashMap.get
        // Доступ к полям: com.sun.javafx.font.LogicalFont.canonicalFamilyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.font.PGFont getLogicalFont(java.lang.String arg0, boolean arg1, boolean arg2, float arg3) {
        // Байткод инструкций: 71
        // Строковые константы: "SansSerif", "Serif", "Monospaced"
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getCanonicalFamilyName, java.lang.String.equals, com.sun.javafx.font.LogicalFont.<init>, com.sun.javafx.font.LogicalFont.getFullName, com.sun.javafx.font.PrismFont.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.LogicalFont.logicalFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.font.PGFont getLogicalFont(java.lang.String arg0, float arg1) {
        // Байткод инструкций: 82
        // Строковые константы: "regular", "bold", "italic" и еще 1
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length, java.lang.String.substring, com.sun.javafx.font.LogicalFont.getCanonicalFamilyName, java.lang.String.toLowerCase и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private LogicalFont(java.lang.String arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 80
        // Строковые константы: "Regular", "Bold", "Italic" и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, com.sun.javafx.font.FontConfigManager.getFontConfigFont, com.sun.javafx.font.PrismFontFactory.getSystemFont и другие...
        // Доступ к полям: com.sun.javafx.font.LogicalFont.strikeMap, com.sun.javafx.font.LogicalFont.familyName, com.sun.javafx.font.LogicalFont.isBold, com.sun.javafx.font.LogicalFont.isItalic, com.sun.javafx.font.LogicalFont.styleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.font.FontResource getSlot0Resource() {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.PrismFontFactory.getFontResource, com.sun.javafx.font.PrismFontFactory.getDefaultFontResource
        // Доступ к полям: com.sun.javafx.font.LogicalFont.slot0FontResource, com.sun.javafx.font.LogicalFont.physicalFamily, com.sun.javafx.font.LogicalFont.isBold, com.sun.javafx.font.LogicalFont.isItalic, com.sun.javafx.font.LogicalFont.physicalFullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getLinkedFonts() {
        // Байткод инструкций: 48
        // Строковые константы: "Tahoma"
        // Вызовы методов: com.sun.javafx.font.FontConfigManager.getFontConfigFont, com.sun.javafx.font.FontConfigManager.getFileNames, com.sun.javafx.font.FontConfigManager.getFontNames, com.sun.javafx.font.PrismFontFactory.getLinkedFonts, java.util.ArrayList.size
        // Доступ к полям: com.sun.javafx.font.LogicalFont.fallbacks, com.sun.javafx.font.PrismFontFactory.isLinux, com.sun.javafx.font.LogicalFont.familyName, com.sun.javafx.font.LogicalFont.isBold, com.sun.javafx.font.LogicalFont.isItalic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumSlots() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getLinkedFonts, java.util.ArrayList.size
        // Доступ к полям: com.sun.javafx.font.LogicalFont.linkedFontFiles, com.sun.javafx.font.LogicalFont.nativeFallbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSlotForFont(java.lang.String arg0) {
        // Байткод инструкций: 126
        // Строковые константы: "	Too many font fallbacks!"
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getLinkedFonts, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: com.sun.javafx.font.LogicalFont.linkedFontNames, com.sun.javafx.font.LogicalFont.nativeFallbacks, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.font.FontResource getSlotResource(int arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlot0Resource, com.sun.javafx.font.LogicalFont.getLinkedFonts, java.util.ArrayList.get, com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.PrismFontFactory.getFontResource и другие...
        // Доступ к полям: com.sun.javafx.font.LogicalFont.fallbacks, com.sun.javafx.font.LogicalFont.nativeFallbacks, com.sun.javafx.font.LogicalFont.linkedFontFiles, com.sun.javafx.font.LogicalFont.linkedFontNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFullName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPSName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFamilyName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.familyName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStyleName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.styleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFullName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFamilyName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.familyName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleStyleName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.styleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isBold() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlotResource, com.sun.javafx.font.FontResource.isBold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isItalic() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlotResource, com.sun.javafx.font.FontResource.isItalic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlotResource, com.sun.javafx.font.FontResource.getFileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFeatures() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlotResource, com.sun.javafx.font.FontResource.getFeatures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object getPeer() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmbeddedFont() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlotResource, com.sun.javafx.font.FontResource.isEmbeddedFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPeer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float[] getGlyphBoundingBox(int arg0, float arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlotResource, com.sun.javafx.font.FontResource.getGlyphBoundingBox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAdvance(int arg0, float arg1) {
        // Байткод инструкций: 17
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlotResource, com.sun.javafx.font.FontResource.getAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.font.CharToGlyphMapper getGlyphMapper() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.CompositeGlyphMapper.<init>
        // Доступ к полям: com.sun.javafx.font.LogicalFont.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getStrikeMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.LogicalFont.strikeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDefaultAAMode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getSlot0Resource, com.sun.javafx.font.FontResource.getDefaultAAMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getDefaultAAMode, com.sun.javafx.font.LogicalFont.getStrike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.font.FontStrikeDesc.<init>, java.util.Map.get, java.lang.ref.WeakReference.get, com.sun.javafx.font.CompositeStrike.<init>, com.sun.javafx.font.Disposer.addRecord и другие...
        // Доступ к полям: com.sun.javafx.font.LogicalFont.strikeMap, com.sun.javafx.font.CompositeStrike.disposer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void buildFamily(java.lang.String[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void buildFamilies() {
        // Байткод инструкций: 30
        // Строковые константы: "SansSerif", "Serif", "Monospaced" и еще 1
        // Вызовы методов: com.sun.javafx.font.LogicalFont.buildFamily
        // Доступ к полям: com.sun.javafx.font.LogicalFont.logFamilies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void addFamilies(java.util.ArrayList arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "SansSerif", "Serif", "Monospaced" и еще 1
        // Вызовы методов: java.util.ArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void addFullNames(java.util.ArrayList arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.font.LogicalFont.buildFamilies, java.util.ArrayList.add
        // Доступ к полям: com.sun.javafx.font.LogicalFont.logFamilies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String[] getFontsInFamily(java.lang.String arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "SansSerif", "Serif", "Monospaced"
        // Вызовы методов: com.sun.javafx.font.LogicalFont.getCanonicalFamilyName, com.sun.javafx.font.LogicalFont.buildFamilies, java.lang.String.equals
        // Доступ к полям: com.sun.javafx.font.LogicalFont.logFamilies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.sun.javafx.font.LogicalFont.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.sun.javafx.font.LogicalFont.hash, com.sun.javafx.font.LogicalFont.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
