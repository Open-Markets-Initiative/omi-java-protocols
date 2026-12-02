package omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * After a Spin Response Message, with status 'S', this message appears on all channels and indicates the beginning of a spin message cycle.
     */
    START_OF_SPIN_MESSAGE((short) 11),

    /**
     * This message appears on all channels and indicates the end of a spin message cycle. It will be followed by a Spin Response Message, with status 'E'.
     */
    END_OF_SPIN_MESSAGE((short) 12),

    /**
     * This message appears on all channels and is sent out at the start of each Overnight OTC IDQS trading session: Order Acceptance at 7:00 PM, Market Open at 8:00 PM, Market Close at 7:45 AM. The message can also be sent mid-day if a technical outage caused a temporary closure of the market.
     */
    TRADING_SESSION_MESSAGE((short) 20),

    /**
     * The Security Message appears on all channels and provides basic security attribute information for all OTC equity securities.
     */
    SECURITY_MESSAGE((short) 9),

    /**
     * This message appears on the DOB channel. Indicates a new order added to the book.
     */
    ORDER_ADD_MESSAGE((short) 21),

    /**
     * This message appears on the DOB channel. Indicates an existing order has been modified.
     */
    ORDER_UPDATE_MESSAGE((short) 22),

    /**
     * This message appears on the DOB channel. Indicates an existing order has been deleted from the book.
     */
    ORDER_DELETE_MESSAGE((short) 23),

    /**
     * This message appears on the DOB channel. An Order Executed message will be published when all or some of the displayed quantity of a previously published order executes at the published price.
     */
    ORDER_EXECUTION_MESSAGE((short) 24),

    /**
     * This message appears on the DOB channel. An Order Executed with Price message will be published when all or some of the displayed quantity of a previously published order executes at a price different than the published price.
     */
    ORDER_EXECUTION_WITH_PRICE_MESSAGE((short) 25),

    /**
     * This message appears on the DOB channel. A Trade message will be published when non-displayed quantity of a previously published reserve order executes or when an order executes that is less than Min Quote Size and does not currently have an active Order Add message.
     */
    TRADE_MESSAGE((short) 26),

    /**
     * This message appears on all channels. This message is not available in the Overnight TradingSession.
     */
    IMBALANCE_MESSAGE((short) 28),

    /**
     * In case of a catastrophic issue at the exchange, the system sends a System Recovery Event. The first event (type 'S') instructs clients to prepare and reset caches; clients must clean all cached state. A second event (type 'B') indicates recovery begins, after which the system performs a spin for all symbols and open orders.
     */
    SYSTEM_RECOVERY_EVENT_MESSAGE((short) 74);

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
