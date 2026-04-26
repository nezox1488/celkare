package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/PropertiesUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class PropertiesUtil {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.util.PropertiesUtil LOG4J_PROPERTIES;
    private final java.util.Properties props;

    // ========== МЕТОДЫ ==========

    public PropertiesUtil(java.util.Properties arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.util.PropertiesUtil.props
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PropertiesUtil(java.lang.String arg0) {
        // Байткод инструкций: 100
        // Строковые константы: "Unable to read "
        // Вызовы методов: java.lang.Object.<init>, java.util.Properties.<init>, org.apache.logging.log4j.util.LoaderUtil.findResources, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.logging.log4j.util.PropertiesUtil.props
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Properties loadClose(java.io.InputStream arg0, java.lang.Object arg1) {
        // Байткод инструкций: 84
        // Строковые константы: "Unable to close ", "Unable to read ", "Unable to close " и еще 1
        // Вызовы методов: java.util.Properties.<init>, java.util.Properties.load, java.io.InputStream.close, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.util.PropertiesUtil getProperties() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.util.PropertiesUtil.LOG4J_PROPERTIES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBooleanProperty(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBooleanProperty(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "true"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.nio.charset.Charset getCharsetProperty(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.logging.log4j.util.PropertiesUtil.getCharsetProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharsetProperty(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.nio.charset.Charset.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDoubleProperty(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.Double.parseDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getIntegerProperty(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLongProperty(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.Long.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String getStringProperty(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.System.getProperty, java.util.Properties.getProperty
        // Доступ к полям: org.apache.logging.log4j.util.PropertiesUtil.props
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getStringProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Properties getSystemProperties() {
        // Байткод инструкций: 16
        // Строковые константы: "Unable to access system proper..."
        // Вызовы методов: java.lang.System.getProperties, java.util.Properties.<init>, org.apache.logging.log4j.util.LowLevelLogUtil.logException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Properties extractSubset(java.util.Properties arg0, java.lang.String arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: java.util.Properties.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map partitionOnCommonPrefixes(java.util.Properties arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>, java.util.Properties.stringPropertyNames, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOsWindows() {
        // Байткод инструкций: 6
        // Строковые константы: "os.name", "Windows"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
