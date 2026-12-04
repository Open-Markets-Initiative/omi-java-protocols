package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Identifies the Participant Open/High/Low/Last applicable to the transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantOpenHighLowLastIndicator {

    /**
     * None
     */
    NONE('A'),

    /**
     * High
     */
    HIGH('B'),

    /**
     * Low
     */
    LOW('C'),

    /**
     * Last
     */
    LAST('D'),

    /**
     * High Last
     */
    HIGH_LAST('E'),

    /**
     * Low Last
     */
    LOW_LAST('F'),

    /**
     * Unused
     */
    UNUSED('G'),

    /**
     * Open
     */
    OPEN('H'),

    /**
     * Open High
     */
    OPEN_HIGH('I'),

    /**
     * Open Low
     */
    OPEN_LOW('J'),

    /**
     * Open High Low Last
     */
    OPEN_HIGH_LOW_LAST('K'),

    /**
     * Open Last
     */
    OPEN_LAST('L'),

    /**
     * Open High Low
     */
    OPEN_HIGH_LOW('M'),

    /**
     * Open High Last
     */
    OPEN_HIGH_LAST('N'),

    /**
     * Open Low Last
     */
    OPEN_LOW_LAST('O'),

    /**
     * High Low
     */
    HIGH_LOW('P'),

    /**
     * High Low Last
     */
    HIGH_LOW_LAST('Q');

    private static final ParticipantOpenHighLowLastIndicator[] BY_WIRE = new ParticipantOpenHighLowLastIndicator[256];

    static {
        for (ParticipantOpenHighLowLastIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ParticipantOpenHighLowLastIndicator(char wire) {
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
    public static ParticipantOpenHighLowLastIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
