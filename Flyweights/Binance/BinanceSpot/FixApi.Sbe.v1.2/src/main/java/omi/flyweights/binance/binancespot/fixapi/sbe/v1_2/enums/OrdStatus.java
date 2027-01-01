package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * OrdStatus
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW('0'),

    /**
     * PartiallyFilled
     */
    PARTIALLY_FILLED('1'),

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
     * Expired
     */
    EXPIRED('C'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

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
