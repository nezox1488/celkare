package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/GeneralPurposeBit.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class GeneralPurposeBit {

    // ========== ПОЛЯ ==========
    private static final int ENCRYPTION_FLAG = 1;
    private static final int SLIDING_DICTIONARY_SIZE_FLAG = 2;
    private static final int NUMBER_OF_SHANNON_FANO_TREES_FLAG = 4;
    private static final int DATA_DESCRIPTOR_FLAG = 8;
    private static final int STRONG_ENCRYPTION_FLAG = 64;
    public static final int UFT8_NAMES_FLAG = 2048;
    private boolean languageEncodingFlag;
    private boolean dataDescriptorFlag;
    private boolean encryptionFlag;
    private boolean strongEncryptionFlag;
    private int slidingDictionarySize;
    private int numberOfShannonFanoTrees;

    // ========== МЕТОДЫ ==========

    public GeneralPurposeBit() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.languageEncodingFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.dataDescriptorFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.encryptionFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.strongEncryptionFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean usesUTF8ForNames() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.languageEncodingFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void useUTF8ForNames(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.languageEncodingFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean usesDataDescriptor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.dataDescriptorFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void useDataDescriptor(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.dataDescriptorFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean usesEncryption() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.encryptionFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void useEncryption(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.encryptionFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean usesStrongEncryption() {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.encryptionFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.strongEncryptionFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void useStrongEncryption(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.useEncryption
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.strongEncryptionFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getSlidingDictionarySize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.slidingDictionarySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getNumberOfShannonFanoTrees() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.numberOfShannonFanoTrees
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] encode() {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.getBytes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.dataDescriptorFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.languageEncodingFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.encryptionFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.strongEncryptionFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.compress.archivers.zip.GeneralPurposeBit parse(byte[] arg0, int arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.<init>, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.useDataDescriptor, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.useUTF8ForNames, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.useStrongEncryption и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.slidingDictionarySize, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.numberOfShannonFanoTrees
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 44
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.encryptionFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.strongEncryptionFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.languageEncodingFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.dataDescriptorFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 35
        // Доступ к полям: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.encryptionFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.strongEncryptionFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.languageEncodingFlag, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.dataDescriptorFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
