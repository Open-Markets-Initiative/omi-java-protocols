package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * MassCancelResponse
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelResponse {

    /**
     * CancelRequestRejected
     */
    CANCEL_REQUEST_REJECTED('0'),

    /**
     * CancelSymbolOrders
     */
    CANCEL_SYMBOL_ORDERS('1'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

    private static final MassCancelResponse[] BY_WIRE = new MassCancelResponse[256];

    static {
        for (MassCancelResponse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelResponse(char wire) {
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
    public static MassCancelResponse get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
