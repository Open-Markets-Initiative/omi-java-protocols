package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * MiscFeeType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MiscFeeType {

    /**
     * ExchangeFees
     */
    EXCHANGE_FEES((short) 4),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254);

    private static final MiscFeeType[] BY_WIRE = new MiscFeeType[256];

    static {
        for (MiscFeeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MiscFeeType(short wire) {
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
    public static MiscFeeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
