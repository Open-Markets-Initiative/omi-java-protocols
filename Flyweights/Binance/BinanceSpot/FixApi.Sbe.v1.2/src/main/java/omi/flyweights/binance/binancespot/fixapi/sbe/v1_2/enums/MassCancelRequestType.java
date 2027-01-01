package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * MassCancelRequestType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelRequestType {

    /**
     * CancelSymbolOrders
     */
    CANCEL_SYMBOL_ORDERS('1'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

    private static final MassCancelRequestType[] BY_WIRE = new MassCancelRequestType[256];

    static {
        for (MassCancelRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelRequestType(char wire) {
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
    public static MassCancelRequestType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
