package omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums;

/**
 * Specifies placement of the decimal point in price fields for this security on the Pillar equity markets. See Prices: 6 - low priced securities, 4 - medium priced securities, 3 - high priced securities.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceScaleCode {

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

    private static final PriceScaleCode[] BY_WIRE = new PriceScaleCode[256];

    static {
        for (PriceScaleCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceScaleCode(short wire) {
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
    public static PriceScaleCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
