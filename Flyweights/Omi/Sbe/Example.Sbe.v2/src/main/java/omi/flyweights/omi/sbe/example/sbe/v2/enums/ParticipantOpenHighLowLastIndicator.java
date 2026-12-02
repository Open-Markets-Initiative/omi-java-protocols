package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * participantOpenHighLowLastIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantOpenHighLowLastIndicator {

    /**
     * NONE
     */
    NONE('0'),

    /**
     * OPEN
     */
    OPEN('A'),

    /**
     * HIGH
     */
    HIGH('B'),

    /**
     * LOW
     */
    LOW('C'),

    /**
     * LAST
     */
    LAST('D'),

    /**
     * OPEN_HIGH
     */
    OPEN_HIGH('E'),

    /**
     * OPEN_LOW
     */
    OPEN_LOW('F'),

    /**
     * OPEN_LAST
     */
    OPEN_LAST('G'),

    /**
     * HIGH_LAST
     */
    HIGH_LAST('H'),

    /**
     * LOW_LAST
     */
    LOW_LAST('I'),

    /**
     * HIGH_LOW
     */
    HIGH_LOW('J'),

    /**
     * OPEN_HIGH_LAST
     */
    OPEN_HIGH_LAST('K'),

    /**
     * OPEN_LOW_LAST
     */
    OPEN_LOW_LAST('L'),

    /**
     * OPEN_HIGH_LOW
     */
    OPEN_HIGH_LOW('M'),

    /**
     * HIGH_LOW_LAST
     */
    HIGH_LOW_LAST('N'),

    /**
     * OPEN_HIGH_LOW_LAST
     */
    OPEN_HIGH_LOW_LAST('O');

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
