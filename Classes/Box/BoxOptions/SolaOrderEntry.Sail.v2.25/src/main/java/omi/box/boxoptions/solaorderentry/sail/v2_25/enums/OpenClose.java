package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenClose {

    /**
     * Close All Legs Or Single Instrument
     */
    CLOSE_ALL_LEGS_OR_SINGLE_INSTRUMENT('C', "Close All Legs Or Single Instrument"),

    /**
     * Open All Legs Or Single Instrument For Complex Orders Must Be Used It Indicates That The Open Close Positions Are Specified In The Post Trading Instruction Field For Legacy Support The Following Values Are Still Supported For Complex Orders
     */
    OPEN_ALL_LEGS_OR_SINGLE_INSTRUMENT_FOR_COMPLEX_ORDERS_MUST_BE_USED_IT_INDICATES_THAT_THE_OPEN_CLOSE_POSITIONS_ARE_SPECIFIED_IN_THE_POST_TRADING_INSTRUCTION_FIELD_FOR_LEGACY_SUPPORT_THE_FOLLOWING_VALUES_ARE_STILL_SUPPORTED_FOR_COMPLEX_ORDERS('O', "Open All Legs Or Single Instrument For Complex Orders Must Be Used It Indicates That The Open Close Positions Are Specified In The Post Trading Instruction Field For Legacy Support The Following Values Are Still Supported For Complex Orders"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE('1', "Legs 1 St Leg Open 2 Nd Leg Close"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN('2', "Legs 1 St Leg Close 2 Nd Leg Open"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE('3', "Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN('4', "Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE('5', "Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN('6', "Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE('7', "Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN('8', "Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('A', "Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('B', "Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE('D', "Legs 1 St Leg Open 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_OPEN('E', "Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('F', "Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('G', "Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open"),

    /**
     * Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Close
     */
    LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE('H', "Legs 1 St Leg Open 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Close"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_OPEN('I', "Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Open"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('J', "Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Open 4 Th Leg Close"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('K', "Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Open"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE('L', "Legs 1 St Leg Close 2 Nd Leg Open 3 Rd Leg Close 4 Th Leg Close"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_OPEN('M', "Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Open"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_CLOSE('N', "Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Open 4 Th Leg Close"),

    /**
     * Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open
     */
    LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_OPEN('P', "Legs 1 St Leg Close 2 Nd Leg Close 3 Rd Leg Close 4 Th Leg Open");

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
            case 'C' -> Optional.of(CLOSE_ALL_LEGS_OR_SINGLE_INSTRUMENT);
            case 'O' -> Optional.of(OPEN_ALL_LEGS_OR_SINGLE_INSTRUMENT_FOR_COMPLEX_ORDERS_MUST_BE_USED_IT_INDICATES_THAT_THE_OPEN_CLOSE_POSITIONS_ARE_SPECIFIED_IN_THE_POST_TRADING_INSTRUCTION_FIELD_FOR_LEGACY_SUPPORT_THE_FOLLOWING_VALUES_ARE_STILL_SUPPORTED_FOR_COMPLEX_ORDERS);
            case '1' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE);
            case '2' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN);
            case '3' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE);
            case '4' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN);
            case '5' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE);
            case '6' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN);
            case '7' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE);
            case '8' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN);
            case 'A' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_CLOSE);
            case 'B' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_OPEN);
            case 'D' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE);
            case 'E' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_OPEN);
            case 'F' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_CLOSE);
            case 'G' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_OPEN);
            case 'H' -> Optional.of(LEGS_1_ST_LEG_OPEN_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE);
            case 'I' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_OPEN);
            case 'J' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_OPEN_4_TH_LEG_CLOSE);
            case 'K' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_OPEN);
            case 'L' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_OPEN_3_RD_LEG_CLOSE_4_TH_LEG_CLOSE);
            case 'M' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_OPEN);
            case 'N' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_OPEN_4_TH_LEG_CLOSE);
            case 'P' -> Optional.of(LEGS_1_ST_LEG_CLOSE_2_ND_LEG_CLOSE_3_RD_LEG_CLOSE_4_TH_LEG_OPEN);
            default -> Optional.empty();
        };
    }
}
