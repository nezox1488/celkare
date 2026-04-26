package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UCharacterName.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UCharacterName {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.impl.UCharacterName INSTANCE;
    public static final int LINES_PER_GROUP_ = 32;
    public int m_groupcount_;
    int m_groupsize_;
    private char[] m_tokentable_;
    private byte[] m_tokenstring_;
    private char[] m_groupinfo_;
    private byte[] m_groupstring_;
    private com.ibm.icu.impl.UCharacterName$AlgorithmName[] m_algorithm_;
    private char[] m_groupoffsets_;
    private char[] m_grouplengths_;
    private static final java.lang.String FILE_NAME_ = "unames.icu";
    private static final int GROUP_SHIFT_ = 5;
    private static final int GROUP_MASK_ = 31;
    private static final int OFFSET_HIGH_OFFSET_ = 1;
    private static final int OFFSET_LOW_OFFSET_ = 2;
    private static final int SINGLE_NIBBLE_MAX_ = 11;
    private int[] m_nameSet_;
    private int[] m_ISOCommentSet_;
    private java.lang.StringBuffer m_utilStringBuffer_;
    private int[] m_utilIntBuffer_;
    private int m_maxISOCommentLength_;
    private int m_maxNameLength_;
    private static final java.lang.String[] TYPE_NAMES_;
    private static final java.lang.String UNKNOWN_TYPE_NAME_ = "unknown";
    private static final int NON_CHARACTER_ = 30;
    private static final int LEAD_SURROGATE_ = 31;
    private static final int TRAIL_SURROGATE_ = 32;
    static final int EXTENDED_CATEGORY_ = 33;

    // ========== МЕТОДЫ ==========

    public java.lang.String getName(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getAlgName, java.lang.String.length, com.ibm.icu.impl.UCharacterName.getExtendedName, com.ibm.icu.impl.UCharacterName.getGroupName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCharFromName(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.String.length, java.lang.String.toLowerCase, com.ibm.icu.impl.UCharacterName.getExtendedChar, java.lang.String.toUpperCase, com.ibm.icu.impl.UCharacterName$AlgorithmName.getChar и другие...
        // Доступ к полям: java.util.Locale.ENGLISH, com.ibm.icu.impl.UCharacterName.m_algorithm_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getGroupLengths(int arg0, char[] arg1, char[] arg2) {
        // Байткод инструкций: 116
        // Числовые константы: 65535, 65535, 65535, 65535
        // Вызовы методов: com.ibm.icu.impl.UCharacterUtility.toInt и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupsize_, com.ibm.icu.impl.UCharacterName.m_groupinfo_, com.ibm.icu.impl.UCharacterName.m_groupstring_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getGroupName(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 181
        // Числовые константы: 65535, 65534, 65535
        // Вызовы методов: com.ibm.icu.impl.UCharacterUtility.skipByteSubString, java.lang.StringBuffer.setLength, java.lang.StringBuffer.append, java.lang.StringBuffer.length, com.ibm.icu.impl.UCharacterUtility.getNullTermByteSubString и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_tokentable_, com.ibm.icu.impl.UCharacterName.m_groupstring_, com.ibm.icu.impl.UCharacterName.m_utilStringBuffer_, com.ibm.icu.impl.UCharacterName.m_tokenstring_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExtendedName(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getName, com.ibm.icu.impl.UCharacterName.getExtendedOr10Name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getGroup(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getCodepointMSB, com.ibm.icu.impl.UCharacterName.getGroupMSB
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupcount_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getExtendedOr10Name(int arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "unknown"
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getType, java.lang.StringBuffer.setLength, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.String.toUpperCase и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.TYPE_NAMES_, com.ibm.icu.impl.UCharacterName.m_utilStringBuffer_, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getGroupMSB(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupcount_, com.ibm.icu.impl.UCharacterName.m_groupinfo_, com.ibm.icu.impl.UCharacterName.m_groupsize_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCodepointMSB(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getGroupLimit(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getGroupMin(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getGroupOffset(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getGroupMinFromCodepoint(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAlgorithmLength() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_algorithm_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAlgorithmStart(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UCharacterName$AlgorithmName.access$000
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_algorithm_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAlgorithmEnd(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UCharacterName$AlgorithmName.access$100
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_algorithm_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getAlgorithmName(int arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.StringBuffer.setLength, com.ibm.icu.impl.UCharacterName$AlgorithmName.appendName, java.lang.StringBuffer.toString
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_utilStringBuffer_, com.ibm.icu.impl.UCharacterName.m_algorithm_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.String getGroupName(int arg0, int arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getCodepointMSB, com.ibm.icu.impl.UCharacterName.getGroup, com.ibm.icu.impl.UCharacterName.getGroupLengths, com.ibm.icu.impl.UCharacterName.getGroupName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupinfo_, com.ibm.icu.impl.UCharacterName.m_groupsize_, com.ibm.icu.impl.UCharacterName.m_groupoffsets_, com.ibm.icu.impl.UCharacterName.m_grouplengths_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxCharNameLength() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.initNameSetsLengths
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_maxNameLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxISOCommentLength() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.initNameSetsLengths
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_maxISOCommentLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void getCharNameCharacters(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.convert
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_nameSet_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getISOCommentCharacters(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.convert
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_ISOCommentSet_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean setToken(char[] arg0, byte[] arg1) {
        // Байткод инструкций: 21
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_tokentable_, com.ibm.icu.impl.UCharacterName.m_tokenstring_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean setAlgorithm(com.ibm.icu.impl.UCharacterName$AlgorithmName[] arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_algorithm_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean setGroupCountSize(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupcount_, com.ibm.icu.impl.UCharacterName.m_groupsize_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean setGroup(char[] arg0, byte[] arg1) {
        // Байткод инструкций: 21
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupinfo_, com.ibm.icu.impl.UCharacterName.m_groupstring_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private UCharacterName() throws java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "unames.icu"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuffer.<init>, com.ibm.icu.impl.ICUBinary.getRequiredData, com.ibm.icu.impl.UCharacterNameReader.<init>, com.ibm.icu.impl.UCharacterNameReader.read
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupcount_, com.ibm.icu.impl.UCharacterName.m_groupsize_, com.ibm.icu.impl.UCharacterName.m_groupoffsets_, com.ibm.icu.impl.UCharacterName.m_grouplengths_, com.ibm.icu.impl.UCharacterName.m_nameSet_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getAlgName(int arg0, int arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.StringBuffer.setLength, com.ibm.icu.impl.UCharacterName$AlgorithmName.contains, com.ibm.icu.impl.UCharacterName$AlgorithmName.appendName, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_utilStringBuffer_, com.ibm.icu.impl.UCharacterName.m_algorithm_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized int getGroupChar(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getGroupLengths, com.ibm.icu.impl.UCharacterName.getGroupChar
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupcount_, com.ibm.icu.impl.UCharacterName.m_groupoffsets_, com.ibm.icu.impl.UCharacterName.m_grouplengths_, com.ibm.icu.impl.UCharacterName.m_groupinfo_, com.ibm.icu.impl.UCharacterName.m_groupsize_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getGroupChar(int arg0, char[] arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 169
        // Числовые константы: 65534, 65535
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.UCharacterUtility.skipByteSubString, java.lang.String.charAt, com.ibm.icu.impl.UCharacterUtility.compareNullTermByteSubString и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupstring_, com.ibm.icu.impl.UCharacterName.m_tokentable_, com.ibm.icu.impl.UCharacterName.m_tokenstring_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getType(int arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 56319
        // Вызовы методов: com.ibm.icu.impl.UCharacterUtility.isNonCharacter, com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getExtendedChar(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 104
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.String.charAt, java.lang.String.length, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.Integer.parseInt и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.TYPE_NAMES_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void add(int[] arg0, char arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean contains(int[] arg0, char arg1) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int add(int[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.UCharacterName.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int add(int[] arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringBuffer.charAt, com.ibm.icu.impl.UCharacterName.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addAlgorithmName(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.impl.UCharacterName$AlgorithmName.add
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_algorithm_, com.ibm.icu.impl.UCharacterName.m_nameSet_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addExtendedName(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.add
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.TYPE_NAMES_, com.ibm.icu.impl.UCharacterName.m_nameSet_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int[] addGroupName(int arg0, int arg1, byte[] arg2, int[] arg3) {
        // Байткод инструкций: 141
        // Числовые константы: 65534, 65535
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.add, java.lang.StringBuffer.setLength, com.ibm.icu.impl.UCharacterUtility.getNullTermByteSubString и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_groupstring_, com.ibm.icu.impl.UCharacterName.m_tokentable_, com.ibm.icu.impl.UCharacterName.m_utilStringBuffer_, com.ibm.icu.impl.UCharacterName.m_tokenstring_, com.ibm.icu.impl.UCharacterName.m_utilIntBuffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addGroupName(int arg0) {
        // Байткод инструкций: 149
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getGroupLengths, com.ibm.icu.impl.UCharacterName.addGroupName и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_tokentable_, com.ibm.icu.impl.UCharacterName.m_groupcount_, com.ibm.icu.impl.UCharacterName.m_nameSet_, com.ibm.icu.impl.UCharacterName.m_ISOCommentSet_, com.ibm.icu.impl.UCharacterName.m_maxISOCommentLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean initNameSetsLengths() {
        // Байткод инструкций: 42
        // Строковые константы: "0123456789ABCDEF<>-"
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.UCharacterName.add, com.ibm.icu.impl.UCharacterName.addAlgorithmName, com.ibm.icu.impl.UCharacterName.addExtendedName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.m_maxNameLength_, com.ibm.icu.impl.UCharacterName.m_nameSet_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void convert(int[] arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.impl.UCharacterName.initNameSetsLengths, com.ibm.icu.impl.UCharacterName.contains, com.ibm.icu.text.UnicodeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$200(int[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(int[] arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
