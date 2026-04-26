package org.apache.commons.codec.digest;

// Декомпилировано с демаппингом из: org/apache/commons/codec/digest/UnixCrypt.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UnixCrypt {

    // ========== ПОЛЯ ==========
    private static final int[] CON_SALT;
    private static final int[] COV2CHAR;
    private static final char[] SALT_CHARS;
    private static final boolean[] SHIFT2;
    private static final int[][] SKB;
    private static final int[][] SPTRANS;

    // ========== МЕТОДЫ ==========

    public UnixCrypt() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String crypt(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.UnixCrypt.crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String crypt(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 206
        // Строковые константы: "", "^[./0123456789ABCDEFGHIJKLMNOP...", "Invalid salt value: " и еще 1
        // Вызовы методов: java.util.Random.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Random.nextInt, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.codec.digest.UnixCrypt.SALT_CHARS, org.apache.commons.codec.digest.UnixCrypt.CON_SALT, org.apache.commons.codec.digest.UnixCrypt.COV2CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String crypt(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.digest.UnixCrypt.crypt
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String crypt(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.digest.UnixCrypt.crypt
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int[] body(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 152
        // Числовые константы: 1431655765, 16711935, 858993459, 65535, 252645135
        // Вызовы методов: org.apache.commons.codec.digest.UnixCrypt.dEncrypt, org.apache.commons.codec.digest.UnixCrypt.permOp и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int byteToUnsigned(byte arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int dEncrypt(int arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 128
        // Доступ к полям: org.apache.commons.codec.digest.UnixCrypt.SPTRANS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int[] desSetKey(byte[] arg0) {
        // Байткод инструкций: 310
        // Числовые константы: 252645135, -859045888, -859045888, 1431655765, 16711935 и еще 9
        // Вызовы методов: org.apache.commons.codec.digest.UnixCrypt.fourBytesToInt, org.apache.commons.codec.digest.UnixCrypt.permOp, org.apache.commons.codec.digest.UnixCrypt.hPermOp и другие...
        // Доступ к полям: org.apache.commons.codec.digest.UnixCrypt.SHIFT2, org.apache.commons.codec.digest.UnixCrypt.SKB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int fourBytesToInt(byte[] arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.commons.codec.digest.UnixCrypt.byteToUnsigned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hPermOp(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void intToFourBytes(int arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 39
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void permOp(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
