package omi.flyweights.cboe.edgxequities.summarydepth.csdp.v1_0_10.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Clear Quote message instructs feed recipients to clear all quotes and ADAP information for the specified symbol. This message does not affect the executed volume of the symbol.
     */
    CLEAR_QUOTE_MESSAGE((short) 162),

    /**
     * The Cboe Market Status message is disseminated to reflect a change in the status of the market.
     */
    CBOE_MARKET_STATUS_MESSAGE((short) 166),

    /**
     * Each ADAP message delivers one or more updates for a Symbol's ADAP book.
     */
    ADAP_MESSAGE((short) 167),

    /**
     * The Retail Price Improvement (RPI) message is a retail liquidity indicator that includes symbol and side, but not price and size.
     */
    RPI_MESSAGE((short) 168),

    /**
     * Trade messages are sent when an order is executed in whole or in part on the Cboe exchange.
     */
    TRADE_MESSAGE((short) 169),

    /**
     * The Trade Break message is sent whenever an execution on the Cboe exchange is broken.
     */
    TRADE_BREAK_MESSAGE((short) 170),

    /**
     * The Trading Status message is used to indicate the current trading status of a security on the Cboe exchange.
     */
    TRADING_STATUS_MESSAGE((short) 171);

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
