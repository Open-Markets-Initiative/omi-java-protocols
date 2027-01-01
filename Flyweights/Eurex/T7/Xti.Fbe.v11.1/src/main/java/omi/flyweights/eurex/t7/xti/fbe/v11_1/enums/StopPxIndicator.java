package omi.flyweights.eurex.t7.xti.fbe.v11_1.enums;

/**
 * Defines the StopPxIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StopPxIndicator {

    /**
     * Do not overwrite
     */
    DO_NOT_OVERWRITE((short) 0),

    /**
     * Overwrite
     */
    OVERWRITE((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final StopPxIndicator[] BY_WIRE = new StopPxIndicator[256];

    static {
        for (StopPxIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StopPxIndicator(short wire) {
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
    public static StopPxIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
