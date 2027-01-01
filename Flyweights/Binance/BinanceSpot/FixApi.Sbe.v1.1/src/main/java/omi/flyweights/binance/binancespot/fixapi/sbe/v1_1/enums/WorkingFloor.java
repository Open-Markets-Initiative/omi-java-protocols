package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * WorkingFloor
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkingFloor {

    /**
     * Exchange
     */
    EXCHANGE((short) 1),

    /**
     * Broker
     */
    BROKER((short) 2),

    /**
     * Sor
     */
    SOR((short) 3),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254),

    /**
     * WorkingFloor
     */
    NO_VALUE((short) 255);

    private static final WorkingFloor[] BY_WIRE = new WorkingFloor[256];

    static {
        for (WorkingFloor value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    WorkingFloor(short wire) {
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
    public static WorkingFloor get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
