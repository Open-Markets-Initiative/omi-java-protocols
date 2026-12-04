package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearingOperationMode {

    /**
     * No Clearing Operation
     */
    NO_CLEARING_OPERATION(' '),

    /**
     * Cmta Clearing Member Trading Agreement Firm Will Be Defined In The Clearing Destination Field
     */
    CMTA_CLEARING_MEMBER_TRADING_AGREEMENT_FIRM_WILL_BE_DEFINED_IN_THE_CLEARING_DESTINATION_FIELD('C'),

    /**
     * Give Up Firm Will Be Defined In The Clearing Destination Field
     */
    GIVE_UP_FIRM_WILL_BE_DEFINED_IN_THE_CLEARING_DESTINATION_FIELD('G'),

    /**
     * Both Cmta And Give Up Firms Will Be Defined In The Post Trading Instruction Field The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide
     */
    BOTH_CMTA_AND_GIVE_UP_FIRMS_WILL_BE_DEFINED_IN_THE_POST_TRADING_INSTRUCTION_FIELD_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE('I');

    private static final ClearingOperationMode[] BY_WIRE = new ClearingOperationMode[256];

    static {
        for (ClearingOperationMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClearingOperationMode(char wire) {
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
    public static ClearingOperationMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
