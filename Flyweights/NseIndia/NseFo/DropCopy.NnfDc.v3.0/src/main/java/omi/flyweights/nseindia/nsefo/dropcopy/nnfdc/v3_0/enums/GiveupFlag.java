package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

/**
 * Give up flag, carried on the give up confirmations and blank otherwise
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GiveupFlag {

    /**
     * Give Up Approved
     */
    GIVE_UP_APPROVED('A');

    private static final GiveupFlag[] BY_WIRE = new GiveupFlag[256];

    static {
        for (GiveupFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GiveupFlag(char wire) {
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
    public static GiveupFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
