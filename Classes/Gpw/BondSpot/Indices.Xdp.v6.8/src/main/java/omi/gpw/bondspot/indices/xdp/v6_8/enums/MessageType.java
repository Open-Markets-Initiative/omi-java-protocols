package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The real time index message handles the real-time characteristics of an index
     */
    REAL_TIME_INDEX_MESSAGE(546, "The real time index message handles the real-time characteristics of an index"),

    /**
     * The index summary message provides a summary of the data calculated in a stock index for a given day
     */
    INDEX_SUMMARY_MESSAGE(547, "The index summary message provides a summary of the data calculated in a stock index for a given day"),

    /**
     * Index portfolio
     */
    INDEX_PORTFOLIO_MESSAGE(548, "Index portfolio");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 546 -> Optional.of(REAL_TIME_INDEX_MESSAGE);
            case 547 -> Optional.of(INDEX_SUMMARY_MESSAGE);
            case 548 -> Optional.of(INDEX_PORTFOLIO_MESSAGE);
            default -> Optional.empty();
        };
    }
}
