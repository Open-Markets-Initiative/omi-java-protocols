package omi.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: KOSPI 2: KOSDAQ 3: Derivatives 4: Bonds 6: KONEX 7: Commodities 8: Others (non-listed company, ABS·asset backed securities) 9: Common E: Emission G: Gold Spot.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PublicAnnouncementMarketCode {

    /**
     * Kospi
     */
    KOSPI('1', "Kospi"),

    /**
     * Kosdaq
     */
    KOSDAQ('2', "Kosdaq"),

    /**
     * Derivatives
     */
    DERIVATIVES('3', "Derivatives"),

    /**
     * Bonds
     */
    BONDS('4', "Bonds"),

    /**
     * Market Oversight
     */
    MARKET_OVERSIGHT('5', "Market Oversight"),

    /**
     * Konex
     */
    KONEX('6', "Konex"),

    /**
     * Commodities
     */
    COMMODITIES('7', "Commodities"),

    /**
     * Others (non-listed company, ABS·asset backed securities)
     */
    OTHERS('8', "Others (non-listed company, ABS\u00B7asset backed securities)"),

    /**
     * Common
     */
    COMMON('9', "Common"),

    /**
     * Emission
     */
    EMISSION('E', "Emission"),

    /**
     * Gold Spot
     */
    GOLD_SPOT('G', "Gold Spot");

    private final char wire;

    private final String description;

    PublicAnnouncementMarketCode(char wire, String description) {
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
    public static Optional<PublicAnnouncementMarketCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(KOSPI);
            case '2' -> Optional.of(KOSDAQ);
            case '3' -> Optional.of(DERIVATIVES);
            case '4' -> Optional.of(BONDS);
            case '5' -> Optional.of(MARKET_OVERSIGHT);
            case '6' -> Optional.of(KONEX);
            case '7' -> Optional.of(COMMODITIES);
            case '8' -> Optional.of(OTHERS);
            case '9' -> Optional.of(COMMON);
            case 'E' -> Optional.of(EMISSION);
            case 'G' -> Optional.of(GOLD_SPOT);
            default -> Optional.empty();
        };
    }
}
