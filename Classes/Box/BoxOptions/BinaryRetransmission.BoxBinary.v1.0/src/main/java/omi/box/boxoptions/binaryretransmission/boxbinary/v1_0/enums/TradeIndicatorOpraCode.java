package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Trade indicators use the OPRA Code. Refer to Section 5.2 for description of Trade Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeIndicatorOpraCode {

    /**
     * Auto
     */
    AUTO('I', "Auto"),

    /**
     * Canc
     */
    CANC('A', "Canc"),

    /**
     * Oseq
     */
    OSEQ('B', "Oseq"),

    /**
     * Isoi
     */
    ISOI('S', "Isoi"),

    /**
     * Slan
     */
    SLAN('a', "Slan"),

    /**
     * Slcn
     */
    SLCN('c', "Slcn"),

    /**
     * Slft
     */
    SLFT('e', "Slft"),

    /**
     * Mlet
     */
    MLET('f', "Mlet"),

    /**
     * Mlat
     */
    MLAT('g', "Mlat"),

    /**
     * Mlct
     */
    MLCT('h', "Mlct"),

    /**
     * Mlft
     */
    MLFT('i', "Mlft"),

    /**
     * Mesl
     */
    MESL('j', "Mesl"),

    /**
     * Masl
     */
    MASL('l', "Masl"),

    /**
     * Mfsl
     */
    MFSL('m', "Mfsl");

    private final char wire;

    private final String description;

    TradeIndicatorOpraCode(char wire, String description) {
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
    public static Optional<TradeIndicatorOpraCode> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(AUTO);
            case 'A' -> Optional.of(CANC);
            case 'B' -> Optional.of(OSEQ);
            case 'S' -> Optional.of(ISOI);
            case 'a' -> Optional.of(SLAN);
            case 'c' -> Optional.of(SLCN);
            case 'e' -> Optional.of(SLFT);
            case 'f' -> Optional.of(MLET);
            case 'g' -> Optional.of(MLAT);
            case 'h' -> Optional.of(MLCT);
            case 'i' -> Optional.of(MLFT);
            case 'j' -> Optional.of(MESL);
            case 'l' -> Optional.of(MASL);
            case 'm' -> Optional.of(MFSL);
            default -> Optional.empty();
        };
    }
}
