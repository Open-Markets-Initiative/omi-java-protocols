package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Identifies the settlement condition for a security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementCondition {

    /**
     * Regular Way Settlement
     */
    REGULAR_WAY_SETTLEMENT(' '),

    /**
     * Cash Only Settlement
     */
    CASH_ONLY_SETTLEMENT('A'),

    /**
     * Next Day Only Settlement
     */
    NEXT_DAY_ONLY_SETTLEMENT('B');

    private static final SettlementCondition[] BY_WIRE = new SettlementCondition[256];

    static {
        for (SettlementCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementCondition(char wire) {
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
    public static SettlementCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
