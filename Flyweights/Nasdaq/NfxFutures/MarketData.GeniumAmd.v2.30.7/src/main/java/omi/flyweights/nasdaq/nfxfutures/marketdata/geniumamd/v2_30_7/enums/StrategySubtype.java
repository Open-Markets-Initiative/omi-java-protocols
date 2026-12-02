package omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.enums;

/**
 * Strategy subtype. Values: 0 = Not applicable 1 = Covered Option The document states the data type as Byte, which it does not declare. Numeric is what is written here, the two being the same at one byte.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrategySubtype {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Covered Option
     */
    COVERED_OPTION((short) 1);

    private static final StrategySubtype[] BY_WIRE = new StrategySubtype[256];

    static {
        for (StrategySubtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StrategySubtype(short wire) {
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
    public static StrategySubtype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
