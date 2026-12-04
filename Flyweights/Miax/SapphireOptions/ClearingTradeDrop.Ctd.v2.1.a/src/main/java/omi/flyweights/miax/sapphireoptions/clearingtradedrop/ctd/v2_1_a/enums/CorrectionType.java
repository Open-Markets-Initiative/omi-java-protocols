package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Gives more information to the user when this is a correction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrectionType {

    /**
     * Not Applicable (Used when message is generated due to a transaction other than Trade corrections)
     */
    NOT_APPLICABLE('1'),

    /**
     * Price Andor Size Change
     */
    PRICE_ANDOR_SIZE_CHANGE('2'),

    /**
     * This side Clearing change (Could affect size for Trade splits)
     */
    THIS_SIDE_CLEARING_CHANGE('3'),

    /**
     * Contra Side Clearing Change
     */
    CONTRA_SIDE_CLEARING_CHANGE('4'),

    /**
     * Both Side Clearing Change
     */
    BOTH_SIDE_CLEARING_CHANGE('5');

    private static final CorrectionType[] BY_WIRE = new CorrectionType[256];

    static {
        for (CorrectionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CorrectionType(char wire) {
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
    public static CorrectionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
