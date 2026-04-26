package com.turikhay.caf;

// Декомпилировано с демаппингом из: com/turikhay/caf/CAFixer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CAFixer {

    // ========== ПОЛЯ ==========
    private final com.turikhay.caf.util.Logger logger;
    private static final java.lang.String LOG_PREFIX = "[CertJavaAgent] ";

    // ========== МЕТОДЫ ==========

    public static void premain(java.lang.String arg0, java.lang.instrument.Instrumentation arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: com.turikhay.caf.CAFixer.fix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void main(java.lang.String[] arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: com.turikhay.caf.CAFixer.fix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fix(com.turikhay.caf.util.Logger arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.turikhay.caf.util.Logger$PrintLogger.ofSystem, com.turikhay.caf.CAFixer.<init>, com.turikhay.caf.CAFixer.fixCA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fix() {
        // Байткод инструкций: 3
        // Вызовы методов: com.turikhay.caf.CAFixer.fix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private CAFixer(com.turikhay.caf.util.Logger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.turikhay.caf.CAFixer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fixCA() {
        // Байткод инструкций: 14
        // Строковые константы: "[CertJavaAgent] Failed"
        // Вызовы методов: com.turikhay.caf.CAFixer.updateJreCAStoreIfNecessary, com.turikhay.caf.util.Logger.logError
        // Доступ к полям: com.turikhay.caf.CAFixer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateJreCAStoreIfNecessary() throws java.lang.Exception {
        // Байткод инструкций: 24
        // Строковые константы: "Will use updated KeyStore that..."
        // Вызовы методов: com.turikhay.caf.CAFixer.loadJreCAStore, com.turikhay.caf.CAFixer.loadEmbeddedCAStore, com.turikhay.caf.CAFixer.doesContainAllCerts, com.turikhay.caf.CAStore.merge, com.turikhay.caf.CAStore.toKeyStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doesContainAllCerts(com.turikhay.caf.CAStore arg0, com.turikhay.caf.CAStore arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "Skipping ", "JRE trust store doesn't contai..."
        // Вызовы методов: com.turikhay.caf.CAStore.getCerts, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.turikhay.caf.Cert.asX509 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void log(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "[CertJavaAgent] "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.turikhay.caf.util.Logger.logMessage
        // Доступ к полям: com.turikhay.caf.CAFixer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.turikhay.caf.CAStore loadJreCAStore() throws java.lang.Exception {
        // Байткод инструкций: 15
        // Строковые константы: "java.home", "lib/security/cacerts", "changeit"
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>, java.io.FileInputStream.<init>, java.security.KeyStore.getDefaultType, com.turikhay.caf.CAStore.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.turikhay.caf.CAStore loadEmbeddedCAStore() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Строковые константы: "ca.jks", "jks", "supersecretpassword"
        // Вызовы методов: java.lang.Class.getResourceAsStream, com.turikhay.caf.CAStore.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$doesContainAllCerts$1(java.lang.Boolean arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Boolean lambda$doesContainAllCerts$0(com.turikhay.caf.Cert arg0, java.security.cert.X509Certificate arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "Embedded certificate has expir...", "Embedded certificate is not ye..."
        // Вызовы методов: java.security.cert.X509Certificate.checkValidity, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.turikhay.caf.CAFixer.log
        // Доступ к полям: java.lang.Boolean.TRUE, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
