package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * SessionRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionRejectReason {

    /**
     * InvalidTagNumber
     */
    INVALID_TAG_NUMBER((short) 0, "InvalidTagNumber"),

    /**
     * RequiredTagMissing
     */
    REQUIRED_TAG_MISSING((short) 1, "RequiredTagMissing"),

    /**
     * TagNotDefinedForThisMessageType
     */
    TAG_NOT_DEFINED_FOR_THIS_MESSAGE_TYPE((short) 2, "TagNotDefinedForThisMessageType"),

    /**
     * UndefinedTag
     */
    UNDEFINED_TAG((short) 3, "UndefinedTag"),

    /**
     * ValueIsIncorrect
     */
    VALUE_IS_INCORRECT((short) 5, "ValueIsIncorrect"),

    /**
     * IncorrectDataFormatForValue
     */
    INCORRECT_DATA_FORMAT_FOR_VALUE((short) 6, "IncorrectDataFormatForValue"),

    /**
     * SignatureProblem
     */
    SIGNATURE_PROBLEM((short) 8, "SignatureProblem"),

    /**
     * SendingTimeAccuracyProblem
     */
    SENDING_TIME_ACCURACY_PROBLEM((short) 10, "SendingTimeAccuracyProblem"),

    /**
     * TagAppearsMoreThanOnce
     */
    TAG_APPEARS_MORE_THAN_ONCE((short) 13, "TagAppearsMoreThanOnce"),

    /**
     * TagSpecifiedOutOfRequiredOrder
     */
    TAG_SPECIFIED_OUT_OF_REQUIRED_ORDER((short) 14, "TagSpecifiedOutOfRequiredOrder"),

    /**
     * RepeatingGroupFieldsOutOfOrder
     */
    REPEATING_GROUP_FIELDS_OUT_OF_ORDER((short) 15, "RepeatingGroupFieldsOutOfOrder"),

    /**
     * IncorrectNumInGroupCountForRepeatingGroup
     */
    INCORRECT_NUM_IN_GROUP_COUNT_FOR_REPEATING_GROUP((short) 16, "IncorrectNumInGroupCountForRepeatingGroup"),

    /**
     * Other
     */
    OTHER((short) 99, "Other"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable"),

    /**
     * SessionRejectReason
     */
    NO_VALUE((short) 255, "SessionRejectReason");

    private final short wire;

    private final String description;

    SessionRejectReason(short wire, String description) {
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
    public static Optional<SessionRejectReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(INVALID_TAG_NUMBER);
            case 1 -> Optional.of(REQUIRED_TAG_MISSING);
            case 2 -> Optional.of(TAG_NOT_DEFINED_FOR_THIS_MESSAGE_TYPE);
            case 3 -> Optional.of(UNDEFINED_TAG);
            case 5 -> Optional.of(VALUE_IS_INCORRECT);
            case 6 -> Optional.of(INCORRECT_DATA_FORMAT_FOR_VALUE);
            case 8 -> Optional.of(SIGNATURE_PROBLEM);
            case 10 -> Optional.of(SENDING_TIME_ACCURACY_PROBLEM);
            case 13 -> Optional.of(TAG_APPEARS_MORE_THAN_ONCE);
            case 14 -> Optional.of(TAG_SPECIFIED_OUT_OF_REQUIRED_ORDER);
            case 15 -> Optional.of(REPEATING_GROUP_FIELDS_OUT_OF_ORDER);
            case 16 -> Optional.of(INCORRECT_NUM_IN_GROUP_COUNT_FOR_REPEATING_GROUP);
            case 99 -> Optional.of(OTHER);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
