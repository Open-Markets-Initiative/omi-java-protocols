package omi.finra.trace.spds.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Trade message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeMessageType {

    /**
     * Used to transmit trade transaction information for Tba, Abs and certain Cmo transactions
     */
    TRADE_REPORT_MESSAGE('M', "Used to transmit trade transaction information for Tba, Abs and certain Cmo transactions"),

    /**
     * Used to transmit trade transaction information for Mbs transactions
     */
    MBS_TRADE_REPORT_MESSAGE('P', "Used to transmit trade transaction information for Mbs transactions"),

    /**
     * Notifies subscribers that a trade report entered during the past 20 business days has been cancelled
     */
    TRADE_CANCEL_MESSAGE('N', "Notifies subscribers that a trade report entered during the past 20 business days has been cancelled"),

    /**
     * Notifies subscribers that a trade report for an Mbs entered during the past 20 business days has been cancelled
     */
    MBS_TRADE_CANCEL_MESSAGE('Q', "Notifies subscribers that a trade report for an Mbs entered during the past 20 business days has been cancelled"),

    /**
     * Notifies subscribers that a trade report entered during the past 20 business days has been corrected
     */
    TRADE_CORRECTION_MESSAGE('O', "Notifies subscribers that a trade report entered during the past 20 business days has been corrected"),

    /**
     * Notifies subscribers that a trade report for an Mbs entered during the past 20 business days has been corrected
     */
    MBS_TRADE_CORRECTION_MESSAGE('R', "Notifies subscribers that a trade report for an Mbs entered during the past 20 business days has been corrected");

    private final char wire;

    private final String description;

    TradeMessageType(char wire, String description) {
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
    public static Optional<TradeMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(TRADE_REPORT_MESSAGE);
            case 'P' -> Optional.of(MBS_TRADE_REPORT_MESSAGE);
            case 'N' -> Optional.of(TRADE_CANCEL_MESSAGE);
            case 'Q' -> Optional.of(MBS_TRADE_CANCEL_MESSAGE);
            case 'O' -> Optional.of(TRADE_CORRECTION_MESSAGE);
            case 'R' -> Optional.of(MBS_TRADE_CORRECTION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
