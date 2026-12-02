package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.enums;

/**
 * Reflects the current eligibility for auto execution of the options security in the options market. The allowable values are:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenState {

    /**
     * Open for auto execution
     */
    OPEN('Y'),

    /**
     * Closed for auto execution
     */
    CLOSED('N');

    private static final OpenState[] BY_WIRE = new OpenState[256];

    static {
        for (OpenState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenState(char wire) {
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
    public static OpenState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
