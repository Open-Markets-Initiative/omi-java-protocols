package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Type of Trade Report
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportType {

    /**
     * Submit
     */
    SUBMIT((short) 1, "Submit"),

    /**
     * Alleged
     */
    ALLEGED((short) 2, "Alleged"),

    /**
     * Accept
     */
    ACCEPT((short) 3, "Accept"),

    /**
     * Decline
     */
    DECLINE((short) 4, "Decline"),

    /**
     * Trade Report Cancel
     */
    TRADE_REPORT_CANCEL((short) 7, "Trade Report Cancel"),

    /**
     * Trade Break
     */
    TRADE_BREAK((short) 8, "Trade Break");

    private final short wire;

    private final String description;

    TradeReportType(short wire, String description) {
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
    public static Optional<TradeReportType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SUBMIT);
            case 2 -> Optional.of(ALLEGED);
            case 3 -> Optional.of(ACCEPT);
            case 4 -> Optional.of(DECLINE);
            case 7 -> Optional.of(TRADE_REPORT_CANCEL);
            case 8 -> Optional.of(TRADE_BREAK);
            default -> Optional.empty();
        };
    }
}
