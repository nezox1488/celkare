package io.netty.handler.ipfilter;

// Декомпилировано с демаппингом из: io/netty/handler/ipfilter/IpSubnetFilterRule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class IpSubnetFilterRule implements io.netty.handler.ipfilter.IpFilterRule {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ipfilter.IpFilterRule filterRule;

    // ========== МЕТОДЫ ==========

    public IpSubnetFilterRule(java.lang.String arg0, int arg1, io.netty.handler.ipfilter.IpFilterRuleType arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "ipAddress"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.SocketUtils.addressByName, io.netty.handler.ipfilter.IpSubnetFilterRule.selectFilterRule, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule.filterRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IpSubnetFilterRule(java.net.InetAddress arg0, int arg1, io.netty.handler.ipfilter.IpFilterRuleType arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.ipfilter.IpSubnetFilterRule.selectFilterRule
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule.filterRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.handler.ipfilter.IpFilterRule selectFilterRule(java.net.InetAddress arg0, int arg1, io.netty.handler.ipfilter.IpFilterRuleType arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "ipAddress", "ruleType", "Only IPv4 and IPv6 addresses a..."
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.<init>, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.<init>, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean matches(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ipfilter.IpFilterRule.matches
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule.filterRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.ipfilter.IpFilterRuleType ruleType() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ipfilter.IpFilterRule.ruleType
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule.filterRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
