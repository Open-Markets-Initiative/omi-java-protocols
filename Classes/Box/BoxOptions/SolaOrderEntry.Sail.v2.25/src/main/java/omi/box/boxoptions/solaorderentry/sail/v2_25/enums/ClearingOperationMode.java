package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearingOperationMode {

    /**
     * No Clearing Operation
     */
    NO_CLEARING_OPERATION(' ', "No Clearing Operation"),

    /**
     * Cmta Clearing Member Trading Agreement Firm Will Be Defined In The Clearing Destination Field
     */
    CMTA_CLEARING_MEMBER_TRADING_AGREEMENT_FIRM_WILL_BE_DEFINED_IN_THE_CLEARING_DESTINATION_FIELD('C', "Cmta Clearing Member Trading Agreement Firm Will Be Defined In The Clearing Destination Field"),

    /**
     * Give Up Firm Will Be Defined In The Clearing Destination Field
     */
    GIVE_UP_FIRM_WILL_BE_DEFINED_IN_THE_CLEARING_DESTINATION_FIELD('G', "Give Up Firm Will Be Defined In The Clearing Destination Field"),

    /**
     * Both Cmta And Give Up Firms Will Be Defined In The Post Trading Instruction Field The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide
     */
    BOTH_CMTA_AND_GIVE_UP_FIRMS_WILL_BE_DEFINED_IN_THE_POST_TRADING_INSTRUCTION_FIELD_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE('I', "Both Cmta And Give Up Firms Will Be Defined In The Post Trading Instruction Field The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide");

    private final char wire;

    private final String description;

    ClearingOperationMode(char wire, String description) {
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
    public static Optional<ClearingOperationMode> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NO_CLEARING_OPERATION);
            case 'C' -> Optional.of(CMTA_CLEARING_MEMBER_TRADING_AGREEMENT_FIRM_WILL_BE_DEFINED_IN_THE_CLEARING_DESTINATION_FIELD);
            case 'G' -> Optional.of(GIVE_UP_FIRM_WILL_BE_DEFINED_IN_THE_CLEARING_DESTINATION_FIELD);
            case 'I' -> Optional.of(BOTH_CMTA_AND_GIVE_UP_FIRMS_WILL_BE_DEFINED_IN_THE_POST_TRADING_INSTRUCTION_FIELD_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE);
            default -> Optional.empty();
        };
    }
}
