package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Channel end flag
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Endofchannel {

    /**
     * Market data updates have ended
     */
    MARKET_DATA_UPDATES_HAVE_ENDED('Y'),

    /**
     * Market data updates have not ended
     */
    MARKET_DATA_UPDATES_HAVE_NOT_ENDED('N');

    private static final Endofchannel[] BY_WIRE = new Endofchannel[256];

    static {
        for (Endofchannel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Endofchannel(char wire) {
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
    public static Endofchannel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
