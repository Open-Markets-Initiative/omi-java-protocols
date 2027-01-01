package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * Specifies placement of the decimal point in price fields for this security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SymbolPriceScaleCode {

    /**
     * Low Priced Securities
     */
    LOW_PRICED_SECURITIES((short) 6),

    /**
     * Medium Priced Securities
     */
    MEDIUM_PRICED_SECURITIES((short) 4),

    /**
     * High Priced Securities
     */
    HIGH_PRICED_SECURITIES((short) 3);

    private static final SymbolPriceScaleCode[] BY_WIRE = new SymbolPriceScaleCode[256];

    static {
        for (SymbolPriceScaleCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SymbolPriceScaleCode(short wire) {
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
    public static SymbolPriceScaleCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
