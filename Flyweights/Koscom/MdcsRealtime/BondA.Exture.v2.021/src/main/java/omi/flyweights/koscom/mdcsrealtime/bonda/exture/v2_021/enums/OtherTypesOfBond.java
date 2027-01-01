package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * Other Types of Bond 1:Regular Bond 2:Equity Related Bond 3:ELS/ELB 4:DLS/DLB 5:Electronic Short-term (For the code 3 and 4; in Bond market, only ELB and DLB can be listed while ELS, DLS cannot.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OtherTypesOfBond {

    /**
     * Regular Bond
     */
    REGULAR_BOND('1'),

    /**
     * Equity Related Bond
     */
    EQUITY_RELATED_BOND('2'),

    /**
     * ELS/ELB
     */
    ELS_OR_ELB('3'),

    /**
     * DLS/DLB
     */
    DLS_OR_DLB('4'),

    /**
     * Electronic Short Term
     */
    ELECTRONIC_SHORT_TERM('5');

    private static final OtherTypesOfBond[] BY_WIRE = new OtherTypesOfBond[256];

    static {
        for (OtherTypesOfBond value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OtherTypesOfBond(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OtherTypesOfBond get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
