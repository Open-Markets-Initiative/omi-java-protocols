package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Open/offset code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PositionEffect {

    /**
     * Open
     */
    OPEN('O', "Open"),

    /**
     * Close
     */
    CLOSE('C', "Close"),

    /**
     * Daytrade
     */
    DAYTRADE('D', "Daytrade"),

    /**
     * Open And Specified Position Offsets
     */
    OPEN_AND_SPECIFIED_POSITION_OFFSETS('A', "Open And Specified Position Offsets"),

    /**
     * Offset By Fcm
     */
    OFFSET_BY_FCM('7', "Offset By Fcm"),

    /**
     * Market Maker Quote
     */
    MARKET_MAKER_QUOTE('9', "Market Maker Quote");

    private final char wire;

    private final String description;

    PositionEffect(char wire, String description) {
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
    public static Optional<PositionEffect> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPEN);
            case 'C' -> Optional.of(CLOSE);
            case 'D' -> Optional.of(DAYTRADE);
            case 'A' -> Optional.of(OPEN_AND_SPECIFIED_POSITION_OFFSETS);
            case '7' -> Optional.of(OFFSET_BY_FCM);
            case '9' -> Optional.of(MARKET_MAKER_QUOTE);
            default -> Optional.empty();
        };
    }
}
