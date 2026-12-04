package omi.finra.trace.spds.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Administrative message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AdministrativeMessageType {

    /**
     * Price summary disseminated for each security that traded during the normal trading hours
     */
    DAILY_TRADE_SUMMARY_MESSAGE('E', "Price summary disseminated for each security that traded during the normal trading hours"),

    /**
     * Price summary disseminated for each Mbs that traded during the normal trading hours
     */
    MBS_DAILY_TRADE_SUMMARY_MESSAGE('F', "Price summary disseminated for each Mbs that traded during the normal trading hours"),

    /**
     * Disseminated when a trading halt is instituted or removed for a security
     */
    TRADING_HALT_MESSAGE('H', "Disseminated when a trading halt is instituted or removed for a security"),

    /**
     * Free-form text message format to relay general administrative information
     */
    GENERAL_ADMINISTRATIVE_MESSAGE('A', "Free-form text message format to relay general administrative information");

    private final char wire;

    private final String description;

    AdministrativeMessageType(char wire, String description) {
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
    public static Optional<AdministrativeMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(DAILY_TRADE_SUMMARY_MESSAGE);
            case 'F' -> Optional.of(MBS_DAILY_TRADE_SUMMARY_MESSAGE);
            case 'H' -> Optional.of(TRADING_HALT_MESSAGE);
            case 'A' -> Optional.of(GENERAL_ADMINISTRATIVE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
