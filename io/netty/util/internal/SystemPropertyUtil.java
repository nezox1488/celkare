package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/SystemPropertyUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SystemPropertyUtil {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;

    // ========== МЕТОДЫ ==========

    public static boolean contains(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String get(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "key", "key must not be empty.", "Unable to retrieve a system pr..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.System.getSecurityManager, java.lang.System.getProperty и другие...
        // Доступ к полям: io.netty.util.internal.SystemPropertyUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean getBoolean(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 70
        // Строковые константы: "true", "yes", "1" и еще 4
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.trim, java.lang.String.toLowerCase, java.lang.String.isEmpty, java.lang.String.equals и другие...
        // Доступ к полям: io.netty.util.internal.SystemPropertyUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Unable to parse the integer sy..."
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.trim, java.lang.Integer.parseInt, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.util.internal.SystemPropertyUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long getLong(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Unable to parse the long integ..."
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.trim, java.lang.Long.parseLong, java.lang.Long.valueOf, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.util.internal.SystemPropertyUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private SystemPropertyUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
