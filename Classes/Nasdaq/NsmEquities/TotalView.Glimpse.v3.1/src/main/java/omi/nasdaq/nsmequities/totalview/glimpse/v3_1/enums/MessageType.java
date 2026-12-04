package omi.nasdaq.nsmequities.totalview.glimpse.v3_1.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message is sent every second for which at least one NASDAQ GLIMPSE 3.1 / NASDAQ TotalView-ITCH 3.1 message is being generated.
     */
    SECONDS_MESSAGE('T', "This message is sent every second for which at least one NASDAQ GLIMPSE 3.1 / NASDAQ TotalView-ITCH 3.1 message is being generated."),

    /**
     * This message is sent every millisecond for which at least one NASDAQ GLIMPSE 3.1 / NASDAQ TotalView-ITCH 3.1 message is being generated.
     */
    MILLISECONDS_MESSAGE('M', "This message is sent every millisecond for which at least one NASDAQ GLIMPSE 3.1 / NASDAQ TotalView-ITCH 3.1 message is being generated."),

    /**
     * NASDAQ GLIMPSE product is designed to support the same system event messages as the NASDAQ TotalView-ITCH feed. On GLIMPSE, NASDAQ will send out system event messages for those events that occurred up to the time of the GLIMPSE snapshot request.
     */
    SYSTEM_EVENT_MESSAGE('S', "NASDAQ GLIMPSE product is designed to support the same system event messages as the NASDAQ TotalView-ITCH feed. On GLIMPSE, NASDAQ will send out system event messages for those events that occurred up to the time of the GLIMPSE snapshot request."),

    /**
     * Add Order - No MPID Attribution Message. This message will be generated for unattributed orders accepted by the NASDAQ system.
     */
    ADD_ORDER_MESSAGE('A', "Add Order - No MPID Attribution Message. This message will be generated for unattributed orders accepted by the NASDAQ system."),

    /**
     * Add Order - MPID Attribution Message. This message will be generated for attributed orders and quotations accepted by the NASDAQ system.
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F', "Add Order - MPID Attribution Message. This message will be generated for attributed orders and quotations accepted by the NASDAQ system."),

    /**
     * At the start of each GLIMPSE transmission, NASDAQ will disseminate stock directory messages for all symbols in NASDAQ execution system for the current trading day.
     */
    STOCK_DIRECTORY_MESSAGE('R', "At the start of each GLIMPSE transmission, NASDAQ will disseminate stock directory messages for all symbols in NASDAQ execution system for the current trading day."),

    /**
     * NASDAQ uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H', "NASDAQ uses this administrative message to indicate the current trading status of a security to the trading community."),

    /**
     * The Snapshot message reflects the NASDAQ TotalView-ITCH 3.1 sequence number at the time that the GLIMPSE 3.1 spin was requested.
     */
    END_OF_SNAPSHOT_MESSAGE('G', "The Snapshot message reflects the NASDAQ TotalView-ITCH 3.1 sequence number at the time that the GLIMPSE 3.1 spin was requested.");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(SECONDS_MESSAGE);
            case 'M' -> Optional.of(MILLISECONDS_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'A' -> Optional.of(ADD_ORDER_MESSAGE);
            case 'F' -> Optional.of(ADD_ORDER_MPID_ATTRIBUTION_MESSAGE);
            case 'R' -> Optional.of(STOCK_DIRECTORY_MESSAGE);
            case 'H' -> Optional.of(STOCK_TRADING_ACTION_MESSAGE);
            case 'G' -> Optional.of(END_OF_SNAPSHOT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
