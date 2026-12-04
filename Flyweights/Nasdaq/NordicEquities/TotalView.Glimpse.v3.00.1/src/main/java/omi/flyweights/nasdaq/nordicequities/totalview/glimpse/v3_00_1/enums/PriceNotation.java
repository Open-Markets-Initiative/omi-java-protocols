package omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums;

/**
 * Populated with M if price is monetary value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceNotation {

    /**
     * Monetary Value
     */
    MONETARY_VALUE('M');

    private static final PriceNotation[] BY_WIRE = new PriceNotation[256];

    static {
        for (PriceNotation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceNotation(char wire) {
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
    public static PriceNotation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
