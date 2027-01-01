package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Whether the contract is classified as market making or liquidity provision M: Market making L: Liquidity provision
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMakingLpTypeCode {

    /**
     * Market Making
     */
    MARKET_MAKING('M', "Market Making"),

    /**
     * Liquidity Provision
     */
    LIQUIDITY_PROVISION('L', "Liquidity Provision");

    private final char wire;

    private final String description;

    MarketMakingLpTypeCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MarketMakingLpTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(MARKET_MAKING);
            case 'L' -> Optional.of(LIQUIDITY_PROVISION);
            default -> Optional.empty();
        };
    }
}
