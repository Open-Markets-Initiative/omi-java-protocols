package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums;

/**
 * Code to represent the type of instrument attributes.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrAttribType {

    /**
     * Trade type eligibility details for security.
     */
    TRADE_TYPE_ELIGIBILITY((short) 24),

    /**
     * Eligibility for GTD/GTC.
     */
    GTD_GTC_ELIGIBILITY((short) 34),

    /**
     * Instrument that is tradable but has no effect on the positions, exchange turnover etc.
     */
    TEST_INSTRUMENT((short) 35);

    private static final InstrAttribType[] BY_WIRE = new InstrAttribType[256];

    static {
        for (InstrAttribType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrAttribType(short wire) {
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
    public static InstrAttribType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
