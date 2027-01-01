package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * The Unsolicited Indicator field indicates if the Market Participant is entering an unsolicited quote in a given security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsolicitedIndicator {

    /**
     * Unsolicited Ask
     */
    UNSOLICITED_ASK('A'),

    /**
     * Unsolicited Bid
     */
    UNSOLICITED_BID('B'),

    /**
     * Unsolicited Bid And Ask
     */
    UNSOLICITED_BID_AND_ASK('U'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final UnsolicitedIndicator[] BY_WIRE = new UnsolicitedIndicator[256];

    static {
        for (UnsolicitedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsolicitedIndicator(char wire) {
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
    public static UnsolicitedIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
