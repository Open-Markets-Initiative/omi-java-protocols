package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.enums;

/**
 * This field identifies why the volume at the price point was modified.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReasonCode {

    /**
     * New Orderadditional Interest Added
     */
    NEW_ORDERADDITIONAL_INTEREST_ADDED('O'),

    /**
     * Cancel
     */
    CANCEL('C'),

    /**
     * Execution
     */
    EXECUTION('E'),

    /**
     * Multiple Events
     */
    MULTIPLE_EVENTS('X');

    private static final ReasonCode[] BY_WIRE = new ReasonCode[256];

    static {
        for (ReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReasonCode(char wire) {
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
    public static ReasonCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
