package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Corresponds to CrossType (549) in Cboe FIX. Type of auction order being submitted. This indicates the type of auction that will be initiated upon order entry. 1 = Automated Improvement Mechanism (AIM) 2 = Qualified Contingent Cross (QCC) 3 = Solicitation Cross (SAM) 4 = Position Compression Cross (PCC) (C1 Only)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Automated Improvement Mechamism (AIM)
     */
    AUTOMATED_IMPROVEMENT_MECHANISM('1'),

    /**
     * Qualified Contingent Cross (QCC)
     */
    QUALIFIED_CONTINGENT_CROSS('2'),

    /**
     * Solicitation Cross (SAM) (C1 and EDGX only)
     */
    SOLICITATION_CROSS('3'),

    /**
     * Position Compression Cross (PCC)* (C1 Only)
     */
    POSITION_COMPRESSION_CROSS('4'),

    /**
     * Related Futures Cross (RFC) (C1 Only) *Entry of SPX versus SPXW as a complex spread is not supported for PCC.
     */
    RELATED_FUTURES_CROSS('5');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
