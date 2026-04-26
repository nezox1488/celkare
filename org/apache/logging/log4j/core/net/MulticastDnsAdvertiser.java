package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/MulticastDnsAdvertiser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MulticastDnsAdvertiser implements org.apache.logging.log4j.core.net.Advertiser {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private static final int MAX_LENGTH = 255;
    private static final int DEFAULT_PORT = 4555;
    private static java.lang.Object jmDNS;
    private static java.lang.Class jmDNSClass;
    private static java.lang.Class serviceInfoClass;

    // ========== МЕТОДЫ ==========

    public MulticastDnsAdvertiser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object advertise(java.util.Map arg0) {
        // Байткод инструкций: 153
        // Строковые константы: "protocol", "._log4j._", "tcp" и еще 8
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.jmDNS, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.jmDNSClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.serviceInfoClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void unadvertise(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "unregisterService", "Unable to invoke unregisterSer...", "No unregisterService method"
        // Вызовы методов: java.lang.Class.getMethod, java.lang.reflect.Method.invoke, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.jmDNS, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.jmDNSClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.serviceInfoClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object createJmDnsVersion1() {
        // Байткод инструкций: 18
        // Строковые константы: "Unable to instantiate JMDNS"
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.jmDNSClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object createJmDnsVersion3() {
        // Байткод инструкций: 30
        // Строковые константы: "create", "Unable to invoke create method", "Unable to get create method"
        // Вызовы методов: java.lang.Class.getMethod, java.lang.reflect.Method.invoke, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.jmDNSClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object buildServiceInfoVersion1(java.lang.String arg0, int arg1, java.lang.String arg2, java.util.Map arg3) {
        // Байткод инструкций: 82
        // Строковые константы: "Unable to construct ServiceInf...", "Unable to get ServiceInfo cons..."
        // Вызовы методов: java.util.Hashtable.<init>, java.lang.Class.getConstructor, java.lang.Integer.valueOf, java.lang.reflect.Constructor.newInstance, org.apache.logging.log4j.Logger.warn и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.serviceInfoClass, java.lang.Integer.TYPE, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object buildServiceInfoVersion3(java.lang.String arg0, int arg1, java.lang.String arg2, java.util.Map arg3) {
        // Байткод инструкций: 79
        // Строковые константы: "create", "Unable to invoke create method", "Unable to find create method"
        // Вызовы методов: java.lang.Class.getMethod, java.lang.Integer.valueOf, java.lang.reflect.Method.invoke, org.apache.logging.log4j.Logger.warn и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.serviceInfoClass, java.lang.Integer.TYPE, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object initializeJmDns() {
        // Байткод инструкций: 40
        // Строковые константы: "javax.jmdns.JmDNS", "javax.jmdns.ServiceInfo", "create" и еще 1
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.getMethod, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.createJmDnsVersion3, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.createJmDnsVersion1, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.jmDNSClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.serviceInfoClass, org.apache.logging.log4j.core.net.MulticastDnsAdvertiser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
