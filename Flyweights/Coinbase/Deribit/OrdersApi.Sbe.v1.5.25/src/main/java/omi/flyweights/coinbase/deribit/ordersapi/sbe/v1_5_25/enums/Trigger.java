package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * trigger
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Trigger {

    /**
     * QUANTITY
     */
    QUANTITY((byte) 0),

    /**
     * DELTA
     */
    DELTA((byte) 1),

    /**
     * VEGA
     */
    VEGA((byte) 2);

    private static final Trigger[] BY_WIRE = new Trigger[256];

    static {
        for (Trigger value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Trigger(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Trigger get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
