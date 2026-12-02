package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums;

/**
 * Whether the Reference Instrument carries a symbol or an instrument id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReferenceInstrumentIdentifier {

    /**
     * Symbol
     */
    SYMBOL((short) 0),

    /**
     * Instrument Id
     */
    INSTRUMENT_ID((short) 1);

    private static final ReferenceInstrumentIdentifier[] BY_WIRE = new ReferenceInstrumentIdentifier[256];

    static {
        for (ReferenceInstrumentIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReferenceInstrumentIdentifier(short wire) {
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
    public static ReferenceInstrumentIdentifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
