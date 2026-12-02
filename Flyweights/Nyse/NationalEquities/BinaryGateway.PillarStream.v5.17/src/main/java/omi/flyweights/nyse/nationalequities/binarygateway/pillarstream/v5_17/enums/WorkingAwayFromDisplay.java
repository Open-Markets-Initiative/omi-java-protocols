package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Indicates whether the working price differs from the display price.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkingAwayFromDisplay {

    /**
     * Working Price is equal to Display Price
     */
    SAME_AS_DISPLAY((short) 0),

    /**
     * Working Price is different from Display Price
     */
    DIFFERENT_FROM_DISPLAY((short) 1);

    private static final WorkingAwayFromDisplay[] BY_WIRE = new WorkingAwayFromDisplay[256];

    static {
        for (WorkingAwayFromDisplay value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    WorkingAwayFromDisplay(short wire) {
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
    public static WorkingAwayFromDisplay get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
