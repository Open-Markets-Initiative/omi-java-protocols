package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Closing PriceTrading Possibility in the After Hours.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingPriceTradingPossibilityInTheAfterHours {

    /**
     * Y
     */
    YES('Y'),

    /**
     * N
     */
    NO('N');

    private static final ClosingPriceTradingPossibilityInTheAfterHours[] BY_WIRE = new ClosingPriceTradingPossibilityInTheAfterHours[256];

    static {
        for (ClosingPriceTradingPossibilityInTheAfterHours value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingPriceTradingPossibilityInTheAfterHours(char wire) {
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
    public static ClosingPriceTradingPossibilityInTheAfterHours get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
