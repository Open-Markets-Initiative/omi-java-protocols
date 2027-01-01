package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * status
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * ACTIVE
     */
    ACTIVE((byte) 1),

    /**
     * FILLED
     */
    FILLED((byte) 2),

    /**
     * CANCELED
     */
    CANCELED((byte) 3),

    /**
     * QUEUED
     */
    QUEUED((byte) 4);

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Status(byte wire) {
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
    public static Status get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
