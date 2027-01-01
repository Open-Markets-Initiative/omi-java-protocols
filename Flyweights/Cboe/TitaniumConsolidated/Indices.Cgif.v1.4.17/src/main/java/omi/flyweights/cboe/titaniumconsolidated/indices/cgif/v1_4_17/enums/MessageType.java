package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums;

/**
 * FIX-compliant market data message type. May be shared across templates.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Shared by Contributor Value, Index Summary, Index Value, Index Value With Status and Index Value With Session messages. Body determined by Template ID.
     */
    MARKET_DATA_INCREMENTAL_REFRESH('X'),

    /**
     * Index Definition Message.
     */
    INDEX_DEFINITION('D'),

    /**
     * Heartbeat Message.
     */
    HEARTBEAT('0');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
