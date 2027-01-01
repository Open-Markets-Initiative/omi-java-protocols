package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RandomEndTriggerCode {

    /**
     * No Trigger
     */
    NO_TRIGGER('0'),

    /**
     * Trigger
     */
    TRIGGER('1'),

    /**
     * Conditional Trigger (depending on price requirements)
     */
    CONDITIONAL_TRIGGER('2');

    private static final RandomEndTriggerCode[] BY_WIRE = new RandomEndTriggerCode[256];

    static {
        for (RandomEndTriggerCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RandomEndTriggerCode(char wire) {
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
    public static RandomEndTriggerCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
