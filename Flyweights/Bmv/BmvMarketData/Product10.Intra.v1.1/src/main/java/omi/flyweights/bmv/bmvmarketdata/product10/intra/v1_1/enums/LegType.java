package omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.enums;

/**
 * L-Long leg C-Short leg X-Forwards chain leg P-Indicates if its parent strategy ""-Fact not generated from a strategy
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegType {

    /**
     * Long Leg
     */
    LONG_LEG('L'),

    /**
     * Short Leg
     */
    SHORT_LEG('C'),

    /**
     * Forwards Chain Leg
     */
    FORWARDS_CHAIN_LEG('X'),

    /**
     * Indicates if its parent strategy
     */
    PARENT_STRATEGY('P'),

    /**
     * "" - Fact not generated from a strategy
     */
    NOT_GENERATED_FROM_A_STRATEGY(' ');

    private static final LegType[] BY_WIRE = new LegType[256];

    static {
        for (LegType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegType(char wire) {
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
    public static LegType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
