package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Indicates how the Participant's position will be handled by the clearing system:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenClose {

    /**
     * Any Number Of Legs Or Single Security
     */
    ALL_LEGS_ARE_OPEN_OR_SINGLE_SECURITY('O'),

    /**
     * Any Number Of Legs Or Single Security
     */
    ALL_LEGS_ARE_CLOSED_OR_SINGLE_SECURITY('C'),

    /**
     * 2 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE('1'),

    /**
     * 2 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN('2'),

    /**
     * 3 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE('3'),

    /**
     * 3 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN('4'),

    /**
     * 3 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE('5'),

    /**
     * 3 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN('6'),

    /**
     * 3 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE('7'),

    /**
     * 3 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN('8'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_OPEN_LEG_4_CLOSE('A'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_OPEN('B'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_CLOSE('D'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_OPEN('E'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_CLOSE('F'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_OPEN('G'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_OPEN_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_CLOSE('H'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN_LEG_4_OPEN('I'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_OPEN_LEG_4_CLOSE('J'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_OPEN('K'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_OPEN_LEG_3_CLOSE_LEG_4_CLOSE('L'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_OPEN('M'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_OPEN_LEG_4_CLOSE('N'),

    /**
     * 4 Legged Strategy
     */
    LEG_1_CLOSE_LEG_2_CLOSE_LEG_3_CLOSE_LEG_4_OPEN('P');

    private static final OpenClose[] BY_WIRE = new OpenClose[256];

    static {
        for (OpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenClose(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OpenClose get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
