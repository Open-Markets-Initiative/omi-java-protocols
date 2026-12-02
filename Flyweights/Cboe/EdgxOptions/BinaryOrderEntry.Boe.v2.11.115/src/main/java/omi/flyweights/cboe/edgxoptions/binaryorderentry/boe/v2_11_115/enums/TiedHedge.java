package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the TiedHedge values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TiedHedge {

    /**
     * (Default) No
     */
    DEFAULT_NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final TiedHedge[] BY_WIRE = new TiedHedge[256];

    static {
        for (TiedHedge value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TiedHedge(char wire) {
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
    public static TiedHedge get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
