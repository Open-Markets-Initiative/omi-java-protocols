package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * Other Types of Bond 1:Regular Bond 2:Equity Related Bond 3:ELS/ELB 4:DLS/DLB 5:Electronic Short-term (For the code 3 and 4; in Bond market, only ELB and DLB can be listed while ELS, DLS cannot.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OtherTypesOfBond {

    /**
     * Regular Bond
     */
    REGULAR_BOND('1', "Regular Bond"),

    /**
     * Equity Related Bond
     */
    EQUITY_RELATED_BOND('2', "Equity Related Bond"),

    /**
     * ELS/ELB
     */
    ELS_OR_ELB('3', "ELS/ELB"),

    /**
     * DLS/DLB
     */
    DLS_OR_DLB('4', "DLS/DLB"),

    /**
     * Electronic Short Term
     */
    ELECTRONIC_SHORT_TERM('5', "Electronic Short Term");

    private final char wire;

    private final String description;

    OtherTypesOfBond(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<OtherTypesOfBond> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(REGULAR_BOND);
            case '2' -> Optional.of(EQUITY_RELATED_BOND);
            case '3' -> Optional.of(ELS_OR_ELB);
            case '4' -> Optional.of(DLS_OR_DLB);
            case '5' -> Optional.of(ELECTRONIC_SHORT_TERM);
            default -> Optional.empty();
        };
    }
}
