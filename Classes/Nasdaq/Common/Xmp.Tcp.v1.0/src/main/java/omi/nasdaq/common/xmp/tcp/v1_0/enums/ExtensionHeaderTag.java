package omi.nasdaq.common.xmp.tcp.v1_0.enums;

import java.util.Optional;

/**
 * Identifies the extension header entry
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExtensionHeaderTag {

    /**
     * Entry to be skipped: any data is ignored
     */
    NONE((short) 0, "Entry to be skipped: any data is ignored"),

    /**
     * Client transaction identification, echoed on the replies and messages it causes
     */
    CLIENT_TXN_ID((short) 1, "Client transaction identification, echoed on the replies and messages it causes"),

    /**
     * Service time in the exchange for a transaction, in milliseconds
     */
    SERVICE_TIME((short) 2, "Service time in the exchange for a transaction, in milliseconds"),

    /**
     * Keep alive on or off, or with no data an ordinary keep alive
     */
    KEEP_ALIVE((short) 3, "Keep alive on or off, or with no data an ordinary keep alive"),

    /**
     * Microsecond timestamp, or with no data a request for one
     */
    TIMESTAMP((short) 4, "Microsecond timestamp, or with no data a request for one"),

    /**
     * Numeric id for key exchange
     */
    KEY_ID((short) 5, "Numeric id for key exchange"),

    /**
     * Milliseconds of messages buffered waiting to send to the client, worst case
     */
    QUEUE_ALERT((short) 6, "Milliseconds of messages buffered waiting to send to the client, worst case"),

    /**
     * Compression algorithm to use
     */
    COMPRESSION_ALGORITHM((short) 7, "Compression algorithm to use"),

    /**
     * Encryption algorithm to use, in a key exchange request
     */
    ENCRYPTION_ALGORITHM((short) 8, "Encryption algorithm to use, in a key exchange request"),

    /**
     * Session state
     */
    SESSION_STATE((short) 9, "Session state"),

    /**
     * Protocol version
     */
    PROTOCOL_VERSION((short) 10, "Protocol version");

    private final short wire;

    private final String description;

    ExtensionHeaderTag(short wire, String description) {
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
    public static Optional<ExtensionHeaderTag> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 1 -> Optional.of(CLIENT_TXN_ID);
            case 2 -> Optional.of(SERVICE_TIME);
            case 3 -> Optional.of(KEEP_ALIVE);
            case 4 -> Optional.of(TIMESTAMP);
            case 5 -> Optional.of(KEY_ID);
            case 6 -> Optional.of(QUEUE_ALERT);
            case 7 -> Optional.of(COMPRESSION_ALGORITHM);
            case 8 -> Optional.of(ENCRYPTION_ALGORITHM);
            case 9 -> Optional.of(SESSION_STATE);
            case 10 -> Optional.of(PROTOCOL_VERSION);
            default -> Optional.empty();
        };
    }
}
