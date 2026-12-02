package omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_0_10.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Short Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One Options books.
     */
    SHORT_SYMBOL_SUMMARY_MESSAGE((short) 164),

    /**
     * The Long Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One Options books.
     */
    LONG_SYMBOL_SUMMARY_MESSAGE((short) 163),

    /**
     * The Best Quote Update message is used to update one side of the Cboe consolidated quote information for a symbol. Since the message only updates one side of the quote, the previous value for the other side of the quote remains in effect. This message does not affect the executed volume of the symbol.
     */
    BEST_QUOTE_UPDATE_MESSAGE((short) 165),

    /**
     * The Cboe Market Status message is disseminated to reflect a change in the status of a market. All markets should be assumed to be Normal unless otherwise indicated by a Cboe Market Status message.
     */
    CBOE_MARKET_STATUS_MESSAGE((short) 166),

    /**
     * Trade messages are sent when an order is executed in whole or in part on a Cboe exchange.
     */
    TRADE_MESSAGE((short) 169),

    /**
     * The Trade Break message is sent whenever an execution on a Cboe exchange is broken. Trade breaks are rare and only affect applications that rely upon Cboe execution based data.
     */
    TRADE_BREAK_MESSAGE((short) 170),

    /**
     * The Trading Status message is used to indicate the current trading status of an options contract on a Cboe exchange.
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
