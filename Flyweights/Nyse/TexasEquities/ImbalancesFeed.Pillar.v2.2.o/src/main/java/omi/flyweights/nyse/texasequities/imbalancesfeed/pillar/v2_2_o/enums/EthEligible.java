package omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums;

/**
 * The Outright series for the underlying symbol is eligible for Extended Trading Sessions: 0 - Not eligible, 1 - Eligible.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EthEligible {

    /**
     * Not Eligible
     */
    NOT_ELIGIBLE((short) 0),

    /**
     * Eligible
     */
    ELIGIBLE((short) 1);

    private static final EthEligible[] BY_WIRE = new EthEligible[256];

    static {
        for (EthEligible value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EthEligible(short wire) {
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
    public static EthEligible get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
