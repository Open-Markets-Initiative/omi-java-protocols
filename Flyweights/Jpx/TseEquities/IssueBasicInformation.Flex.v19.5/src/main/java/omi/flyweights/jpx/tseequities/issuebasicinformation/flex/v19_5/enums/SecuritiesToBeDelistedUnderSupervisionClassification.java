package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the Securities to be delisted / under supervision classification.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecuritiesToBeDelistedUnderSupervisionClassification {

    /**
     * Under Supervision Presently Under Examination
     */
    UNDER_SUPERVISION_PRESENTLY_UNDER_EXAMINATION('1'),

    /**
     * Under Supervision Presently Under Confirmation
     */
    UNDER_SUPERVISION_PRESENTLY_UNDER_CONFIRMATION('2'),

    /**
     * Under Supervision Presently Under Examination And Confirmation
     */
    UNDER_SUPERVISION_PRESENTLY_UNDER_EXAMINATION_AND_CONFIRMATION('3'),

    /**
     * Under Supervision Presently Under Examination And On Special Alert
     */
    UNDER_SUPERVISION_PRESENTLY_UNDER_EXAMINATION_AND_ON_SPECIAL_ALERT('4'),

    /**
     * Under Supervision Presently Under Confirmation And On Special Alert
     */
    UNDER_SUPERVISION_PRESENTLY_UNDER_CONFIRMATION_AND_ON_SPECIAL_ALERT('5'),

    /**
     * Under Supervision Presently Under Examination And Confirmation And On Special Alert
     */
    UNDER_SUPERVISION_PRESENTLY_UNDER_EXAMINATION_AND_CONFIRMATION_AND_ON_SPECIAL_ALERT('6'),

    /**
     * To Be Delisted
     */
    TO_BE_DELISTED('7'),

    /**
     * To Be Delisted And On Special Alert
     */
    TO_BE_DELISTED_AND_ON_SPECIAL_ALERT('8'),

    /**
     * On Special Alert
     */
    ON_SPECIAL_ALERT('9'),

    /**
     * None Specified
     */
    NONE_SPECIFIED('0');

    private static final SecuritiesToBeDelistedUnderSupervisionClassification[] BY_WIRE = new SecuritiesToBeDelistedUnderSupervisionClassification[256];

    static {
        for (SecuritiesToBeDelistedUnderSupervisionClassification value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecuritiesToBeDelistedUnderSupervisionClassification(char wire) {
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
    public static SecuritiesToBeDelistedUnderSupervisionClassification get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
