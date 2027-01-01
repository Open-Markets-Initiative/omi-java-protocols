package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * F: Farther month contract(Time spread) N: Nearby month contract(Time spread H: High Price Contract (Money Spread) L: Low Price Contract (Money Spread) C: Short-term contract(Intercommodity spread).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpreadTypeCode {

    /**
     * Farther month contract(Time spread)
     */
    FARTHER_MONTH_CONTRACT('F'),

    /**
     * Nearby month contract(Time spread)
     */
    NEARBY_MONTH_CONTRACT('N'),

    /**
     * High Price Contract (Money Spread)
     */
    HIGH_PRICE_CONTRACT('H'),

    /**
     * Low Price Contract (Money Spread)
     */
    LOW_PRICE_CONTRACT('L'),

    /**
     * Short-term contract(Intercommodity spread)
     */
    SHORT_TERM_CONTRACT('C');

    private static final SpreadTypeCode[] BY_WIRE = new SpreadTypeCode[256];

    static {
        for (SpreadTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpreadTypeCode(char wire) {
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
    public static SpreadTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
