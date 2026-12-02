package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * appointmentStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AppointmentStatus {

    /**
     * NotAppointed
     */
    NOT_APPOINTED((byte) 0),

    /**
     * Appointed
     */
    APPOINTED((byte) 1);

    private static final AppointmentStatus[] BY_WIRE = new AppointmentStatus[256];

    static {
        for (AppointmentStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AppointmentStatus(byte wire) {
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
    public static AppointmentStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
