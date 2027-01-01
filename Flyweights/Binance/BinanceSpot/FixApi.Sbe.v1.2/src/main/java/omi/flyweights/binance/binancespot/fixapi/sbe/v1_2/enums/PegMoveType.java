package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * PegMoveType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PegMoveType {

    /**
     * Fixed
     */
    FIXED((short) 1),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254),

    /**
     * PegMoveType
     */
    NO_VALUE((short) 255);

    private static final PegMoveType[] BY_WIRE = new PegMoveType[256];

    static {
        for (PegMoveType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PegMoveType(short wire) {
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
    public static PegMoveType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
