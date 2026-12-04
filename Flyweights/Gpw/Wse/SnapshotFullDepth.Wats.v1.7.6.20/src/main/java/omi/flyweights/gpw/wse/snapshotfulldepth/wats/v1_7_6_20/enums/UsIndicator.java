package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Identifier of the us indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UsIndicator {

    /**
     * No trading restrictions
     */
    NOT_APPLICABLE((short) 1),

    /**
     * Trading restricted due to US Regulation S
     */
    REGULATION_S((short) 2),

    /**
     * Trading restricted due to US Regulation S with Rule 144A
     */
    REGULATION_S_PLUS_RULE_144A((short) 3);

    private static final UsIndicator[] BY_WIRE = new UsIndicator[256];

    static {
        for (UsIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UsIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static UsIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
