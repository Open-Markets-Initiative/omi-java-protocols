package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Defines the frequency of a MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 38 Field Offset Length Type Tag Ref Num Req'd Description reprice. If this tag is not sent then the order will not be repriced.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepriceFrequency {

    /**
     * SingleReprice
     */
    SINGLE_REPRICE((short) 0),

    /**
     * ContinuousReprice
     */
    CONTINUOUS_REPRICE((short) 1),

    /**
     * None
     */
    NONE((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * RepriceFrequency
     */
    NO_VALUE((short) 255);

    private static final RepriceFrequency[] BY_WIRE = new RepriceFrequency[256];

    static {
        for (RepriceFrequency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RepriceFrequency(short wire) {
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
    public static RepriceFrequency get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
