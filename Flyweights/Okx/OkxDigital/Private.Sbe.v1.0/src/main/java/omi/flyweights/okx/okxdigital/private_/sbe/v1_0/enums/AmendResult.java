package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * amendResult
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AmendResult {

    /**
     * FAILED
     */
    FAILED((byte) -1),

    /**
     * SUCCESS
     */
    SUCCESS((byte) 0),

    /**
     * AUTO_CANCELED
     */
    AUTO_CANCELED((byte) 1),

    /**
     * AUTO_AMENDED
     */
    AUTO_AMENDED((byte) 2),

    /**
     * amendResult
     */
    NO_VALUE((byte) -128);

    private static final AmendResult[] BY_WIRE = new AmendResult[256];

    static {
        for (AmendResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AmendResult(byte wire) {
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
    public static AmendResult get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
