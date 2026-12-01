package omi.siac.opra.output.obi.v4_0.enums;

import java.util.Optional;

/**
 * Indicates the expiration month and identifies the option as a Call or a Put.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpirationMonth {

    /**
     * JANUARY
     */
    JANUARY_CALL('A', "JANUARY"),

    /**
     * JANUARY
     */
    JANUARY_PUT('M', "JANUARY"),

    /**
     * FEBRUARY
     */
    FEBRUARY_CALL('B', "FEBRUARY"),

    /**
     * FEBRUARY
     */
    FEBRUARY_PUT('N', "FEBRUARY"),

    /**
     * MARCH
     */
    MARCH_CALL('C', "MARCH"),

    /**
     * MARCH
     */
    MARCH_PUT('O', "MARCH"),

    /**
     * APRIL
     */
    APRIL_CALL('D', "APRIL"),

    /**
     * APRIL
     */
    APRIL_PUT('P', "APRIL"),

    /**
     * MAY
     */
    MAY_CALL('E', "MAY"),

    /**
     * MAY
     */
    MAY_PUT('Q', "MAY"),

    /**
     * JUNE
     */
    JUNE_CALL('F', "JUNE"),

    /**
     * JUNE
     */
    JUNE_PUT('R', "JUNE"),

    /**
     * JULY
     */
    JULY_CALL('G', "JULY"),

    /**
     * JULY
     */
    JULY_PUT('S', "JULY"),

    /**
     * AUGUST
     */
    AUGUST_CALL('H', "AUGUST"),

    /**
     * AUGUST
     */
    AUGUST_PUT('T', "AUGUST"),

    /**
     * SEPTEMBER
     */
    SEPTEMBER_CALL('I', "SEPTEMBER"),

    /**
     * SEPTEMBER
     */
    SEPTEMBER_PUT('U', "SEPTEMBER"),

    /**
     * OCTOBER
     */
    OCTOBER_CALL('J', "OCTOBER"),

    /**
     * OCTOBER
     */
    OCTOBER_PUT('V', "OCTOBER"),

    /**
     * NOVEMBER
     */
    NOVEMBER_CALL('K', "NOVEMBER"),

    /**
     * NOVEMBER
     */
    NOVEMBER_PUT('W', "NOVEMBER"),

    /**
     * DECEMBER
     */
    DECEMBER_CALL('L', "DECEMBER"),

    /**
     * DECEMBER
     */
    DECEMBER_PUT('X', "DECEMBER");

    private final char wire;

    private final String description;

    ExpirationMonth(char wire, String description) {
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
    public static Optional<ExpirationMonth> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(JANUARY_CALL);
            case 'M' -> Optional.of(JANUARY_PUT);
            case 'B' -> Optional.of(FEBRUARY_CALL);
            case 'N' -> Optional.of(FEBRUARY_PUT);
            case 'C' -> Optional.of(MARCH_CALL);
            case 'O' -> Optional.of(MARCH_PUT);
            case 'D' -> Optional.of(APRIL_CALL);
            case 'P' -> Optional.of(APRIL_PUT);
            case 'E' -> Optional.of(MAY_CALL);
            case 'Q' -> Optional.of(MAY_PUT);
            case 'F' -> Optional.of(JUNE_CALL);
            case 'R' -> Optional.of(JUNE_PUT);
            case 'G' -> Optional.of(JULY_CALL);
            case 'S' -> Optional.of(JULY_PUT);
            case 'H' -> Optional.of(AUGUST_CALL);
            case 'T' -> Optional.of(AUGUST_PUT);
            case 'I' -> Optional.of(SEPTEMBER_CALL);
            case 'U' -> Optional.of(SEPTEMBER_PUT);
            case 'J' -> Optional.of(OCTOBER_CALL);
            case 'V' -> Optional.of(OCTOBER_PUT);
            case 'K' -> Optional.of(NOVEMBER_CALL);
            case 'W' -> Optional.of(NOVEMBER_PUT);
            case 'L' -> Optional.of(DECEMBER_CALL);
            case 'X' -> Optional.of(DECEMBER_PUT);
            default -> Optional.empty();
        };
    }
}
