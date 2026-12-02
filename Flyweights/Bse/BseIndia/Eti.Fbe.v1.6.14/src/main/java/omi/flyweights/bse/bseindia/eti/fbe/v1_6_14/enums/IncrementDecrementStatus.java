package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the IncrementDecrementStatus values.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum IncrementDecrementStatus {

    /**
     * Increment
     */
    INCREMENT((byte) 1),

    /**
     * No Change
     */
    NO_CHANGE((byte) 0),

    /**
     * Decrement
     */
    DECREMENT((byte) -1),

    /**
     * No Value
     */
    NO_VALUE((byte) -128);

    private static final IncrementDecrementStatus[] BY_WIRE = new IncrementDecrementStatus[256];

    static {
        for (IncrementDecrementStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    IncrementDecrementStatus(byte wire) {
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
    public static IncrementDecrementStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
