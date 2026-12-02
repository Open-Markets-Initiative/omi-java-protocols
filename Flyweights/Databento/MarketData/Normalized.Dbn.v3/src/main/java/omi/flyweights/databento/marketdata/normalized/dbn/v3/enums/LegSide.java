package omi.flyweights.databento.marketdata.normalized.dbn.v3.enums;

/**
 * The side taken for the leg when purchasing the spread
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegSide {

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

    private static final LegSide[] BY_WIRE = new LegSide[256];

    static {
        for (LegSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegSide(char wire) {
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
    public static LegSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
