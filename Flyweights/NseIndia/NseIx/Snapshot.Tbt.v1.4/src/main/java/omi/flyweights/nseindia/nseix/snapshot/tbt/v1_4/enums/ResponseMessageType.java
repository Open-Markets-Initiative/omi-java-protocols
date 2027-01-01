package omi.flyweights.nseindia.nseix.snapshot.tbt.v1_4.enums;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ResponseMessageType {

    /**
     * Sent by the Orderbook Snapshot Recovery Server to indicate whether the request was processed successfully; the Stream Header's sequence number is zero.
     */
    ORDER_BOOK_SNAPSHOT_RECOVERY_RESPONSE_MESSAGE('B');

    private static final ResponseMessageType[] BY_WIRE = new ResponseMessageType[256];

    static {
        for (ResponseMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ResponseMessageType(char wire) {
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
    public static ResponseMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
