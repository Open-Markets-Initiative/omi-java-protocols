package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * SessionRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionRejectReason {

    /**
     * InvalidTagNumber
     */
    INVALID_TAG_NUMBER((short) 0),

    /**
     * RequiredTagMissing
     */
    REQUIRED_TAG_MISSING((short) 1),

    /**
     * TagNotDefinedForThisMessageType
     */
    TAG_NOT_DEFINED_FOR_THIS_MESSAGE_TYPE((short) 2),

    /**
     * UndefinedTag
     */
    UNDEFINED_TAG((short) 3),

    /**
     * ValueIsIncorrect
     */
    VALUE_IS_INCORRECT((short) 5),

    /**
     * IncorrectDataFormatForValue
     */
    INCORRECT_DATA_FORMAT_FOR_VALUE((short) 6),

    /**
     * SignatureProblem
     */
    SIGNATURE_PROBLEM((short) 8),

    /**
     * SendingTimeAccuracyProblem
     */
    SENDING_TIME_ACCURACY_PROBLEM((short) 10),

    /**
     * TagAppearsMoreThanOnce
     */
    TAG_APPEARS_MORE_THAN_ONCE((short) 13),

    /**
     * TagSpecifiedOutOfRequiredOrder
     */
    TAG_SPECIFIED_OUT_OF_REQUIRED_ORDER((short) 14),

    /**
     * RepeatingGroupFieldsOutOfOrder
     */
    REPEATING_GROUP_FIELDS_OUT_OF_ORDER((short) 15),

    /**
     * IncorrectNumInGroupCountForRepeatingGroup
     */
    INCORRECT_NUM_IN_GROUP_COUNT_FOR_REPEATING_GROUP((short) 16),

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254),

    /**
     * SessionRejectReason
     */
    NO_VALUE((short) 255);

    private static final SessionRejectReason[] BY_WIRE = new SessionRejectReason[256];

    static {
        for (SessionRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionRejectReason(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SessionRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
