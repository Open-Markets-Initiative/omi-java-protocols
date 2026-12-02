package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums;

/**
 * Defines the MdControlType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdControlType {

    /**
     * Start Of Summary
     */
    START_OF_SUMMARY((short) 0),

    /**
     * End Of Summary
     */
    END_OF_SUMMARY((short) 1),

    /**
     * Start Of Settlement
     */
    START_OF_SETTLEMENT((short) 2),

    /**
     * End Of Settlement
     */
    END_OF_SETTLEMENT((short) 3);

    private static final MdControlType[] BY_WIRE = new MdControlType[256];

    static {
        for (MdControlType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdControlType(short wire) {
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
    public static MdControlType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
