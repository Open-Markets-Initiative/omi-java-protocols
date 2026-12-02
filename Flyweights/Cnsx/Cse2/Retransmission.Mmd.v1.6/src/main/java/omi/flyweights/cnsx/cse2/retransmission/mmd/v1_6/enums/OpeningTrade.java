package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * "Y" = Opening Trade, "N" = Not Opening Trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningTrade {

    /**
     * Opening Trade
     */
    OPENING_TRADE('Y'),

    /**
     * Not Opening Trade
     */
    NOT_OPENING_TRADE('N');

    private static final OpeningTrade[] BY_WIRE = new OpeningTrade[256];

    static {
        for (OpeningTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningTrade(char wire) {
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
    public static OpeningTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
