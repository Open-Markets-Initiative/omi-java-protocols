package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the flag for identifying the distinction between Start and End.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StartEndFlag {

    /**
     * Control Message other than Health Check Control.
     */
    START('1'),

    /**
     * Control Message other than Health Check Control.
     */
    END('2'),

    /**
     * Control Message (Health Check Control).
     */
    NOT_APPLICABLE(' ');

    private static final StartEndFlag[] BY_WIRE = new StartEndFlag[256];

    static {
        for (StartEndFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StartEndFlag(char wire) {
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
    public static StartEndFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
