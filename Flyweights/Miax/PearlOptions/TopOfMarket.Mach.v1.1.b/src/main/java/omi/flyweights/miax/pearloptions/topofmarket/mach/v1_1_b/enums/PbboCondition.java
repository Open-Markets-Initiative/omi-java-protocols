package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.enums;

/**
 * PBBO Condition Value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PbboCondition {

    /**
     * Regular Eligible For Automatic Execution
     */
    REGULAR('A'),

    /**
     * Quote Contains Public Customer Interest Priority And Non Priority Customer Interest
     */
    PUBLIC_CUSTOMER_INTEREST('B'),

    /**
     * Quote Is Not Firm On This Side
     */
    NOT_FIRM('C'),

    /**
     * Reserved For Future Use
     */
    RESERVED('R'),

    /**
     * Trading Halt
     */
    TRADING_HALT('T');

    private static final PbboCondition[] BY_WIRE = new PbboCondition[256];

    static {
        for (PbboCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PbboCondition(char wire) {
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
    public static PbboCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
