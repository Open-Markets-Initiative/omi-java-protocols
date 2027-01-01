package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * ExecType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New
     */
    NEW('0'),

    /**
     * Canceled
     */
    CANCELED('4'),

    /**
     * Replaced
     */
    REPLACED('5'),

    /**
     * Rejected
     */
    REJECTED('8'),

    /**
     * Trade
     */
    TRADE('F'),

    /**
     * Expired
     */
    EXPIRED('C'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

    private static final ExecType[] BY_WIRE = new ExecType[256];

    static {
        for (ExecType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExecType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
