package omi.flyweights.databento.marketdata.normalized.dbn.v1.enums;

/**
 * Reserved for future use
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnpairedSide {

    /**
     * A sell order or sell aggressor in a trade
     */
    ASK('A'),

    /**
     * A buy order or a buy aggressor in a trade
     */
    BID('B'),

    /**
     * No side specified by the original source
     */
    NONE('N');

    private static final UnpairedSide[] BY_WIRE = new UnpairedSide[256];

    static {
        for (UnpairedSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnpairedSide(char wire) {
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
    public static UnpairedSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
