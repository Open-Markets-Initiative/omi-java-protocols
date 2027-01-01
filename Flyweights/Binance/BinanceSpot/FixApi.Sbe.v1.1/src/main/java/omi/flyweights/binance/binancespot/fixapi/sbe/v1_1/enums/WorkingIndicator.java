package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * WorkingIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkingIndicator {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * WorkingIndicator
     */
    NO_VALUE((short) 255);

    private static final WorkingIndicator[] BY_WIRE = new WorkingIndicator[256];

    static {
        for (WorkingIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    WorkingIndicator(short wire) {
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
    public static WorkingIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
