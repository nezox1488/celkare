package io.netty.handler.ipfilter;

// Декомпилировано с демаппингом из: io/netty/handler/ipfilter/IpSubnetFilterRule$Ip6SubnetFilterRule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class IpSubnetFilterRule$Ip6SubnetFilterRule implements io.netty.handler.ipfilter.IpFilterRule {

    // ========== ПОЛЯ ==========
    private static final java.math.BigInteger MINUS_ONE;
    private final java.math.BigInteger networkAddress;
    private final java.math.BigInteger subnetMask;
    private final io.netty.handler.ipfilter.IpFilterRuleType ruleType;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private IpSubnetFilterRule$Ip6SubnetFilterRule(java.net.Inet6Address arg0, int arg1, io.netty.handler.ipfilter.IpFilterRuleType arg2) {
        // Байткод инструкций: 37
        // Строковые константы: "IPv6 requires the subnet prefi..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.prefixToSubnetMask
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.subnetMask, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.networkAddress, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.ruleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.ipToInt, java.math.BigInteger.and, java.math.BigInteger.equals
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.subnetMask, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.networkAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.ipfilter.IpFilterRuleType ruleType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.ruleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.math.BigInteger ipToInt(java.net.Inet6Address arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.net.Inet6Address.getAddress, java.lang.AssertionError.<init>, java.math.BigInteger.<init>
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.math.BigInteger prefixToSubnetMask(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.math.BigInteger.shiftLeft
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.MINUS_ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    IpSubnetFilterRule$Ip6SubnetFilterRule(java.net.Inet6Address arg0, int arg1, io.netty.handler.ipfilter.IpFilterRuleType arg2, io.netty.handler.ipfilter.IpSubnetFilterRule$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip6SubnetFilterRule.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
