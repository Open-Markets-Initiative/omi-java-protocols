package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * Rights Execution_Type Code A: American E: European Z: Others.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RightsExecutionTypeCode {

    /**
     * American
     */
    AMERICAN('A'),

    /**
     * European
     */
    EUROPEAN('E'),

    /**
     * Others
     */
    OTHERS('Z');

    private static final RightsExecutionTypeCode[] BY_WIRE = new RightsExecutionTypeCode[256];

    static {
        for (RightsExecutionTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RightsExecutionTypeCode(char wire) {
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
    public static RightsExecutionTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
