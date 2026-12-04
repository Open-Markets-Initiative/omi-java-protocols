package omi.flyweights.okx.okxdigital.trade.sbe.v1_0.enums;

/**
 * rpiTakerAccess
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RpiTakerAccess {

    /**
     * FALSE
     */
    FALSE((byte) 0),

    /**
     * TRUE
     */
    TRUE((byte) 1),

    /**
     * rpiTakerAccess
     */
    NO_VALUE((byte) -128);

    private static final RpiTakerAccess[] BY_WIRE = new RpiTakerAccess[256];

    static {
        for (RpiTakerAccess value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RpiTakerAccess(byte wire) {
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
    public static RpiTakerAccess get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
