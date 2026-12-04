package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_65.enums;

/**
 * preMatchingType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PreMatchingType {

    /**
     * Not_prematched
     */
    NOTPREMATCHED((short) 1),

    /**
     * Prematched_for_the_next_fixing
     */
    PREMATCHEDFORTHENEXTFIXING((short) 2),

    /**
     * Prematched_for_the_second_next_fixing
     */
    PREMATCHEDFORTHESECONDNEXTFIXING((short) 3),

    /**
     * Prematched_for_the_third_next_fixing
     */
    PREMATCHEDFORTHETHIRDNEXTFIXING((short) 4),

    /**
     * Prematched_for_the_fourth_next_fixing
     */
    PREMATCHEDFORTHEFOURTHNEXTFIXING((short) 5),

    /**
     * Prematched_for_the_fifth_next_fixing
     */
    PREMATCHEDFORTHEFIFTHNEXTFIXING((short) 6),

    /**
     * preMatchingType
     */
    NO_VALUE((short) 255);

    private static final PreMatchingType[] BY_WIRE = new PreMatchingType[256];

    static {
        for (PreMatchingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PreMatchingType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PreMatchingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
