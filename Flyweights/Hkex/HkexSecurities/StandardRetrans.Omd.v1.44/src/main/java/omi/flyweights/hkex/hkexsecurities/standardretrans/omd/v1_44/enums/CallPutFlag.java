package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_44.enums;

/**
 * Indicator of whether the warrant or structured product is a call or put option.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CallPutFlag {

    /**
     * Call Or Bull
     */
    CALL_OR_BULL('C'),

    /**
     * Put Or Bear Range
     */
    PUT_OR_BEAR_RANGE('P'),

    /**
     * Others
     */
    OTHERS('O');

    private static final CallPutFlag[] BY_WIRE = new CallPutFlag[256];

    static {
        for (CallPutFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CallPutFlag(char wire) {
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
    public static CallPutFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
