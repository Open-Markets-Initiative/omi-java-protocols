package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Instrument state: N = Normal. The instrument follows group state processing. F = Forbidden. Trading is forbidden for this instrument. Orders and quotes are rejected. R = Orders and quotes are processed in pre- opening if the group is in trading status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentState {

    /**
     * Normal The Instrument Follows Group State Processing
     */
    NORMAL('N', "Normal The Instrument Follows Group State Processing"),

    /**
     * Forbidden Trading Is Forbidden For This Instrument Orders And Quotes Are Rejected
     */
    FORBIDDEN('F', "Forbidden Trading Is Forbidden For This Instrument Orders And Quotes Are Rejected"),

    /**
     * Orders And Quotes Are Processed In Pre Opening If The Group Is In Trading Status
     */
    ORDERS_AND_QUOTES_ARE_PROCESSED_IN_PRE_OPENING_IF_THE_GROUP_IS_IN_TRADING_STATUS('R', "Orders And Quotes Are Processed In Pre Opening If The Group Is In Trading Status");

    private final char wire;

    private final String description;

    InstrumentState(char wire, String description) {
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
    public static Optional<InstrumentState> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NORMAL);
            case 'F' -> Optional.of(FORBIDDEN);
            case 'R' -> Optional.of(ORDERS_AND_QUOTES_ARE_PROCESSED_IN_PRE_OPENING_IF_THE_GROUP_IS_IN_TRADING_STATUS);
            default -> Optional.empty();
        };
    }
}
