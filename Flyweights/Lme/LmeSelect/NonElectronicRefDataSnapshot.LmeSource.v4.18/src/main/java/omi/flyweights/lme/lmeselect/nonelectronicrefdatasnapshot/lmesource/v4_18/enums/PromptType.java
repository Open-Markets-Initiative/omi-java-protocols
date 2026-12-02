package omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums;

/**
 * Identifies whether the prompt is a single or a rolling prompt. Not applicable for a strategy.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PromptType {

    /**
     * Single
     */
    SINGLE('S'),

    /**
     * Rolling
     */
    ROLLING('R');

    private static final PromptType[] BY_WIRE = new PromptType[256];

    static {
        for (PromptType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PromptType(char wire) {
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
    public static PromptType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
