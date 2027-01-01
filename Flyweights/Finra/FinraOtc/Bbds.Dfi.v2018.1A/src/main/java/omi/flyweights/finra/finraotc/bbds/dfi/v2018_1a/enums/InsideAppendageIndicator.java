package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * The Inside Appendage Indicator field indicates how the Inside quote for the OTCBB issue is impacted by the current Market Participant update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InsideAppendageIndicator {

    /**
     * No change to Inside Quote
     */
    NO_CHANGE_TO_INSIDE_QUOTE('1'),

    /**
     * No Inside exists
     */
    NO_INSIDE_EXISTS('2'),

    /**
     * Inside Quote Appendage is attached
     */
    INSIDE_QUOTE_APPENDAGE_IS_ATTACHED('3');

    private static final InsideAppendageIndicator[] BY_WIRE = new InsideAppendageIndicator[256];

    static {
        for (InsideAppendageIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InsideAppendageIndicator(char wire) {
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
    public static InsideAppendageIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
