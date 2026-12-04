package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Session-level default self-trade prevention setting
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SelfTradePrevention {

    /**
     * No self trade prevention
     */
    NO_SELF_TRADE_PREVENTION((short) 1),

    /**
     * Cancel newest order
     */
    CANCEL_NEWEST((short) 2),

    /**
     * Cancel oldest order
     */
    CANCEL_OLDEST((short) 3),

    /**
     * Cancel both orders
     */
    CANCEL_BOTH((short) 4);

    private static final SelfTradePrevention[] BY_WIRE = new SelfTradePrevention[256];

    static {
        for (SelfTradePrevention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SelfTradePrevention(short wire) {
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
    public static SelfTradePrevention get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
