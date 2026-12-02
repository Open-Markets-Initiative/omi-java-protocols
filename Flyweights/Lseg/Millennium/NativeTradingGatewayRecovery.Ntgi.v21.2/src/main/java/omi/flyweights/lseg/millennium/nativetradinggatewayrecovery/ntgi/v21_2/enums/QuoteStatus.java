package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Defines the QuoteStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteStatus {

    /**
     * Accepted
     */
    ACCEPTED((short) 1),

    /**
     * Rejected
     */
    REJECTED((short) 2);

    private static final QuoteStatus[] BY_WIRE = new QuoteStatus[256];

    static {
        for (QuoteStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteStatus(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
