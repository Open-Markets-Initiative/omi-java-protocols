package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.enums;

/**
 * Selects the header, report data or trailer record
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Header of report on market statistics
     */
    HEADER('H'),

    /**
     * Report on market statistics
     */
    REPORT_DATA('R'),

    /**
     * Data for depository securities begins
     */
    DATA('D'),

    /**
     * Trailer record
     */
    TRAILER('T');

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
