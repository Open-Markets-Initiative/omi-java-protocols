package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the Market Place
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StockExchangeCode {

    /**
     * Warsaw Stock Exchange
     */
    WARSAW_STOCK_EXCHANGE(243, "Warsaw Stock Exchange"),

    /**
     * Bond Spot Non Exchange Regulated Market
     */
    BOND_SPOT_NON_EXCHANGE_REGULATED_MARKET(986, "Bond Spot Non Exchange Regulated Market"),

    /**
     * Treasury Bond Spot Poland
     */
    TREASURY_BOND_SPOT_POLAND(988, "Treasury Bond Spot Poland"),

    /**
     * Bond Spot Ats
     */
    BOND_SPOT_ATS(989, "Bond Spot Ats");

    private final int wire;

    private final String description;

    StockExchangeCode(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<StockExchangeCode> fromWire(int wire) {
        return switch (wire) {
            case 243 -> Optional.of(WARSAW_STOCK_EXCHANGE);
            case 986 -> Optional.of(BOND_SPOT_NON_EXCHANGE_REGULATED_MARKET);
            case 988 -> Optional.of(TREASURY_BOND_SPOT_POLAND);
            case 989 -> Optional.of(BOND_SPOT_ATS);
            default -> Optional.empty();
        };
    }
}
