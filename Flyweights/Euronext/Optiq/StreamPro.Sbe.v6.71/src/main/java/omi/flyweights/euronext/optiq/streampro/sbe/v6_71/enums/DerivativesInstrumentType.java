package omi.flyweights.euronext.optiq.streampro.sbe.v6_71.enums;

/**
 * derivativesInstrumentType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DerivativesInstrumentType {

    /**
     * CallOption
     */
    CALL_OPTION((short) 0),

    /**
     * PutOption
     */
    PUT_OPTION((short) 1),

    /**
     * Strategy
     */
    STRATEGY((short) 2),

    /**
     * IndividualFuture
     */
    INDIVIDUAL_FUTURE((short) 3),

    /**
     * Underlying
     */
    UNDERLYING((short) 4),

    /**
     * N_A
     */
    NA((short) 9),

    /**
     * derivativesInstrumentType
     */
    NO_VALUE((short) 255);

    private static final DerivativesInstrumentType[] BY_WIRE = new DerivativesInstrumentType[256];

    static {
        for (DerivativesInstrumentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DerivativesInstrumentType(short wire) {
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
    public static DerivativesInstrumentType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
