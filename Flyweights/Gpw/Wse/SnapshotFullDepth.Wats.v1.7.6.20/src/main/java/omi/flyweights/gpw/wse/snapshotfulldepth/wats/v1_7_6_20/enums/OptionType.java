package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Identifier of option type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptionType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 1),

    /**
     * Call option
     */
    CALL((short) 2),

    /**
     * Put option
     */
    PUT((short) 3);

    private static final OptionType[] BY_WIRE = new OptionType[256];

    static {
        for (OptionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OptionType(short wire) {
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
    public static OptionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
