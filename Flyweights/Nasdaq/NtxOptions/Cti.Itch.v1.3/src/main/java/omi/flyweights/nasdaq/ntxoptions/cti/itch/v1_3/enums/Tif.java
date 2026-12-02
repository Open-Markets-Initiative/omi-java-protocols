package omi.flyweights.nasdaq.ntxoptions.cti.itch.v1_3.enums;

/**
 * Time In Force for the order/quote/sweep
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Tif {

    /**
     * IOC
     */
    IOC('I'),

    /**
     * DAY
     */
    DAY('D'),

    /**
     * GTC
     */
    GTC('G'),

    /**
     * OPG
     */
    OPG('O'),

    /**
     * Not Applicable (quotes, manual trades, trade cancels and corrections)
     */
    NOT_APPLICABLE(' ');

    private static final Tif[] BY_WIRE = new Tif[256];

    static {
        for (Tif value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Tif(char wire) {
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
    public static Tif get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
