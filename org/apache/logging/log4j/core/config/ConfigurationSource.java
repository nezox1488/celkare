package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/ConfigurationSource.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ConfigurationSource {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.config.ConfigurationSource NULL_SOURCE;
    private final java.io.File file;
    private final java.net.URL url;
    private final java.lang.String location;
    private final java.io.InputStream stream;
    private final byte[] data;

    // ========== МЕТОДЫ ==========

    public ConfigurationSource(java.io.InputStream arg0, java.io.File arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "stream is null", "file is null"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.io.File.getAbsolutePath
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.stream, org.apache.logging.log4j.core.config.ConfigurationSource.file, org.apache.logging.log4j.core.config.ConfigurationSource.location, org.apache.logging.log4j.core.config.ConfigurationSource.url, org.apache.logging.log4j.core.config.ConfigurationSource.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConfigurationSource(java.io.InputStream arg0, java.net.URL arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "stream is null", "URL is null"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.net.URL.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.stream, org.apache.logging.log4j.core.config.ConfigurationSource.url, org.apache.logging.log4j.core.config.ConfigurationSource.location, org.apache.logging.log4j.core.config.ConfigurationSource.file, org.apache.logging.log4j.core.config.ConfigurationSource.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConfigurationSource(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationSource.toByteArray, org.apache.logging.log4j.core.config.ConfigurationSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ConfigurationSource(byte[] arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "data is null"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.io.ByteArrayInputStream.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.data, org.apache.logging.log4j.core.config.ConfigurationSource.stream, org.apache.logging.log4j.core.config.ConfigurationSource.file, org.apache.logging.log4j.core.config.ConfigurationSource.url, org.apache.logging.log4j.core.config.ConfigurationSource.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte[] toByteArray(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: java.io.InputStream.available, java.lang.Math.max, java.io.ByteArrayOutputStream.<init>, java.io.InputStream.read, java.io.ByteArrayOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getFile() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.URL getURL() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.URI getURI() {
        // Байткод инструкций: 62
        // Строковые константы: "file://"
        // Вызовы методов: java.net.URL.toURI, java.io.File.toURI, java.net.URI.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.url, org.apache.logging.log4j.core.config.ConfigurationSource.file, org.apache.logging.log4j.core.config.ConfigurationSource.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream getInputStream() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.ConfigurationSource resetInputStream() throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: java.io.FileInputStream.<init>, org.apache.logging.log4j.core.config.ConfigurationSource.<init>, java.net.URL.openStream
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.file, org.apache.logging.log4j.core.config.ConfigurationSource.url, org.apache.logging.log4j.core.config.ConfigurationSource.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 35
        // Строковые константы: "NULL_SOURCE", "stream (", " bytes, unknown location)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.location, org.apache.logging.log4j.core.config.ConfigurationSource.NULL_SOURCE, org.apache.logging.log4j.core.config.ConfigurationSource.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
