package omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.enums;

/**
 * New Issue Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NewIssueIndicator {

    /**
     * Not An Ipo
     */
    NOT_AN_IPO('0'),

    /**
     * Initial Public Offering Ipo
     */
    INITIAL_PUBLIC_OFFERING_IPO('1'),

    /**
     * Reserved
     */
    RESERVED('2');

    private static final NewIssueIndicator[] BY_WIRE = new NewIssueIndicator[256];

    static {
        for (NewIssueIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NewIssueIndicator(char wire) {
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
    public static NewIssueIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
