package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Type of price published.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceType {

    /**
     * Externally Injected
     */
    EXTERNALLY_INJECTED((short) 0),

    /**
     * Previous Last Paid Price
     */
    PREVIOUS_LAST_PAID_PRICE((short) 3),

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE((short) 4),

    /**
     * Ever last price
     */
    EVER_LAST_PRICE((short) 5);

    private static final PriceType[] BY_WIRE = new PriceType[256];

    static {
        for (PriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceType(short wire) {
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
    public static PriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
