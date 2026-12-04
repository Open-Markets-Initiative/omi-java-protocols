package omi.euronext.optiq.marketdatagateway.sbe.v5_29.enums;

import java.util.Optional;

/**
 * technicalNotificationType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TechnicalNotificationType {

    /**
     * Instrument_Book_Retransmission_End
     */
    INSTRUMENT_BOOK_RETRANSMISSION_END((short) 1, "Instrument_Book_Retransmission_End"),

    /**
     * Trade_Retransmission_Start
     */
    TRADE_RETRANSMISSION_START((short) 10, "Trade_Retransmission_Start"),

    /**
     * Trade_Retransmission_End
     */
    TRADE_RETRANSMISSION_END((short) 11, "Trade_Retransmission_End");

    private final short wire;

    private final String description;

    TechnicalNotificationType(short wire, String description) {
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
    public static Optional<TechnicalNotificationType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(INSTRUMENT_BOOK_RETRANSMISSION_END);
            case 10 -> Optional.of(TRADE_RETRANSMISSION_START);
            case 11 -> Optional.of(TRADE_RETRANSMISSION_END);
            default -> Optional.empty();
        };
    }
}
