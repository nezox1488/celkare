package org.apache.http.util;

// Декомпилировано с демаппингом из: org/apache/http/util/VersionInfo.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class VersionInfo {

    // ========== ПОЛЯ ==========
    public static final java.lang.String UNAVAILABLE = "UNAVAILABLE";
    public static final java.lang.String VERSION_PROPERTY_FILE = "version.properties";
    public static final java.lang.String PROPERTY_MODULE = "info.module";
    public static final java.lang.String PROPERTY_RELEASE = "info.release";
    public static final java.lang.String PROPERTY_TIMESTAMP = "info.timestamp";
    private final java.lang.String infoPackage;
    private final java.lang.String infoModule;
    private final java.lang.String infoRelease;
    private final java.lang.String infoTimestamp;
    private final java.lang.String infoClassloader;

    // ========== МЕТОДЫ ==========

    protected VersionInfo(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) {
        // Байткод инструкций: 46
        // Строковые константы: "Package identifier", "UNAVAILABLE", "UNAVAILABLE" и еще 2
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.util.VersionInfo.infoPackage, org.apache.http.util.VersionInfo.infoModule, org.apache.http.util.VersionInfo.infoRelease, org.apache.http.util.VersionInfo.infoTimestamp, org.apache.http.util.VersionInfo.infoClassloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getPackage() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.VersionInfo.infoPackage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getModule() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.VersionInfo.infoModule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getRelease() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.VersionInfo.infoRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getTimestamp() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.VersionInfo.infoTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getClassloader() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.VersionInfo.infoClassloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 83
        // Строковые константы: "VersionInfo(", "UNAVAILABLE", "UNAVAILABLE" и еще 1
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.equals, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.util.VersionInfo.infoPackage, org.apache.http.util.VersionInfo.infoModule, org.apache.http.util.VersionInfo.infoRelease, org.apache.http.util.VersionInfo.infoTimestamp, org.apache.http.util.VersionInfo.infoClassloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.util.VersionInfo[] loadVersionInfo(java.lang.String[] arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "Package identifier array"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.ArrayList.<init>, org.apache.http.util.VersionInfo.loadVersionInfo, java.util.List.add, java.util.List.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.util.VersionInfo loadVersionInfo(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "Package identifier", "/", "version.properties"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.StringBuilder.<init>, java.lang.String.replace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.http.util.VersionInfo fromMap(java.lang.String arg0, java.util.Map arg1, java.lang.ClassLoader arg2) {
        // Байткод инструкций: 81
        // Строковые константы: "Package identifier", "info.module", "info.release" и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.get, java.lang.String.length, java.lang.String.equals, java.lang.Object.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getUserAgent(java.lang.String arg0, java.lang.String arg1, java.lang.Class arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "UNAVAILABLE", "java.version", "/" и еще 2
        // Вызовы методов: java.lang.Class.getClassLoader, org.apache.http.util.VersionInfo.loadVersionInfo, org.apache.http.util.VersionInfo.getRelease, java.lang.System.getProperty, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
