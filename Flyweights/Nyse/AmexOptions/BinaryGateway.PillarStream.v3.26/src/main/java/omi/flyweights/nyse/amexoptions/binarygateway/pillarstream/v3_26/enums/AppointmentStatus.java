package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Indicates whether the market maker is appointed for the underlying symbol
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AppointmentStatus {

    /**
     * Not appointed for the underlying symbol
     */
    NOT_APPOINTED((short) 0),

    /**
     * Appointed for the underlying symbol
     */
    APPOINTED((short) 1);

    private static final AppointmentStatus[] BY_WIRE = new AppointmentStatus[256];

    static {
        for (AppointmentStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AppointmentStatus(short wire) {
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
    public static AppointmentStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
