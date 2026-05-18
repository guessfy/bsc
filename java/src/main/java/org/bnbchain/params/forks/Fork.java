package org.bnbchain.params.forks;

public enum Fork {
    FRONTIER("Frontier"),
    FRONTIER_THAWING("Frontier Thawing"),
    HOMESTEAD("Homestead"),
    DAO("DAO"),
    TANGERINE_WHISTLE("Tangerine Whistle"),
    SPURIOUS_DRAGON("Spurious Dragon"),
    BYZANTIUM("Byzantium"),
    CONSTANTINOPLE("Constantinople"),
    PETERSBURG("Petersburg"),
    ISTANBUL("Istanbul"),
    MUIR_GLACIER("Muir Glacier"),
    BERLIN("Berlin"),
    LONDON("London"),
    ARROW_GLACIER("Arrow Glacier"),
    GRAY_GLACIER("Gray Glacier"),
    PARIS("Paris"),
    SHANGHAI("Shanghai"),
    CANCUN("Cancun"),
    PRAGUE("Prague"),
    LORENTZ("Lorentz"),
    MAXWELL("Maxwell"),
    FERMI("Fermi"),
    OSAKA("Osaka"),
    MENDEL("Mendel"),
    PASTEUR("Pasteur"),
    BPO1("BPO1"),
    BPO2("BPO2"),
    BPO3("BPO3"),
    BPO4("BPO4"),
    BPO5("BPO5"),
    AMSTERDAM("Amsterdam");

    private final String display;

    Fork(String display) { this.display = display; }

    @Override
    public String toString() { return display; }
}
