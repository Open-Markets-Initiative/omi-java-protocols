package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * To distinguish whether the base price of underlying asset is adjusted by integral multiple(open interest) or non-integral multiple(trading multipler) N: Normal O: Open interest C: Trading multiplier.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BasePriceAdjustmentTypeCode {

    /**
     * Normal
     */
    NORMAL('N'),

    /**
     * Open Interest
     */
    OPEN_INTEREST('O'),

    /**
     * Trading Multiplier
     */
    TRADING_MULTIPLIER('C');

    private static final BasePriceAdjustmentTypeCode[] BY_WIRE = new BasePriceAdjustmentTypeCode[256];

    static {
        for (BasePriceAdjustmentTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BasePriceAdjustmentTypeCode(char wire) {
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
    public static BasePriceAdjustmentTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
