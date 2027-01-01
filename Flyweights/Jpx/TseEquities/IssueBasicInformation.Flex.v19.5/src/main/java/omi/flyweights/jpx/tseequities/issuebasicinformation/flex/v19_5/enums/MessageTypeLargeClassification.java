package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Large Classification indicates Message Type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageTypeLargeClassification {

    /**
     * New, Backup or All-Day issue realtime information
     */
    ISSUE_REALTIME_MESSAGE('1'),

    /**
     * Statistics information
     */
    STATISTICS_MESSAGE('2'),

    /**
     * Index information
     */
    INDEX_MESSAGE('3'),

    /**
     * Regular or Special issue basic information
     */
    ISSUE_BASIC_MESSAGE('4'),

    /**
     * Communication, information and health check control
     */
    CONTROL_MESSAGE('9');

    private static final MessageTypeLargeClassification[] BY_WIRE = new MessageTypeLargeClassification[256];

    static {
        for (MessageTypeLargeClassification value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageTypeLargeClassification(char wire) {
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
    public static MessageTypeLargeClassification get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
