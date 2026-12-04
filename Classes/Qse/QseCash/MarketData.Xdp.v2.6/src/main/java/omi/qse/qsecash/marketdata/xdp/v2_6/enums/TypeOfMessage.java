package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * General contents of the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfMessage {

    /**
     * Market Information Contents
     */
    MARKET_INFORMATION_CONTENTS('B', "Market Information Contents"),

    /**
     * Technical Information
     */
    TECHNICAL_INFORMATION('T', "Technical Information"),

    /**
     * Market And Technical Information
     */
    MARKET_AND_TECHNICAL_INFORMATION('R', "Market And Technical Information");

    private final char wire;

    private final String description;

    TypeOfMessage(char wire, String description) {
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
    public static Optional<TypeOfMessage> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(MARKET_INFORMATION_CONTENTS);
            case 'T' -> Optional.of(TECHNICAL_INFORMATION);
            case 'R' -> Optional.of(MARKET_AND_TECHNICAL_INFORMATION);
            default -> Optional.empty();
        };
    }
}
