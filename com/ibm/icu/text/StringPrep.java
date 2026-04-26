package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/StringPrep.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StringPrep {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT = 0;
    public static final int ALLOW_UNASSIGNED = 1;
    public static final int RFC3491_NAMEPREP = 0;
    public static final int RFC3530_NFS4_CS_PREP = 1;
    public static final int RFC3530_NFS4_CS_PREP_CI = 2;
    public static final int RFC3530_NFS4_CIS_PREP = 3;
    public static final int RFC3530_NFS4_MIXED_PREP_PREFIX = 4;
    public static final int RFC3530_NFS4_MIXED_PREP_SUFFIX = 5;
    public static final int RFC3722_ISCSI = 6;
    public static final int RFC3920_NODEPREP = 7;
    public static final int RFC3920_RESOURCEPREP = 8;
    public static final int RFC4011_MIB = 9;
    public static final int RFC4013_SASLPREP = 10;
    public static final int RFC4505_TRACE = 11;
    public static final int RFC4518_LDAP = 12;
    public static final int RFC4518_LDAP_CI = 13;
    private static final int MAX_PROFILE = 13;
    private static final java.lang.String[] PROFILE_NAMES;
    private static final java.lang.ref.WeakReference[] CACHE;
    private static final int UNASSIGNED = 0;
    private static final int MAP = 1;
    private static final int PROHIBITED = 2;
    private static final int DELETE = 3;
    private static final int TYPE_LIMIT = 4;
    private static final int NORMALIZATION_ON = 1;
    private static final int CHECK_BIDI_ON = 2;
    private static final int TYPE_THRESHOLD = 65520;
    private static final int MAX_INDEX_VALUE = 16319;
    private static final int INDEX_MAPPING_DATA_SIZE = 1;
    private static final int NORM_CORRECTNS_LAST_UNI_VERSION = 2;
    private static final int ONE_UCHAR_MAPPING_INDEX_START = 3;
    private static final int TWO_UCHARS_MAPPING_INDEX_START = 4;
    private static final int THREE_UCHARS_MAPPING_INDEX_START = 5;
    private static final int FOUR_UCHARS_MAPPING_INDEX_START = 6;
    private static final int OPTIONS = 7;
    private static final int INDEX_TOP = 16;
    private com.ibm.icu.impl.CharTrie sprepTrie;
    private int[] indexes;
    private char[] mappingData;
    private com.ibm.icu.util.VersionInfo sprepUniVer;
    private com.ibm.icu.util.VersionInfo normCorrVer;
    private boolean doNFKC;
    private boolean checkBiDi;
    private com.ibm.icu.impl.UBiDiProps bdp;

    // ========== МЕТОДЫ ==========

    private char getCodePointValue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.CharTrie.getCodePointValue
        // Доступ к полям: com.ibm.icu.text.StringPrep.sprepTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private static com.ibm.icu.util.VersionInfo getVersionInfo(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.util.VersionInfo.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.VersionInfo getVersionInfo(byte[] arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.VersionInfo.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public StringPrep(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getByteBufferFromInputStreamAndCloseStream, com.ibm.icu.text.StringPrep.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private StringPrep(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 102
        // Строковые константы: "Normalization Correction versi..."
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.StringPrepDataReader.<init>, com.ibm.icu.impl.StringPrepDataReader.readIndexes, com.ibm.icu.impl.CharTrie.<init>, com.ibm.icu.impl.StringPrepDataReader.read и другие...
        // Доступ к полям: com.ibm.icu.text.StringPrep.indexes, com.ibm.icu.text.StringPrep.sprepTrie, com.ibm.icu.text.StringPrep.mappingData, com.ibm.icu.text.StringPrep.doNFKC, com.ibm.icu.text.StringPrep.checkBiDi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.StringPrep getInstance(int arg0) {
        // Байткод инструкций: 86
        // Строковые константы: "Bad profile type", ".spp"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.ref.WeakReference.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.StringPrep.CACHE, com.ibm.icu.text.StringPrep.PROFILE_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final void getValues(char arg0, com.ibm.icu.text.StringPrep$Values arg1) {
        // Байткод инструкций: 69
        // Числовые константы: 65520, 65520
        // Вызовы методов: com.ibm.icu.text.StringPrep$Values.reset и другие...
        // Доступ к полям: com.ibm.icu.text.StringPrep$Values.type, com.ibm.icu.text.StringPrep$Values.isIndex, com.ibm.icu.text.StringPrep$Values.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StringBuffer map(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 148
        // Строковые константы: "An unassigned code point was f..."
        // Вызовы методов: com.ibm.icu.text.StringPrep$Values.<init>, java.lang.StringBuffer.<init>, com.ibm.icu.text.UCharacterIterator.nextCodePoint, com.ibm.icu.text.StringPrep.getCodePointValue, com.ibm.icu.text.StringPrep.getValues и другие...
        // Доступ к полям: com.ibm.icu.text.StringPrep$Values.type, com.ibm.icu.text.StringPrep$Values.isIndex, com.ibm.icu.text.StringPrep$Values.value, com.ibm.icu.text.StringPrep.indexes, com.ibm.icu.text.StringPrep.mappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuffer normalize(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.StringBuffer.toString, com.ibm.icu.text.Normalizer.normalize, java.lang.StringBuffer.<init>
        // Доступ к полям: com.ibm.icu.text.Normalizer.NFKC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer prepare(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 167
        // Строковые константы: "A prohibited code point was fo...", "The input does not conform to ...", "The input does not conform to ..."
        // Вызовы методов: com.ibm.icu.text.StringPrep.map, com.ibm.icu.text.StringPrep.normalize, com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.StringPrep$Values.<init>, com.ibm.icu.text.UCharacterIterator.nextCodePoint и другие...
        // Доступ к полям: com.ibm.icu.text.StringPrep.doNFKC, com.ibm.icu.text.StringPrep$Values.type, com.ibm.icu.text.StringPrep$Values.value, com.ibm.icu.text.StringPrep.checkBiDi, com.ibm.icu.text.StringPrep.bdp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String prepare(java.lang.String arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.StringPrep.prepare, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
