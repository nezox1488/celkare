package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/Unbox.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Unbox {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final int BITS_PER_INT = 32;
    private static final int RINGBUFFER_MIN_SIZE = 32;
    private static final int RINGBUFFER_SIZE;
    private static final int MASK;
    private static java.lang.ThreadLocal threadLocalState;
    private static org.apache.logging.log4j.util.Unbox$WebSafeState webSafeState;

    // ========== МЕТОДЫ ==========

    private Unbox() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int calculateRingBufferSize(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Invalid {} {}, using minimum s...", "Invalid {} {}, using default s..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, java.lang.String.valueOf, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.Integer.parseInt, java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.util.Unbox.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int ceilingNextPowerOfTwo(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.numberOfLeadingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.StringBuilder box(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder box(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder box(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder box(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder box(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder box(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder box(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder box(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getSB, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.util.Unbox$State getState() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.Unbox$State.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.util.Unbox.threadLocalState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StringBuilder getSB() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.util.Unbox.getState, org.apache.logging.log4j.util.Unbox$State.getStringBuilder, org.apache.logging.log4j.util.Unbox$WebSafeState.getStringBuilder
        // Доступ к полям: org.apache.logging.log4j.util.Constants.ENABLE_THREADLOCALS, org.apache.logging.log4j.util.Unbox.webSafeState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getRingbufferSize() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.util.Unbox.RINGBUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.util.Unbox.RINGBUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.util.Unbox.MASK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
