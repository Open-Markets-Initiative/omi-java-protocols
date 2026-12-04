package omi.flyweights.siac.cqs.output.cta.v2_10_hft.enums;

/**
 * For FINRA ADF, represents the FINRA BBO state of the FINRA ADF quote
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinraBboIndicator {

    /**
     * Used by Participants other than FINRA ADF
     */
    FINRA_BBO_INDICATOR_NOT_APPLICABLE(' '),

    /**
     * No Finra Bbo Change
     */
    NO_FINRA_BBO_CHANGE('A'),

    /**
     * No Finra Bbo Exists
     */
    NO_FINRA_BBO_EXISTS('B');

    private static final FinraBboIndicator[] BY_WIRE = new FinraBboIndicator[256];

    static {
        for (FinraBboIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinraBboIndicator(char wire) {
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
    public static FinraBboIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
