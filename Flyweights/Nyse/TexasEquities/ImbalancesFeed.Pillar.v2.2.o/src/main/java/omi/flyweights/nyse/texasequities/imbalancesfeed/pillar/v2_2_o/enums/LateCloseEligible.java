package omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums;

/**
 * The Outright series for the underlying symbol is eligible for a later Core session close: 0 - Not eligible, 1 - Eligible.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LateCloseEligible {

    /**
     * Not Eligible
     */
    NOT_ELIGIBLE((short) 0),

    /**
     * Eligible
     */
    ELIGIBLE((short) 1);

    private static final LateCloseEligible[] BY_WIRE = new LateCloseEligible[256];

    static {
        for (LateCloseEligible value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LateCloseEligible(short wire) {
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
    public static LateCloseEligible get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
