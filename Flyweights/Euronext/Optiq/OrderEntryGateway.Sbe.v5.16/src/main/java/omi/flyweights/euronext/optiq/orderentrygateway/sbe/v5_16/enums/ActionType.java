package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums;

/**
 * actionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ActionType {

    /**
     * Declaration_Cancellation_Request
     */
    DECLARATION_CANCELLATION_REQUEST((short) 1),

    /**
     * Declaration_Refusal
     */
    DECLARATION_REFUSAL((short) 2),

    /**
     * Trade_Cancellation_Request
     */
    TRADE_CANCELLATION_REQUEST((short) 3);

    private static final ActionType[] BY_WIRE = new ActionType[256];

    static {
        for (ActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ActionType(short wire) {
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
    public static ActionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
