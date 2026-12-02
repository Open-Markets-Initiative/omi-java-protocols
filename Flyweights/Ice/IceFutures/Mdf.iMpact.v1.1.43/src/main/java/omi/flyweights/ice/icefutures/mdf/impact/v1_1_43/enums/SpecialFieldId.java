package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums;

/**
 * Special field type
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SpecialFieldId {

    /**
     * Eris Futures Price
     */
    ALT_PRICE((byte) 1),

    /**
     * High Eris Futures Price
     */
    ALT_HIGH_PRICE((byte) 2),

    /**
     * Low Eris Futures Price
     */
    ALT_LOW_PRICE((byte) 3),

    /**
     * Volume-weighted Average Eris Futures Price
     */
    ALT_VWAP((byte) 4),

    /**
     * Last Trade Eris Futures Price
     */
    ALT_LAST_TRADE_PRICE((byte) 5),

    /**
     * Order is All-Or-None
     */
    AON((byte) 6);

    private static final SpecialFieldId[] BY_WIRE = new SpecialFieldId[256];

    static {
        for (SpecialFieldId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SpecialFieldId(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SpecialFieldId get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
