package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * 0: N/A(Common Stock) 1: Old Preferred Stock 2: New Preferred Stock 9: Other types of Stocks.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OtherStockTypeCode {

    /**
     * N/A(Common Stock)
     */
    COMMON_STOCK('0'),

    /**
     * Old Preferred Stock
     */
    OLD_PREFERRED_STOCK('1'),

    /**
     * New Preferred Stock
     */
    NEW_PREFERRED_STOCK('2'),

    /**
     * Other Types Of Stocks
     */
    OTHER_TYPES_OF_STOCKS('9');

    private static final OtherStockTypeCode[] BY_WIRE = new OtherStockTypeCode[256];

    static {
        for (OtherStockTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OtherStockTypeCode(char wire) {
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
    public static OtherStockTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
