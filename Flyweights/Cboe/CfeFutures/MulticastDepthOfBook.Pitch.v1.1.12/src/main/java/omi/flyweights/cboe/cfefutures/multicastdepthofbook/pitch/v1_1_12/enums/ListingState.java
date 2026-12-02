package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_1_12.enums;

/**
 * A = Active , I = Inactive, T = Test
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListingState {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Inactive
     */
    INACTIVE('I'),

    /**
     * Test
     */
    TEST('T');

    private static final ListingState[] BY_WIRE = new ListingState[256];

    static {
        for (ListingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListingState(char wire) {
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
    public static ListingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
