package omi.ice.icefutures.mdf.impact.v1_1_24.enums;

import java.util.Optional;

/**
 * Only for off market trade. The value is ‘ ‘ when it is a regular trade. See Appendix B for the codes and descriptions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OldStyleOffMarketTradeType {

    /**
     * Regular
     */
    REGULAR(' ', "Regular"),

    /**
     * Block
     */
    BLOCK('K', "Block"),

    /**
     * EFS
     */
    EFS('S', "EFS"),

    /**
     * EFP
     */
    EFP('E', "EFP"),

    /**
     * EFP/EFS
     */
    EFP_EFS('O', "EFP/EFS"),

    /**
     * EOO
     */
    EOO('Q', "EOO"),

    /**
     * EFM
     */
    EFM('I', "EFM"),

    /**
     * Guaranteed Cross
     */
    GUARANTEED_CROSS('5', "Guaranteed Cross"),

    /**
     * Basis
     */
    BASIS('4', "Basis"),

    /**
     * Bilateral Off-Exchange Trade
     */
    BILATERAL_OFF_EXCHANGE_TRADE('V', "Bilateral Off-Exchange Trade");

    private final char wire;

    private final String description;

    OldStyleOffMarketTradeType(char wire, String description) {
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
    public static Optional<OldStyleOffMarketTradeType> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REGULAR);
            case 'K' -> Optional.of(BLOCK);
            case 'S' -> Optional.of(EFS);
            case 'E' -> Optional.of(EFP);
            case 'O' -> Optional.of(EFP_EFS);
            case 'Q' -> Optional.of(EOO);
            case 'I' -> Optional.of(EFM);
            case '5' -> Optional.of(GUARANTEED_CROSS);
            case '4' -> Optional.of(BASIS);
            case 'V' -> Optional.of(BILATERAL_OFF_EXCHANGE_TRADE);
            default -> Optional.empty();
        };
    }
}
