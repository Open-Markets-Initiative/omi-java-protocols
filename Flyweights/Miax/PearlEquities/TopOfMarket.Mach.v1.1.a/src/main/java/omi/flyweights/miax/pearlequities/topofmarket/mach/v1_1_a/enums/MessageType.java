package omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_a.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the “seconds” part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE((short) 49),

    /**
     * This is the message format that will be used to disseminate all security symbols traded on MIAX PEARL Equities for the current trading session. The Symbol ID sent in this message will be disseminated in Top of Market and Last Sale messages.
     */
    SYMBOL_UPDATE_MESSAGE((short) 1),

    /**
     * This is the message format that will be used to notify firms of the state changes of the system. This is a notification that applies to all symbols on the feed. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE((short) 83),

    /**
     * This is the message format that will be used to notify firms of changes to the trading status of a particular security.
     */
    SECURITY_TRADING_STATUS_NOTIFICATION_MESSAGE((short) 4),

    /**
     * This is the message format that will be used to publish MIAX PEARL Best Bid and Offer (MPBBO) of a security with MPBBO values that can fit in this compact format. In the compact format both bid and offer prices have 2 decimal places and are limited to a maximum value of $655.35. Bid and Offer sizes are limited to 65,535 shares.
     */
    COMPACT_TOP_OF_MARKET_BEST_BID_AND_OFFER_MESSAGE((short) 2),

    /**
     * This is the message format that will be used to publish MIAX PEARL Best Bid and Offer (MPBBO) of a security with MPBBO values that will not fit in the compact format.
     */
    WIDE_TOP_OF_MARKET_BEST_BID_AND_OFFER_MESSAGE((short) 3),

    /**
     * This is the message format that will be used to disseminate Trades that are resulting from executions on MIAX PEARL Equities during the current trading session. It includes a Trade ID that is unique to the trade across the exchange for the trading day. Trade corrections will also be disseminated using the same message format.
     */
    LAST_SALE_MESSAGE((short) 10),

    /**
     * This is the message format that will be used to disseminate canceled trades that are resulting from Trade cancellations on MIAX PEARL Equities during the current trading session.
     */
    TRADE_CANCEL_MESSAGE((short) 11);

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
