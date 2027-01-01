package omi.euronext.optiq.marketdatagateway.sbe.v6_71.enums;

import java.util.Optional;

/**
 * tradingPhase
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingPhase {

    /**
     * UDUC
     */
    UDUC((short) 1, "UDUC"),

    /**
     * SOAU
     */
    SOAU((short) 2, "SOAU"),

    /**
     * SCAU
     */
    SCAU((short) 3, "SCAU"),

    /**
     * SIAU
     */
    SIAU((short) 4, "SIAU"),

    /**
     * UAUC
     */
    UAUC((short) 5, "UAUC"),

    /**
     * ODAU
     */
    ODAU((short) 6, "ODAU"),

    /**
     * CONT
     */
    CONT((short) 7, "CONT"),

    /**
     * MACT
     */
    MACT((short) 8, "MACT"),

    /**
     * OMST
     */
    OMST((short) 9, "OMST"),

    /**
     * OTHR
     */
    OTHR((short) 10, "OTHR"),

    /**
     * COTR
     */
    COTR((short) 11, "COTR"),

    /**
     * OTSP
     */
    OTSP((short) 12, "OTSP"),

    /**
     * CLSD
     */
    CLSD((short) 13, "CLSD"),

    /**
     * tradingPhase
     */
    NO_VALUE((short) 255, "tradingPhase");

    private final short wire;

    private final String description;

    TradingPhase(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<TradingPhase> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(UDUC);
            case 2 -> Optional.of(SOAU);
            case 3 -> Optional.of(SCAU);
            case 4 -> Optional.of(SIAU);
            case 5 -> Optional.of(UAUC);
            case 6 -> Optional.of(ODAU);
            case 7 -> Optional.of(CONT);
            case 8 -> Optional.of(MACT);
            case 9 -> Optional.of(OMST);
            case 10 -> Optional.of(OTHR);
            case 11 -> Optional.of(COTR);
            case 12 -> Optional.of(OTSP);
            case 13 -> Optional.of(CLSD);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
