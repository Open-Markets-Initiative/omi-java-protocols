package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Clear Quote message instructs feed recipients to clear all quotes and Summary and/or ADAP information for the specified symbol on the specified market(s).
     */
    CLEAR_QUOTE_MESSAGE((short) 162, "The Clear Quote message instructs feed recipients to clear all quotes and Summary and/or ADAP information for the specified symbol on the specified market(s)."),

    /**
     * The Fractional Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One US Exchanges.
     */
    FRACTIONAL_SYMBOL_SUMMARY_MESSAGE((short) 231, "The Fractional Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One US Exchanges."),

    /**
     * The Best Quote Update message is used to update one side of the Cboe consolidated quote information for a symbol.
     */
    BEST_QUOTE_UPDATE_MESSAGE((short) 165, "The Best Quote Update message is used to update one side of the Cboe consolidated quote information for a symbol."),

    /**
     * The Cboe Market Status message is disseminated to reflect a change in the status of a market.
     */
    CBOE_MARKET_STATUS_MESSAGE((short) 166, "The Cboe Market Status message is disseminated to reflect a change in the status of a market."),

    /**
     * Each ADAP message delivers one or more updates for a Symbol's ADAP book. Each ADAP message contains one or more ADAP Block messages.
     */
    ADAP_MESSAGE((short) 167, "Each ADAP message delivers one or more updates for a Symbol's ADAP book. Each ADAP message contains one or more ADAP Block messages."),

    /**
     * The Retail Price Improvement (RPI) message is a retail liquidity indicator that includes symbol and side, but not price and size.
     */
    RPI_MESSAGE((short) 168, "The Retail Price Improvement (RPI) message is a retail liquidity indicator that includes symbol and side, but not price and size."),

    /**
     * Fractional Trade messages are sent when an order is executed in whole or in part on a Cboe exchange.
     */
    FRACTIONAL_TRADE_MESSAGE((short) 232, "Fractional Trade messages are sent when an order is executed in whole or in part on a Cboe exchange."),

    /**
     * The Fractional Trade Break message is sent whenever an execution on a Cboe exchange is broken.
     */
    FRACTIONAL_TRADE_BREAK_MESSAGE((short) 233, "The Fractional Trade Break message is sent whenever an execution on a Cboe exchange is broken."),

    /**
     * The Trading Status message is used to indicate the current trading status of a security on a Cboe exchange.
     */
    TRADING_STATUS_MESSAGE((short) 171, "The Trading Status message is used to indicate the current trading status of a security on a Cboe exchange."),

    /**
     * The Opening/Closing Price message is used to indicate the Opening or Closing price of a security on any of the Cboe markets and the primary listing market.
     */
    OPENING_CLOSING_PRICE_MESSAGE((short) 176, "The Opening/Closing Price message is used to indicate the Opening or Closing price of a security on any of the Cboe markets and the primary listing market."),

    /**
     * The Fractional End of Day Summary message is used to give a consolidated, high-level overview of a security for the day.
     */
    FRACTIONAL_END_OF_DAY_SUMMARY_MESSAGE((short) 234, "The Fractional End of Day Summary message is used to give a consolidated, high-level overview of a security for the day.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 162 -> Optional.of(CLEAR_QUOTE_MESSAGE);
            case 231 -> Optional.of(FRACTIONAL_SYMBOL_SUMMARY_MESSAGE);
            case 165 -> Optional.of(BEST_QUOTE_UPDATE_MESSAGE);
            case 166 -> Optional.of(CBOE_MARKET_STATUS_MESSAGE);
            case 167 -> Optional.of(ADAP_MESSAGE);
            case 168 -> Optional.of(RPI_MESSAGE);
            case 232 -> Optional.of(FRACTIONAL_TRADE_MESSAGE);
            case 233 -> Optional.of(FRACTIONAL_TRADE_BREAK_MESSAGE);
            case 171 -> Optional.of(TRADING_STATUS_MESSAGE);
            case 176 -> Optional.of(OPENING_CLOSING_PRICE_MESSAGE);
            case 234 -> Optional.of(FRACTIONAL_END_OF_DAY_SUMMARY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
