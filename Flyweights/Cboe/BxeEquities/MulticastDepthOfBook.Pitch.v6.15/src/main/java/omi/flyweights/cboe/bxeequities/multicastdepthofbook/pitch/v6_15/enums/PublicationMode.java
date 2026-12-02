package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.enums;

/**
 * MMT Level 4
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PublicationMode {

    /**
     * Trade Report Has Been Delayed At The Request Of The Reporting Party
     */
    TRADE_REPORT_HAS_BEEN_DELAYED_AT_THE_REQUEST_OF_THE_REPORTING_PARTY('1'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-');

    private static final PublicationMode[] BY_WIRE = new PublicationMode[256];

    static {
        for (PublicationMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PublicationMode(char wire) {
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
    public static PublicationMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
