package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

/**
 * Source
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Source {

    /**
     * Changes Carried Out By The Firm Via Mei
     */
    CHANGES_CARRIED_OUT_BY_THE_FIRM_VIA_MEI('T'),

    /**
     * Changes Carried Out By The Exchange Global Default Changes Or Firm Requested Settings Applied Manually
     */
    CHANGES_CARRIED_OUT_BY_THE_EXCHANGE_GLOBAL_DEFAULT_CHANGES_OR_FIRM_REQUESTED_SETTINGS_APPLIED_MANUALLY('E');

    private static final Source[] BY_WIRE = new Source[256];

    static {
        for (Source value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Source(char wire) {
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
    public static Source get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
