package omi.euronext.optiq.marketdatagateway.sbe.v5_51.enums;

import java.util.Optional;

/**
 * efficientMMTPublicationMode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtPublicationMode {

    /**
     * Non_Immediate_Publication
     */
    NON_IMMEDIATE_PUBLICATION('1', "Non_Immediate_Publication"),

    /**
     * LRGS
     */
    LRGS('2', "LRGS"),

    /**
     * ILQD
     */
    ILQD('3', "ILQD"),

    /**
     * SIZE
     */
    SIZE('4', "SIZE"),

    /**
     * ILQD_SIZE
     */
    ILQD_SIZE('5', "ILQD_SIZE"),

    /**
     * ILQD_LRGS
     */
    ILQD_LRGS('6', "ILQD_LRGS"),

    /**
     * Immediate_Publication
     */
    IMMEDIATE_PUBLICATION('-', "Immediate_Publication"),

    /**
     * efficientMMTPublicationMode
     */
    NO_VALUE('0', "efficientMMTPublicationMode");

    private final char wire;

    private final String description;

    EfficientMmtPublicationMode(char wire, String description) {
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
    public static Optional<EfficientMmtPublicationMode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NON_IMMEDIATE_PUBLICATION);
            case '2' -> Optional.of(LRGS);
            case '3' -> Optional.of(ILQD);
            case '4' -> Optional.of(SIZE);
            case '5' -> Optional.of(ILQD_SIZE);
            case '6' -> Optional.of(ILQD_LRGS);
            case '-' -> Optional.of(IMMEDIATE_PUBLICATION);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
