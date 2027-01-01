package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenClose {

    /**
     * Close All Legs Or Single Instrument
     */
    CLOSE_ALL_LEGS_OR_SINGLE_INSTRUMENT('C'),

    /**
     * Open All Legs Or Single Instrument
     */
    OPEN_ALL_LEGS_OR_SINGLE_INSTRUMENT('O'),

    /**
     * Open Close Positions Are Specified In The Post Trading Instruction Field
     */
    OPEN_CLOSE_POSITIONS_ARE_SPECIFIED_IN_THE_POST_TRADING_INSTRUCTION_FIELD(' '),

    /**
     * 1 St Leg Open 2 Nd Leg Close
     */
    FIRST_LEG_OPEN_SECOND_LEG_CLOSE('1'),

    /**
     * 1 St Leg Close 2 Nd Leg Open
     */
    FIRST_LEG_CLOSE_SECOND_LEG_OPEN('2'),

    /**
     * 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close
     */
    FIRST_LEG_OPEN_SECOND_LEG_OPEN_THIRD_LEG_CLOSE('3'),

    /**
     * 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open
     */
    FIRST_LEG_OPEN_SECOND_LEG_CLOSE_THIRD_LEG_OPEN('4'),

    /**
     * 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close
     */
    FIRST_LEG_OPEN_SECOND_LEG_CLOSE_THIRD_LEG_CLOSE('5'),

    /**
     * 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open
     */
    FIRST_LEG_CLOSE_SECOND_LEG_OPEN_THIRD_LEG_OPEN('6'),

    /**
     * 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close
     */
    FIRST_LEG_CLOSE_SECOND_LEG_OPEN_THIRD_LEG_CLOSE('7'),

    /**
     * 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open
     */
    FIRST_LEG_CLOSE_SECOND_LEG_CLOSE_THIRD_LEG_OPEN('8'),

    /**
     * 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close
     */
    FIRST_LEG_OPEN_SECOND_LEG_OPEN_THIRD_LEG_OPEN_FOURTH_LEG_CLOSE('A'),

    /**
     * 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open
     */
    FIRST_LEG_OPEN_SECOND_LEG_OPEN_THIRD_LEG_CLOSE_FOURTH_LEG_OPEN('B'),

    /**
     * 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close
     */
    FIRST_LEG_OPEN_SECOND_LEG_OPEN_THIRD_LEG_CLOSE_FOURTH_LEG_CLOSE('D'),

    /**
     * 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open
     */
    FIRST_LEG_OPEN_SECOND_LEG_CLOSE_THIRD_LEG_OPEN_FOURTH_LEG_OPEN('E'),

    /**
     * 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close
     */
    FIRST_LEG_OPEN_SECOND_LEG_CLOSE_THIRD_LEG_OPEN_FOURTH_LEG_CLOSE('F'),

    /**
     * 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open
     */
    FIRST_LEG_OPEN_SECOND_LEG_CLOSE_THIRD_LEG_CLOSE_FOURTH_LEG_OPEN('G'),

    /**
     * 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Close
     */
    FIRST_LEG_OPEN_SECOND_LEG_CLOSE_THIRD_LEG_CLOSE_FOURTH_LEG_CLOSE('H'),

    /**
     * 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Open
     */
    FIRST_LEG_CLOSE_SECOND_LEG_OPEN_THIRD_LEG_OPEN_FOURTH_LEG_OPEN('I'),

    /**
     * 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close
     */
    FIRST_LEG_CLOSE_SECOND_LEG_OPEN_THIRD_LEG_OPEN_FOURTH_LEG_CLOSE('J'),

    /**
     * 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open
     */
    FIRST_LEG_CLOSE_SECOND_LEG_OPEN_THIRD_LEG_CLOSE_FOURTH_LEG_OPEN('K'),

    /**
     * 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close
     */
    FIRST_LEG_CLOSE_SECOND_LEG_OPEN_THIRD_LEG_CLOSE_FOURTH_LEG_CLOSE('L'),

    /**
     * 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open
     */
    FIRST_LEG_CLOSE_SECOND_LEG_CLOSE_THIRD_LEG_OPEN_FOURTH_LEG_OPEN('M'),

    /**
     * 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close
     */
    FIRST_LEG_CLOSE_SECOND_LEG_CLOSE_THIRD_LEG_OPEN_FOURTH_LEG_CLOSE('N'),

    /**
     * 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open
     */
    FIRST_LEG_CLOSE_SECOND_LEG_CLOSE_THIRD_LEG_CLOSE_FOURTH_LEG_OPEN('P');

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
