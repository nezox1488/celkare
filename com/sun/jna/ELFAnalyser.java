package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/ELFAnalyser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ELFAnalyser {

    // ========== ПОЛЯ ==========
    private static final byte[] ELF_MAGIC;
    private static final int EF_ARM_ABI_FLOAT_HARD = 1024;
    private static final int EF_ARM_ABI_FLOAT_SOFT = 512;
    private static final int EI_DATA_BIG_ENDIAN = 2;
    private static final int E_MACHINE_ARM = 40;
    private static final int EI_CLASS_64BIT = 2;
    private final java.lang.String filename;
    private boolean ELF;
    private boolean _64Bit;
    private boolean bigEndian;
    private boolean armHardFloat;
    private boolean armSoftFloat;
    private boolean arm;

    // ========== МЕТОДЫ ==========

    public static com.sun.jna.ELFAnalyser analyse(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.ELFAnalyser.<init>, com.sun.jna.ELFAnalyser.runDetection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isELF() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.ELFAnalyser.ELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is64Bit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.ELFAnalyser._64Bit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBigEndian() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.ELFAnalyser.bigEndian
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getFilename() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.ELFAnalyser.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isArmHardFloat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.ELFAnalyser.armHardFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isArmSoftFloat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.ELFAnalyser.armSoftFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isArm() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.ELFAnalyser.arm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private ELFAnalyser(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.jna.ELFAnalyser.ELF, com.sun.jna.ELFAnalyser._64Bit, com.sun.jna.ELFAnalyser.bigEndian, com.sun.jna.ELFAnalyser.armHardFloat, com.sun.jna.ELFAnalyser.armSoftFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void runDetection() throws java.io.IOException {
        // Байткод инструкций: 145
        // Строковые константы: "r"
        // Числовые константы: 4, 4
        // Вызовы методов: java.io.RandomAccessFile.<init>, java.io.RandomAccessFile.length, java.io.RandomAccessFile.seek, java.io.RandomAccessFile.read, java.util.Arrays.equals и другие...
        // Доступ к полям: com.sun.jna.ELFAnalyser.filename, com.sun.jna.ELFAnalyser.ELF_MAGIC, com.sun.jna.ELFAnalyser.ELF, com.sun.jna.ELFAnalyser._64Bit, com.sun.jna.ELFAnalyser.bigEndian
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
