package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UBiDiProps.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UBiDiProps {

    // ========== ПОЛЯ ==========
    private int[] indexes;
    private int[] mirrors;
    private byte[] jgArray;
    private byte[] jgArray2;
    private com.ibm.icu.impl.Trie2_16 trie;
    private static final java.lang.String DATA_NAME = "ubidi";
    private static final java.lang.String DATA_TYPE = "icu";
    private static final java.lang.String DATA_FILE_NAME = "ubidi.icu";
    private static final int FMT = 1114195049;
    private static final int IX_TRIE_SIZE = 2;
    private static final int IX_MIRROR_LENGTH = 3;
    private static final int IX_JG_START = 4;
    private static final int IX_JG_LIMIT = 5;
    private static final int IX_JG_START2 = 6;
    private static final int IX_JG_LIMIT2 = 7;
    private static final int IX_MAX_VALUES = 15;
    private static final int IX_TOP = 16;
    private static final int JT_SHIFT = 5;
    private static final int BPT_SHIFT = 8;
    private static final int JOIN_CONTROL_SHIFT = 10;
    private static final int BIDI_CONTROL_SHIFT = 11;
    private static final int IS_MIRRORED_SHIFT = 12;
    private static final int MIRROR_DELTA_SHIFT = 13;
    private static final int MAX_JG_SHIFT = 16;
    private static final int CLASS_MASK = 31;
    private static final int JT_MASK = 224;
    private static final int BPT_MASK = 768;
    private static final int MAX_JG_MASK = 16711680;
    private static final int ESC_MIRROR_DELTA = -4;
    private static final int MIRROR_INDEX_SHIFT = 21;
    public static final com.ibm.icu.impl.UBiDiProps INSTANCE;

    // ========== МЕТОДЫ ==========

    private UBiDiProps() throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "ubidi.icu"
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.ICUBinary.getData, com.ibm.icu.impl.UBiDiProps.readData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readData(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 124
        // Строковые константы: "indexes[0] too small in ubidi....", "ubidi.icu: not enough bytes fo..."
        // Числовые константы: 1114195049
        // Вызовы методов: com.ibm.icu.impl.UBiDiProps$IsAcceptable.<init>, com.ibm.icu.impl.ICUBinary.readHeader, java.nio.ByteBuffer.getInt, java.io.IOException.<init>, com.ibm.icu.impl.Trie2_16.createFromSerialized и другие...
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.indexes, com.ibm.icu.impl.UBiDiProps.trie, com.ibm.icu.impl.UBiDiProps.mirrors, com.ibm.icu.impl.UBiDiProps.jgArray, com.ibm.icu.impl.UBiDiProps.jgArray2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addPropertyStarts(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 122
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.impl.UBiDiProps.getMirrorCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie, com.ibm.icu.impl.Trie2$Range.leadSurrogate, com.ibm.icu.impl.Trie2$Range.startCodePoint, com.ibm.icu.impl.UBiDiProps.indexes, com.ibm.icu.impl.UBiDiProps.mirrors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getMaxValue(int arg0) {
        // Байткод инструкций: 36
        // Числовые константы: 16711680
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.indexes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getClass(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UBiDiProps.getClassFromProps
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isMirrored(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UBiDiProps.getFlagFromProps
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final int getMirror(int arg0, int arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.impl.UBiDiProps.getMirrorDeltaFromProps, com.ibm.icu.impl.UBiDiProps.getMirrorCodePoint, com.ibm.icu.impl.UBiDiProps.getMirrorIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.indexes, com.ibm.icu.impl.UBiDiProps.mirrors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getMirror(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UBiDiProps.getMirror
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isBidiControl(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UBiDiProps.getFlagFromProps
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isJoinControl(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UBiDiProps.getFlagFromProps
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getJoiningType(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getJoiningGroup(int arg0) {
        // Байткод инструкций: 54
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.indexes, com.ibm.icu.impl.UBiDiProps.jgArray, com.ibm.icu.impl.UBiDiProps.jgArray2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getPairedBracketType(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getPairedBracket(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UBiDiProps.getMirror
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getClassFromProps(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final boolean getFlagFromProps(int arg0, int arg1) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final int getMirrorDeltaFromProps(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getMirrorCodePoint(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2097151
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getMirrorIndex(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
