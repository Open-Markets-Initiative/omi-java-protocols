package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.enums;

/**
 * type
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Type {

    /**
     * PERP_FUTURE
     */
    PERP_FUTURE((byte) 0),

    /**
     * OPTION
     */
    OPTION((byte) 1),

    /**
     * SPOT
     */
    SPOT((byte) 2),

    /**
     * FUTURE_COMBO
     */
    FUTURE_COMBO((byte) 3),

    /**
     * OPTION_COMBO
     */
    OPTION_COMBO((byte) 4),

    /**
     * DATED_FUTURE
     */
    DATED_FUTURE((byte) 5);

    private static final Type[] BY_WIRE = new Type[256];

    static {
        for (Type value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Type(byte wire) {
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
    public static Type get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
