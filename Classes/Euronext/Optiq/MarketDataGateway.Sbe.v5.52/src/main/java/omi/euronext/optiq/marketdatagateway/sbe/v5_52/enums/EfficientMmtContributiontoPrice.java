package omi.euronext.optiq.marketdatagateway.sbe.v5_52.enums;

import java.util.Optional;

/**
 * efficientMMTContributiontoPrice
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtContributiontoPrice {

    /**
     * TNCP
     */
    TNCP('J', "TNCP"),

    /**
     * PNDG
     */
    PNDG('N', "PNDG"),

    /**
     * Plain_Vanilla_Trade
     */
    PLAIN_VANILLA_TRADE('P', "Plain_Vanilla_Trade"),

    /**
     * NPFT
     */
    NPFT('T', "NPFT"),

    /**
     * efficientMMTContributiontoPrice
     */
    NO_VALUE('0', "efficientMMTContributiontoPrice");

    private final char wire;

    private final String description;

    EfficientMmtContributiontoPrice(char wire, String description) {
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
    public static Optional<EfficientMmtContributiontoPrice> fromWire(char wire) {
        return switch (wire) {
            case 'J' -> Optional.of(TNCP);
            case 'N' -> Optional.of(PNDG);
            case 'P' -> Optional.of(PLAIN_VANILLA_TRADE);
            case 'T' -> Optional.of(NPFT);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
