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
     * Open All Legs Or Single Instrument For Complex Orders Must Be Used It Indicates That The Open Close Positions Are Specified In The Post Trading Instruction Field For Legacy Support The Following Values Are Still Supported For Complex Orders
     */
    OPEN_ALL_LEGS_OR_SINGLE_INSTRUMENT_FOR_COMPLEX_ORDERS_MUST_BE_USED_IT_INDICATES_THAT_THE_OPEN_CLOSE_POSITIONS_ARE_SPECIFIED_IN_THE_POST_TRADING_INSTRUCTION_FIELD_FOR_LEGACY_SUPPORT_THE_FOLLOWING_VALUES_ARE_STILL_SUPPORTED_FOR_COMPLEX_ORDERS('O'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE('1'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN('2'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE('3'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN('4'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE('5'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN('6'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE('7'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN('8'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('A'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('B'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE('D'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_OPEN('E'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('F'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('G'),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE('H'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_OPEN('I'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('J'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('K'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE('L'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_OPEN('M'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('N'),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('P');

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
