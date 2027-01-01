package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: Futures 1: ATM 2: ITM 3: OTM.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AtmTypeCode {

    /**
     * Futures
     */
    FUTURES('0', "Futures"),

    /**
     * Atm
     */
    ATM('1', "Atm"),

    /**
     * Itm
     */
    ITM('2', "Itm"),

    /**
     * Otm
     */
    OTM('3', "Otm");

    private final char wire;

    private final String description;

    AtmTypeCode(char wire, String description) {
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
    public static Optional<AtmTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(FUTURES);
            case '1' -> Optional.of(ATM);
            case '2' -> Optional.of(ITM);
            case '3' -> Optional.of(OTM);
            default -> Optional.empty();
        };
    }
}
