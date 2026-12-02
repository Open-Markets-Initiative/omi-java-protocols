package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Will be present when trade at fixing is assigned fixing price
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecRestatementReason {

    /**
     * Will be present when trade at fixing is assigned fixing price
     */
    NO_VALUE((short) 255),

    /**
     * Market Exchange Option
     */
    MARKET_EXCHANGE_OPTION((short) 8),

    /**
     * Cancelled Not Best
     */
    CANCELLED_NOT_BEST((short) 9),

    /**
     * Cancel On Disconnect
     */
    CANCEL_ON_DISCONNECT((short) 100),

    /**
     * Self Match Prevention Oldest Order Cancelled
     */
    SELF_MATCH_PREVENTION_OLDEST_ORDER_CANCELLED((short) 103),

    /**
     * Cancel On Globex Credit Controls Violation
     */
    CANCEL_ON_GLOBEX_CREDIT_CONTROLS_VIOLATION((short) 104),

    /**
     * Cancel From Firmsoft
     */
    CANCEL_FROM_FIRMSOFT((short) 105),

    /**
     * Cancel From Risk Management API
     */
    CANCEL_FROM_RISK_MANAGEMENT_API((short) 106),

    /**
     * Self Match Prevention Newest Order Cancelled
     */
    SELF_MATCH_PREVENTION_NEWEST_ORDER_CANCELLED((short) 107),

    /**
     * Cancel due to min qty violation
     */
    CANCELDUETOVOLQUOTEDOPTIONORDERRESTEDQTYLESSTHANMINORDERSIZE((short) 108),

    /**
     * Cancel RFC Order
     */
    CANCEL_RFC_ORDER((short) 109),

    /**
     * Cancel Upon Contract Expiration
     */
    CANCEL_UPON_CONTRACT_EXPIRATION((short) 110),

    /**
     * System Cancel
     */
    SYSTEM_CANCEL((short) 111);

    private static final ExecRestatementReason[] BY_WIRE = new ExecRestatementReason[256];

    static {
        for (ExecRestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecRestatementReason(short wire) {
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
    public static ExecRestatementReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
