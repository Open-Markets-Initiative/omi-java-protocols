package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Rejection motive
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelRejectReason {

    /**
     * No Permission
     */
    NO_PERMISSION('G'),

    /**
     * Cancelled Because Of Market State
     */
    CANCELLED_BECAUSE_OF_MARKET_STATE('8'),

    /**
     * Invalid Data
     */
    INVALID_DATA('9');

    private static final MassCancelRejectReason[] BY_WIRE = new MassCancelRejectReason[256];

    static {
        for (MassCancelRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelRejectReason(char wire) {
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
    public static MassCancelRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
