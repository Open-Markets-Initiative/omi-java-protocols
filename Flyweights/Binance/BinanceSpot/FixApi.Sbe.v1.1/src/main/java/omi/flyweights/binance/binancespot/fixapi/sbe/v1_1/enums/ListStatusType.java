package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * ListStatusType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ListStatusType {

    /**
     * Response
     */
    RESPONSE((short) 2),

    /**
     * ExecStarted
     */
    EXEC_STARTED((short) 4),

    /**
     * AllDone
     */
    ALL_DONE((short) 5),

    /**
     * Updated
     */
    UPDATED((short) 100),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254);

    private static final ListStatusType[] BY_WIRE = new ListStatusType[256];

    static {
        for (ListStatusType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ListStatusType(short wire) {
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
    public static ListStatusType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
