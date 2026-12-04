package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Indicates how the Participant's position will be handled by the clearing system:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenClose {

    /**
     * Any Number Of Legs Or Single Security
     */
    ALL_LEGS_ARE_OPEN_OR_SINGLE_SECURITY('O', "Any Number Of Legs Or Single Security"),

    /**
     * Any Number Of Legs Or Single Security
     */
    ALL_LEGS_ARE_CLOSED_OR_SINGLE_SECURITY('C', "Any Number Of Legs Or Single Security"),

    /**
     * 2 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE('1', "2 Legged Strategy"),

    /**
     * 2 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN('2', "2 Legged Strategy"),

    /**
     * 3 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE('3', "3 Legged Strategy"),

    /**
     * 3 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN('4', "3 Legged Strategy"),

    /**
     * 3 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE('5', "3 Legged Strategy"),

    /**
     * 3 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN('6', "3 Legged Strategy"),

    /**
     * 3 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE('7', "3 Legged Strategy"),

    /**
     * 3 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN('8', "3 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_OPEN_LEG_4_CLOSE('A', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_OPEN('B', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_CLOSE('D', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_OPEN('E', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_CLOSE('F', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_OPEN('G', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_CLOSE('H', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN_LEG_4_OPEN('I', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN_LEG_4_CLOSE('J', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_OPEN('K', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_CLOSE('L', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_OPEN('M', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_CLOSE('N', "4 Legged Strategy"),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_OPEN('P', "4 Legged Strategy");

    private final char wire;

    private final String description;

    OpenClose(char wire, String description) {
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
    public static Optional<OpenClose> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(ALL_LEGS_ARE_OPEN_OR_SINGLE_SECURITY);
            case 'C' -> Optional.of(ALL_LEGS_ARE_CLOSED_OR_SINGLE_SECURITY);
            case '1' -> Optional.of(LEG_1_OPEN_LEG_2_CLOSE);
            case '2' -> Optional.of(LEG_1_CLOSE_LEG_2_OPEN);
            case '3' -> Optional.of(LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE);
            case '4' -> Optional.of(LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN);
            case '5' -> Optional.of(LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE);
            case '6' -> Optional.of(LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN);
            case '7' -> Optional.of(LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE);
            case '8' -> Optional.of(LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN);
            case 'A' -> Optional.of(LEG_1_OPEN_LEG_2_OPEN_LEG_3_OPEN_LEG_4_CLOSE);
            case 'B' -> Optional.of(LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_OPEN);
            case 'D' -> Optional.of(LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_CLOSE);
            case 'E' -> Optional.of(LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_OPEN);
            case 'F' -> Optional.of(LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_CLOSE);
            case 'G' -> Optional.of(LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_OPEN);
            case 'H' -> Optional.of(LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_CLOSE);
            case 'I' -> Optional.of(LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN_LEG_4_OPEN);
            case 'J' -> Optional.of(LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN_LEG_4_CLOSE);
            case 'K' -> Optional.of(LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_OPEN);
            case 'L' -> Optional.of(LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_CLOSE);
            case 'M' -> Optional.of(LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_OPEN);
            case 'N' -> Optional.of(LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_CLOSE);
            case 'P' -> Optional.of(LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_OPEN);
            default -> Optional.empty();
        };
    }
}
