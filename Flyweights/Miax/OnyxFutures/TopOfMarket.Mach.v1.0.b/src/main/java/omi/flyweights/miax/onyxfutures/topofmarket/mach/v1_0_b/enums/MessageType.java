package omi.flyweights.miax.onyxfutures.topofmarket.mach.v1_0_b.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * used to disseminate all Simple Instruments traded on MIAX FuturesOnyx for the current trading session
     */
    SIMPLE_INSTRUMENT_DEFINITION_MESSAGE((short) 1),

    /**
     * Used to disseminate all Complex Instruments traded on MIAX Futures Onyx for the current trading session
     */
    COMPLEX_INSTRUMENT_DEFINITION_MESSAGE((short) 2),

    /**
     * System State Message
     */
    SYSTEM_STATE_MESSAGE((short) 3),

    /**
     * Used to notify firms of changes to the trading status of a particular Simple or Complex instrument
     */
    INSTRUMENT_TRADING_STATUS_NOTIFICATION_MESSAGE((short) 4),

    /**
     * used to publish MIAX Futures Onyx Best Bid and Offer (MBBO) of a Simple Instrument or Complex Instrument
     */
    BEST_BID_AND_OFFER_MESSAGE((short) 15),

    /**
     * used to disseminate trades that are resulting from executions on MIAX Futures Onyx during the current trading session
     */
    LAST_SALE_MESSAGE((short) 16),

    /**
     * used to publish cancellation of a Simple Instrument trade which was previously published via an Order Execution Message
     */
    TRADE_CANCEL_MESSAGE((short) 14);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
