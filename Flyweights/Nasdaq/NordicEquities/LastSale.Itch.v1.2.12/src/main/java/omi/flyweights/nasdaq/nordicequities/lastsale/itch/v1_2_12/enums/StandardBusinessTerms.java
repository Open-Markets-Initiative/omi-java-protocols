package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

/**
 * Whether the trade is on standard business terms
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StandardBusinessTerms {

    /**
     * Yes Standard Business Terms
     */
    YES_STANDARD_BUSINESS_TERMS('Y'),

    /**
     * No Non Standard Business Terms
     */
    NO_NON_STANDARD_BUSINESS_TERMS('N');

    private static final StandardBusinessTerms[] BY_WIRE = new StandardBusinessTerms[256];

    static {
        for (StandardBusinessTerms value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StandardBusinessTerms(char wire) {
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
    public static StandardBusinessTerms get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
