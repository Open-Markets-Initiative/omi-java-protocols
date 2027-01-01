package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums;

/**
 * 1: Trigger of Random End in the opening single price session 2: Removal of Random End in the opening single price session 3: Trigger of Random End in the closing single price session 4: Removal of Ran.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RandomEndEventTriggerCode {

    /**
     * Trigger Of Random End In The Opening Single Price Session
     */
    TRIGGER_OF_RANDOM_END_IN_THE_OPENING_SINGLE_PRICE_SESSION('1'),

    /**
     * Removal Of Random End In The Opening Single Price Session
     */
    REMOVAL_OF_RANDOM_END_IN_THE_OPENING_SINGLE_PRICE_SESSION('2'),

    /**
     * Trigger Of Random End In The Closing Single Price Session
     */
    TRIGGER_OF_RANDOM_END_IN_THE_CLOSING_SINGLE_PRICE_SESSION('3'),

    /**
     * Removal Of Random End In The Closing Single Price Session
     */
    REMOVAL_OF_RANDOM_END_IN_THE_CLOSING_SINGLE_PRICE_SESSION('4'),

    /**
     * Trigger Of Random End In The Single Price In Off Hours Session
     */
    TRIGGER_OF_RANDOM_END_IN_THE_SINGLE_PRICE_IN_OFF_HOURS_SESSION('5'),

    /**
     * Removal Of Random End In The Single Price In Off Hours Session
     */
    REMOVAL_OF_RANDOM_END_IN_THE_SINGLE_PRICE_IN_OFF_HOURS_SESSION('6');

    private static final RandomEndEventTriggerCode[] BY_WIRE = new RandomEndEventTriggerCode[256];

    static {
        for (RandomEndEventTriggerCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RandomEndEventTriggerCode(char wire) {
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
    public static RandomEndEventTriggerCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
