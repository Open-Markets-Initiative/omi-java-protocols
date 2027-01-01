package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Kospi200SectorCode2 {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Constructions
     */
    CONSTRUCTIONS('1', "Constructions"),

    /**
     * Heavy Industries
     */
    HEAVY_INDUSTRIES('2', "Heavy Industries"),

    /**
     * Steels &amp; Materials
     */
    STEELS_AND_MATERIALS('3', "Steels & Materials"),

    /**
     * Energy &amp; Chemicals
     */
    ENERGY_AND_CHEMICALS('4', "Energy & Chemicals"),

    /**
     * It
     */
    IT('5', "It"),

    /**
     * Finances
     */
    FINANCES('6', "Finances"),

    /**
     * Consumer Staples
     */
    CONSUMER_STAPLES('7', "Consumer Staples"),

    /**
     * Consumer Discretionary
     */
    CONSUMER_DISCRETIONARY('8', "Consumer Discretionary"),

    /**
     * Industrials
     */
    INDUSTRIALS('9', "Industrials"),

    /**
     * Health Care
     */
    HEALTH_CARE('A', "Health Care"),

    /**
     * Communication Service
     */
    COMMUNICATION_SERVICE('B', "Communication Service");

    private final char wire;

    private final String description;

    Kospi200SectorCode2(char wire, String description) {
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
    public static Optional<Kospi200SectorCode2> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(CONSTRUCTIONS);
            case '2' -> Optional.of(HEAVY_INDUSTRIES);
            case '3' -> Optional.of(STEELS_AND_MATERIALS);
            case '4' -> Optional.of(ENERGY_AND_CHEMICALS);
            case '5' -> Optional.of(IT);
            case '6' -> Optional.of(FINANCES);
            case '7' -> Optional.of(CONSUMER_STAPLES);
            case '8' -> Optional.of(CONSUMER_DISCRETIONARY);
            case '9' -> Optional.of(INDUSTRIALS);
            case 'A' -> Optional.of(HEALTH_CARE);
            case 'B' -> Optional.of(COMMUNICATION_SERVICE);
            default -> Optional.empty();
        };
    }
}
