package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * appointmentType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AppointmentType {

    /**
     * RegisteredMarketMaker
     */
    REGISTERED_MARKET_MAKER((byte) 1),

    /**
     * DirectedMarketMaker
     */
    DIRECTED_MARKET_MAKER((byte) 2),

    /**
     * Specialist
     */
    SPECIALIST((byte) 3);

    private static final AppointmentType[] BY_WIRE = new AppointmentType[256];

    static {
        for (AppointmentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AppointmentType(byte wire) {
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
    public static AppointmentType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
