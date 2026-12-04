package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

/**
 * 1 = Acknowledgement, 2 = Expired, 3 = Rejected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRequestStatus {

    /**
     * Acknowledgement
     */
    ACKNOWLEDGEMENT((short) 1),

    /**
     * Expired
     */
    EXPIRED((short) 2),

    /**
     * Rejected
     */
    REJECTED((short) 3);

    private static final QuoteRequestStatus[] BY_WIRE = new QuoteRequestStatus[256];

    static {
        for (QuoteRequestStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteRequestStatus(short wire) {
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
    public static QuoteRequestStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
