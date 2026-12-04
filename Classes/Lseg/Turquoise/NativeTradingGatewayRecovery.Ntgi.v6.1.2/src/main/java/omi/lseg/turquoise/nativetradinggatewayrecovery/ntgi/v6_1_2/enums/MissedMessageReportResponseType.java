package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Whether all requested messages have been sent.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MissedMessageReportResponseType {

    /**
     * Download Complete
     */
    DOWNLOAD_COMPLETE((byte) 0, "Download Complete"),

    /**
     * Message Limit Reached
     */
    MESSAGE_LIMIT_REACHED((byte) 1, "Message Limit Reached"),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE((byte) 2, "Service Unavailable");

    private final byte wire;

    private final String description;

    MissedMessageReportResponseType(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<MissedMessageReportResponseType> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(DOWNLOAD_COMPLETE);
            case 1 -> Optional.of(MESSAGE_LIMIT_REACHED);
            case 2 -> Optional.of(SERVICE_UNAVAILABLE);
            default -> Optional.empty();
        };
    }
}
