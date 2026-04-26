package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/HostsFileParser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HostsFileParser {

    // ========== ПОЛЯ ==========
    private static final java.lang.String WINDOWS_DEFAULT_SYSTEM_ROOT = "C:\Windows";
    private static final java.lang.String WINDOWS_HOSTS_FILE_RELATIVE_PATH = "\system32\drivers\etc\hosts";
    private static final java.lang.String X_PLATFORMS_HOSTS_FILE_PATH = "/etc/hosts";
    private static final java.util.regex.Pattern WHITESPACES;
    private static final io.netty.util.internal.logging.InternalLogger logger;

    // ========== МЕТОДЫ ==========

    private static java.io.File locateHostsFile() {
        // Байткод инструкций: 33
        // Строковые константы: "SystemRoot", "\system32\drivers\etc\hosts", "C:\Windows\system32\drivers\et..." и еще 1
        // Вызовы методов: io.netty.util.internal.PlatformDependent.isWindows, java.lang.StringBuilder.<init>, java.lang.System.getenv, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.HostsFileEntries parseSilently() {
        // Байткод инструкций: 23
        // Строковые константы: "Failed to load and parse hosts..."
        // Вызовы методов: io.netty.resolver.HostsFileParser.locateHostsFile, io.netty.resolver.HostsFileParser.parse, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.File.getPath
        // Доступ к полям: io.netty.resolver.HostsFileParser.logger, io.netty.resolver.HostsFileEntries.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.HostsFileEntries parse() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.resolver.HostsFileParser.locateHostsFile, io.netty.resolver.HostsFileParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.HostsFileEntries parse(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "file"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.io.File.exists, java.io.File.isFile, java.io.FileReader.<init>, java.io.BufferedReader.<init>
        // Доступ к полям: io.netty.resolver.HostsFileEntries.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.HostsFileEntries parse(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 199
        // Строковые константы: "reader", "Failed to close a reader", "Failed to close a reader"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.io.BufferedReader.<init>, java.util.HashMap.<init>, java.io.BufferedReader.readLine, java.lang.String.indexOf и другие...
        // Доступ к полям: io.netty.resolver.HostsFileParser.WHITESPACES, java.util.Locale.ENGLISH, io.netty.resolver.HostsFileEntries.EMPTY, io.netty.resolver.HostsFileParser.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HostsFileParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
