package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UCharacterNameReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class UCharacterNameReader implements com.ibm.icu.impl.ICUBinary$Authenticate {

    // ========== ПОЛЯ ==========
    private java.nio.ByteBuffer m_byteBuffer_;
    private static final int GROUP_INFO_SIZE_ = 3;
    private int m_tokenstringindex_;
    private int m_groupindex_;
    private int m_groupstringindex_;
    private int m_algnamesindex_;
    private static final int ALG_INFO_SIZE_ = 12;
    private static final int DATA_FORMAT_ID_ = 1970168173;

    // ========== МЕТОДЫ ==========

    public boolean isDataVersionAcceptable(byte[] arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected UCharacterNameReader(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Числовые константы: 1970168173
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.ICUBinary.readHeader
        // Доступ к полям: com.ibm.icu.impl.UCharacterNameReader.m_byteBuffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void read(com.ibm.icu.impl.UCharacterName arg0) throws java.io.IOException {
        // Байткод инструкций: 123
        // Строковые константы: "unames.icu read error: Algorit..."
        // Вызовы методов: java.nio.ByteBuffer.getInt, java.nio.ByteBuffer.getChar, com.ibm.icu.impl.ICUBinary.getChars, java.nio.ByteBuffer.get, com.ibm.icu.impl.UCharacterName.setToken и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterNameReader.m_byteBuffer_, com.ibm.icu.impl.UCharacterNameReader.m_tokenstringindex_, com.ibm.icu.impl.UCharacterNameReader.m_groupindex_, com.ibm.icu.impl.UCharacterNameReader.m_groupstringindex_, com.ibm.icu.impl.UCharacterNameReader.m_algnamesindex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean authenticate(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 1970168173
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getVersionByteArrayFromCompactInt, java.util.Arrays.equals, com.ibm.icu.impl.UCharacterNameReader.isDataVersionAcceptable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.ibm.icu.impl.UCharacterName$AlgorithmName readAlg() throws java.io.IOException {
        // Байткод инструкций: 112
        // Вызовы методов: com.ibm.icu.impl.UCharacterName$AlgorithmName.<init>, java.nio.ByteBuffer.getInt, java.nio.ByteBuffer.get, com.ibm.icu.impl.UCharacterName$AlgorithmName.setInfo, java.nio.ByteBuffer.getChar и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterNameReader.m_byteBuffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
