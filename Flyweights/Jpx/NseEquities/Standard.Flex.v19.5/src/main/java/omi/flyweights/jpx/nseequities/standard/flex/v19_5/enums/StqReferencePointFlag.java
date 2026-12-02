package omi.flyweights.jpx.nseequities.standard.flex.v19_5.enums;

/**
 * Indicates the reference execution for Sequential Trade Quote.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StqReferencePointFlag {

    /**
     * When the reference execution of Sequential Trade Quote is set by this trade.
     */
    REFERENCE_EXECUTION_SET_BY_THIS_TRADE('1'),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final StqReferencePointFlag[] BY_WIRE = new StqReferencePointFlag[256];

    static {
        for (StqReferencePointFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StqReferencePointFlag(char wire) {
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
    public static StqReferencePointFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
