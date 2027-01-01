package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Whether the contract is classified as market making or liquidity provision M: Market making L: Liquidity provision
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMakingLpTypeCode {

    /**
     * Market Making
     */
    MARKET_MAKING('M'),

    /**
     * Liquidity Provision
     */
    LIQUIDITY_PROVISION('L');

    private static final MarketMakingLpTypeCode[] BY_WIRE = new MarketMakingLpTypeCode[256];

    static {
        for (MarketMakingLpTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketMakingLpTypeCode(char wire) {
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
    public static MarketMakingLpTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
