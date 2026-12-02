package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums;

/**
 * StrikePutOrCall
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrikePutOrCall {

    /**
     * Put
     */
    PUT((short) 0),

    /**
     * Call
     */
    CALL((short) 1);

    private static final StrikePutOrCall[] BY_WIRE = new StrikePutOrCall[256];

    static {
        for (StrikePutOrCall value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StrikePutOrCall(short wire) {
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
    public static StrikePutOrCall get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
