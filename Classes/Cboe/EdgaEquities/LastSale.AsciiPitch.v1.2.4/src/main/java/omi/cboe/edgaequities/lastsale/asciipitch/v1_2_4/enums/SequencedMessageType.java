package omi.cboe.edgaequities.lastsale.asciipitch.v1_2_4.enums;

import java.util.Optional;

/**
 * Sequenced Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Last Sale messages are sent when an order on the Cboe book is executed in whole or in part.
     */
    LAST_SALE_MESSAGE('L', "Last Sale messages are sent when an order on the Cboe book is executed in whole or in part."),

    /**
     * The extended version of the Last Sale message accommodates larger prices.
     */
    LAST_SALE_EXTENDED_MESSAGE('5', "The extended version of the Last Sale message accommodates larger prices."),

    /**
     * The Trade Break message is sent whenever an execution on Cboe is broken. Trade breaks are rare and only affect applications that rely upon Cboe execution-based data.
     */
    TRADE_BREAK_MESSAGE('B', "The Trade Break message is sent whenever an execution on Cboe is broken. Trade breaks are rare and only affect applications that rely upon Cboe execution-based data.");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LAST_SALE_MESSAGE);
            case '5' -> Optional.of(LAST_SALE_EXTENDED_MESSAGE);
            case 'B' -> Optional.of(TRADE_BREAK_MESSAGE);
            default -> Optional.empty();
        };
    }
}
