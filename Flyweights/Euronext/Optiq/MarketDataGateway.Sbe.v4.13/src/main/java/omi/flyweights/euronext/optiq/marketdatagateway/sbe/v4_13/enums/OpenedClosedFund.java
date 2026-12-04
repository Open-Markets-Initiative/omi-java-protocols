package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_13.enums;

/**
 * openedClosedFund
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenedClosedFund {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * openedClosedFund
     */
    NO_VALUE('0');

    private static final OpenedClosedFund[] BY_WIRE = new OpenedClosedFund[256];

    static {
        for (OpenedClosedFund value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenedClosedFund(char wire) {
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
    public static OpenedClosedFund get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
