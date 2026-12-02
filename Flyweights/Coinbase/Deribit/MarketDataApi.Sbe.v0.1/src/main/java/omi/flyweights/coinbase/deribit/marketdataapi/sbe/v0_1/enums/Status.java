package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.enums;

/**
 * status
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * OPEN
     */
    OPEN((byte) 0),

    /**
     * INACTIVE
     */
    INACTIVE((byte) 1),

    /**
     * SETTLEMENT
     */
    SETTLEMENT((byte) 2),

    /**
     * DELIVERED
     */
    DELIVERED((byte) 3),

    /**
     * LOCKED
     */
    LOCKED((byte) 4),

    /**
     * HALTED
     */
    HALTED((byte) 5);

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
