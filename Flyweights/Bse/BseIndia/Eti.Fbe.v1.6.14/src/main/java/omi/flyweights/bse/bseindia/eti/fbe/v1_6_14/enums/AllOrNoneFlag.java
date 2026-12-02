package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the AllOrNoneFlag values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllOrNoneFlag {

    /**
     * Full Execution Only
     */
    USE_ALL_OR_NONE('Y'),

    /**
     * Full or Partial Execution
     */
    USE_ALL_OR_NONE_NOT('N');

    private static final AllOrNoneFlag[] BY_WIRE = new AllOrNoneFlag[256];

    static {
        for (AllOrNoneFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllOrNoneFlag(char wire) {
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
    public static AllOrNoneFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
