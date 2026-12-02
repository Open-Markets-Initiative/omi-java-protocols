package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums;

/**
 * Restrict symbol when order repetition limit is breached, previous value kept if ?
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerRestrictSymbolOnRepeatedOrderGeneration {

    /**
     * Enabled
     */
    ENABLED('Y'),

    /**
     * Disabled
     */
    DISABLED('N'),

    /**
     * Previous Value Kept
     */
    PREVIOUS_VALUE_KEPT('?');

    private static final TriggerRestrictSymbolOnRepeatedOrderGeneration[] BY_WIRE = new TriggerRestrictSymbolOnRepeatedOrderGeneration[256];

    static {
        for (TriggerRestrictSymbolOnRepeatedOrderGeneration value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TriggerRestrictSymbolOnRepeatedOrderGeneration(char wire) {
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
    public static TriggerRestrictSymbolOnRepeatedOrderGeneration get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
