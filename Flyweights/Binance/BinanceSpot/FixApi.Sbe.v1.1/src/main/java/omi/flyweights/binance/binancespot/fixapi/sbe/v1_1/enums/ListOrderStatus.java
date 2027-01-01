package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * ListOrderStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ListOrderStatus {

    /**
     * Executing
     */
    EXECUTING((short) 3),

    /**
     * AllDone
     */
    ALL_DONE((short) 6),

    /**
     * Reject
     */
    REJECT((short) 7),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254);

    private static final ListOrderStatus[] BY_WIRE = new ListOrderStatus[256];

    static {
        for (ListOrderStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ListOrderStatus(short wire) {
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
    public static ListOrderStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
