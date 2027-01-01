package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums;

/**
 * The actual status of the instrument at start of the day
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentStatusCode {

    /**
     * Active
     */
    ACTIVE((short) 1),

    /**
     * Suspended
     */
    SUSPENDED((short) 2),

    /**
     * Delisted
     */
    DELISTED((short) 4);

    private static final InstrumentStatusCode[] BY_WIRE = new InstrumentStatusCode[256];

    static {
        for (InstrumentStatusCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentStatusCode(short wire) {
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
    public static InstrumentStatusCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
