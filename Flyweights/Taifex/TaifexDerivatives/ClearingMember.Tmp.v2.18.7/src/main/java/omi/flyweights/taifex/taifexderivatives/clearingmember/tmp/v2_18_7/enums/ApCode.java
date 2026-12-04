package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * Application system code, naming the line the session joins.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ApCode {

    /**
     * Fcm Order Transaction
     */
    FCM_ORDER_TRANSACTION((short) 4),

    /**
     * Fcm Condensed Version Order Transaction
     */
    FCM_CONDENSED_VERSION_ORDER_TRANSACTION((short) 6),

    /**
     * Tmpdc Session
     */
    TMPDC_SESSION((short) 7),

    /**
     * Clearing Member Order Transaction Report
     */
    CLEARING_MEMBER_ORDER_TRANSACTION_REPORT((short) 8);

    private static final ApCode[] BY_WIRE = new ApCode[256];

    static {
        for (ApCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ApCode(short wire) {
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
    public static ApCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
