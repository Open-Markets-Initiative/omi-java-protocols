package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums;

/**
 * The status of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW('0'),

    /**
     * PartialFilled
     */
    PARTIAL_FILLED('1'),

    /**
     * Filled
     */
    FILLED('2'),

    /**
     * Canceled
     */
    CANCELED('4'),

    /**
     * PendingCancel
     */
    PENDING_CANCEL('6'),

    /**
     * Rejected
     */
    REJECTED('8'),

    /**
     * PendingNew
     */
    PENDING_NEW('A'),

    /**
     * PendingReplace
     */
    PENDING_REPLACE('E'),

    /**
     * Expired
     */
    EXPIRED('C');

    private static final OrdStatus[] BY_WIRE = new OrdStatus[256];

    static {
        for (OrdStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdStatus(char wire) {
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
    public static OrdStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
