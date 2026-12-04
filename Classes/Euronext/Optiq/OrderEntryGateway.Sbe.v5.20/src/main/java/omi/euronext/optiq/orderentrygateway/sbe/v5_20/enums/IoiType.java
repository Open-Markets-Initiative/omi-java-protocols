package omi.euronext.optiq.orderentrygateway.sbe.v5_20.enums;

import java.util.Optional;

/**
 * iOIType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiType {

    /**
     * Ack
     */
    ACK((short) 1, "Ack"),

    /**
     * Reject
     */
    REJECT((short) 2, "Reject"),

    /**
     * New_IOI_Notification
     */
    NEW_IOI_NOTIFICATION((short) 3, "New_IOI_Notification"),

    /**
     * IOI_Reply_Notification
     */
    IOI_REPLY_NOTIFICATION((short) 4, "IOI_Reply_Notification"),

    /**
     * IOI_Cancellation_Notification
     */
    IOI_CANCELLATION_NOTIFICATION((short) 5, "IOI_Cancellation_Notification"),

    /**
     * IOI_Replacement_Notification
     */
    IOI_REPLACEMENT_NOTIFICATION((short) 6, "IOI_Replacement_Notification");

    private final short wire;

    private final String description;

    IoiType(short wire, String description) {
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
    public static Optional<IoiType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ACK);
            case 2 -> Optional.of(REJECT);
            case 3 -> Optional.of(NEW_IOI_NOTIFICATION);
            case 4 -> Optional.of(IOI_REPLY_NOTIFICATION);
            case 5 -> Optional.of(IOI_CANCELLATION_NOTIFICATION);
            case 6 -> Optional.of(IOI_REPLACEMENT_NOTIFICATION);
            default -> Optional.empty();
        };
    }
}
