package io.netty.handler.ipfilter;

// Декомпилировано с демаппингом из: io/netty/handler/ipfilter/IpSubnetFilterRule$Ip4SubnetFilterRule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class IpSubnetFilterRule$Ip4SubnetFilterRule implements io.netty.handler.ipfilter.IpFilterRule {

    // ========== ПОЛЯ ==========
    private final int networkAddress;
    private final int subnetMask;
    private final io.netty.handler.ipfilter.IpFilterRuleType ruleType;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private IpSubnetFilterRule$Ip4SubnetFilterRule(java.net.Inet4Address arg0, int arg1, io.netty.handler.ipfilter.IpFilterRuleType arg2) {
        // Байткод инструкций: 37
        // Строковые константы: "IPv4 requires the subnet prefi..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.prefixToSubnetMask
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.subnetMask, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.networkAddress, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.ruleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.ipToInt
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.subnetMask, io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.networkAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.ipfilter.IpFilterRuleType ruleType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.ruleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int ipToInt(java.net.Inet4Address arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.net.Inet4Address.getAddress, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int prefixToSubnetMask(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -1, -1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    IpSubnetFilterRule$Ip4SubnetFilterRule(java.net.Inet4Address arg0, int arg1, io.netty.handler.ipfilter.IpFilterRuleType arg2, io.netty.handler.ipfilter.IpSubnetFilterRule$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ipfilter.IpSubnetFilterRule$Ip4SubnetFilterRule.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
