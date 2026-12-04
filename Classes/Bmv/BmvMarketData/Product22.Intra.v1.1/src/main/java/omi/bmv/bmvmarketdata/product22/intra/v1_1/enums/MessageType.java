package omi.bmv.bmvmarketdata.product22.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
     */
    EVENTS_SYSTEM_MESSAGE((short) 83, "The system of events message is used to inform that an event has occurred, which needs to be of public domain."),

    /**
     * Dollar Buy/Sell
     */
    DOLLAR_BUY_SELL_MESSAGE((short) 114, "Dollar Buy/Sell"),

    /**
     * Short sales balances per instrument
     */
    SHORT_SALES_BALANCES_PER_INSTRUMENT_MESSAGE((short) 115, "Short sales balances per instrument"),

    /**
     * Capital Market Multiples
     */
    CAPITAL_MARKET_MULTIPLES_MESSAGE((short) 116, "Capital Market Multiples"),

    /**
     * Capitalization Rules
     */
    CAPITALIZATION_RULES_MESSAGE((short) 122, "Capitalization Rules");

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
            case 83 -> Optional.of(EVENTS_SYSTEM_MESSAGE);
            case 114 -> Optional.of(DOLLAR_BUY_SELL_MESSAGE);
            case 115 -> Optional.of(SHORT_SALES_BALANCES_PER_INSTRUMENT_MESSAGE);
            case 116 -> Optional.of(CAPITAL_MARKET_MULTIPLES_MESSAGE);
            case 122 -> Optional.of(CAPITALIZATION_RULES_MESSAGE);
            default -> Optional.empty();
        };
    }
}
