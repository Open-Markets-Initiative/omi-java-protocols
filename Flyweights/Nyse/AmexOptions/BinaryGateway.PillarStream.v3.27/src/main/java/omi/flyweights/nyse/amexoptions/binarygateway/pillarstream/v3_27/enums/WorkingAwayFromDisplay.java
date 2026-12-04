package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Indicates whether working price differs from display price
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkingAwayFromDisplay {

    /**
     * Working price equals display price
     */
    EQUAL_TO_DISPLAY_PRICE((short) 0),

    /**
     * Working price differs from display price
     */
    AWAY_FROM_DISPLAY_PRICE((short) 1);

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
