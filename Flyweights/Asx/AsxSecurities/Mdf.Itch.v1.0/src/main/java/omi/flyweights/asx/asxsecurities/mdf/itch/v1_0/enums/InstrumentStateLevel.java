package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Instrument state level
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentStateLevel {

    /**
     * Market
     */
    MARKET((short) 1),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE((short) 2),

    /**
     * Instrument series
     */
    INSTRUMENT_SERIES((short) 4),

    /**
     * Underlying
     */
    UNDERLYING((short) 5);

    private static final InstrumentStateLevel[] BY_WIRE = new InstrumentStateLevel[256];

    static {
        for (InstrumentStateLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentStateLevel(short wire) {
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
    public static InstrumentStateLevel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
