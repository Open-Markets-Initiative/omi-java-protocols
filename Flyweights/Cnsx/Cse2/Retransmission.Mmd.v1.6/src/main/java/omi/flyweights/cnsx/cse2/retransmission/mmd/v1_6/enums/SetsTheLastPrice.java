package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * "Y" = Last sale, "N" = Not last sale.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SetsTheLastPrice {

    /**
     * Last Sale
     */
    LAST_SALE('Y'),

    /**
     * Not Last Sale
     */
    NOT_LAST_SALE('N');

    private static final SetsTheLastPrice[] BY_WIRE = new SetsTheLastPrice[256];

    static {
        for (SetsTheLastPrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SetsTheLastPrice(char wire) {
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
    public static SetsTheLastPrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
