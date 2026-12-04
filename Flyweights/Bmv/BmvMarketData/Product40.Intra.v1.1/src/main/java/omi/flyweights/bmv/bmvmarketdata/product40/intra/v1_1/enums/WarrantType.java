package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums;

/**
 * Warrant type: "C"-Buy "V"-Sell “Null”-For BIVA’s instruments
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WarrantType {

    /**
     * Buy
     */
    BUY('C'),

    /**
     * Sell
     */
    SELL('V');

    private static final WarrantType[] BY_WIRE = new WarrantType[256];

    static {
        for (WarrantType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WarrantType(char wire) {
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
    public static WarrantType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
