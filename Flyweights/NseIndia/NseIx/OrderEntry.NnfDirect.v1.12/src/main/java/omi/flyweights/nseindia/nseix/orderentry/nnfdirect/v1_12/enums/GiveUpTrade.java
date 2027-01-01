package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Give up flag of the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GiveUpTrade {

    /**
     * P
     */
    P('P'),

    /**
     * Give up approved: the host sends A when a give up is approved (p178)
     */
    A('A'),

    /**
     * R
     */
    R('R');

    private static final GiveUpTrade[] BY_WIRE = new GiveUpTrade[256];

    static {
        for (GiveUpTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GiveUpTrade(char wire) {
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
    public static GiveUpTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
