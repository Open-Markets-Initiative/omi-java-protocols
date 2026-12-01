package omi.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

import java.util.Optional;

/**
 * Price Formation Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFormationIndicator {

    /**
     * Plain Vanilla Trade
     */
    PLAIN_VANILLA_TRADE('P', "Plain Vanilla Trade"),

    /**
     * Non Price Forming Trade Npft
     */
    NON_PRICE_FORMING_TRADE_NPFT('T', "Non Price Forming Trade Npft"),

    /**
     * Trade Not Contributing To Price Discovery Tncp
     */
    TRADE_NOT_CONTRIBUTING_TO_PRICE_DISCOVERY_TNCP('J', "Trade Not Contributing To Price Discovery Tncp"),

    /**
     * Pending Price Pndg
     */
    PENDING_PRICE_PNDG('N', "Pending Price Pndg"),

    /**
     * Price Is Not Applicable Noap Esma Only
     */
    PRICE_IS_NOT_APPLICABLE_NOAP_ESMA_ONLY('Z', "Price Is Not Applicable Noap Esma Only");

    private final char wire;

    private final String description;

    PriceFormationIndicator(char wire, String description) {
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
    public static Optional<PriceFormationIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PLAIN_VANILLA_TRADE);
            case 'T' -> Optional.of(NON_PRICE_FORMING_TRADE_NPFT);
            case 'J' -> Optional.of(TRADE_NOT_CONTRIBUTING_TO_PRICE_DISCOVERY_TNCP);
            case 'N' -> Optional.of(PENDING_PRICE_PNDG);
            case 'Z' -> Optional.of(PRICE_IS_NOT_APPLICABLE_NOAP_ESMA_ONLY);
            default -> Optional.empty();
        };
    }
}
