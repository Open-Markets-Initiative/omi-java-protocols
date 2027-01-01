package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Category 1: Settlement Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementType {

    /**
     * Regular Settlement
     */
    REGULAR_SETTLEMENT(' '),

    /**
     * Same Day Clearing
     */
    CASH_TRADE('C'),

    /**
     * Next Day Clearing
     */
    NEXT_DAY_TRADE('N'),

    /**
     * Seller
     */
    SELLER('R');

    private static final SettlementType[] BY_WIRE = new SettlementType[256];

    static {
        for (SettlementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementType(char wire) {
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
    public static SettlementType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
