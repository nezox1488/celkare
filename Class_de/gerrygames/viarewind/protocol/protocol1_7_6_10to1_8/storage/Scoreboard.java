package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/storage/Scoreboard.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Scoreboard extends com.viaversion.viaversion.api.connection.StoredObject {

    // ========== ПОЛЯ ==========
    private java.util.HashMap teams;
    private java.util.HashSet objectives;
    private java.util.HashMap scoreTeams;
    private java.util.HashMap teamColors;
    private java.util.HashSet scoreTeamNames;
    private java.lang.String colorIndependentSidebar;
    private java.util.HashMap colorDependentSidebar;

    // ========== МЕТОДЫ ==========

    public Scoreboard(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>, java.util.HashMap.<init>, java.util.HashSet.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.objectives, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.scoreTeams, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teamColors, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.scoreTeamNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPlayerToTeam(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.HashMap.computeIfAbsent, java.util.List.add
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTeamColor(java.lang.String arg0, java.lang.Byte arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.HashMap.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teamColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Optional getTeamColor(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.HashMap.get, java.util.Optional.ofNullable
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teamColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addTeam(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.HashMap.computeIfAbsent
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeTeam(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.HashMap.remove
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.scoreTeams, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teamColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean teamExists(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashMap.containsKey
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void removePlayerFromTeam(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.HashMap.get, java.util.List.remove
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPlayerInTeam(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.HashMap.get, java.util.List.contains
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPlayerInTeam(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.HashMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.List.contains
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Optional getPlayerTeamColor(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.getTeam, java.util.Optional.isPresent, java.util.Optional.get, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.getTeamColor, java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional getTeam(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.HashMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addObjective(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.HashSet.add
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.objectives
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeObjective(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.HashSet.remove, java.util.HashMap.values, java.util.Collection.remove, java.lang.String.equals
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.objectives, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.colorDependentSidebar, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.colorIndependentSidebar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean objectiveExists(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashSet.contains
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.objectives
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String sendTeamForScore(java.lang.String arg0) {
        // Байткод инструкций: 174
        // Строковые константы: "", "ViaRewind"
        // Вызовы методов: java.lang.String.length, java.util.HashMap.containsKey, java.util.HashMap.get, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard$ScoreTeam.access$000, java.lang.Math.min и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.scoreTeams, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.scoreTeamNames, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.teams, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String removeTeamForScore(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.HashMap.remove, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard$ScoreTeam.access$000, java.util.HashSet.remove, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.scoreTeams, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.scoreTeamNames, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getColorIndependentSidebar() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.colorIndependentSidebar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.HashMap getColorDependentSidebar() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.colorDependentSidebar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setColorIndependentSidebar(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Scoreboard.colorIndependentSidebar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.List lambda$addTeam$1(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List lambda$addPlayerToTeam$0(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
