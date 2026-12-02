package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums;

/**
 * Indicate if the PreviousSettlementDayPrice is populated, ‘Y’ or ‘N’.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HasPreviousDaySettlementPrice {

    /**
     * Has Previous Day Settlement Price
     */
    YES('Y'),

    /**
     * Does Not Have Previous Day Settlement Price
     */
    NO('N');

    private static final HasPreviousDaySettlementPrice[] BY_WIRE = new HasPreviousDaySettlementPrice[256];

    static {
        for (HasPreviousDaySettlementPrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HasPreviousDaySettlementPrice(char wire) {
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
    public static HasPreviousDaySettlementPrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
