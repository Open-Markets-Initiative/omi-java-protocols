package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Trade message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeMessageType {

    /**
     * Used to transmit corporate bond, church bond and equity-linked note trade transaction information
     */
    TRADE_REPORT_MESSAGE('M', "Used to transmit corporate bond, church bond and equity-linked note trade transaction information"),

    /**
     * Used to notify subscribers that a trade report entered during the current business day, or up to the past 19 business days, has been cancelled
     */
    TRADE_CANCEL_MESSAGE('N', "Used to notify subscribers that a trade report entered during the current business day, or up to the past 19 business days, has been cancelled"),

    /**
     * Used to transmit trade correction data from a transaction that was entered either earlier in the day or within the past 19 business days
     */
    TRADE_CORRECTION_MESSAGE('O', "Used to transmit trade correction data from a transaction that was entered either earlier in the day or within the past 19 business days");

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
            case 'N' -> Optional.of(TRADE_CANCEL_MESSAGE);
            case 'O' -> Optional.of(TRADE_CORRECTION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
