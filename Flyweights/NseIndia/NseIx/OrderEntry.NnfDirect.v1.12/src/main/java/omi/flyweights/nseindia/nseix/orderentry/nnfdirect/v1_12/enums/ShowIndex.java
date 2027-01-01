package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Set to T for the Trim-NNF protocol, the only protocol the direct interface supports
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShowIndex {

    /**
     * Trim-NNF protocol
     */
    TRIM_NNF_PROTOCOL('T');

    private static final ShowIndex[] BY_WIRE = new ShowIndex[256];

    static {
        for (ShowIndex value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShowIndex(char wire) {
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
    public static ShowIndex get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
