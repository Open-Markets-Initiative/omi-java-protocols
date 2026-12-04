package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Specifies whether to apply the value in DrillThruProtection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UseDrillThruOverride {

    /**
     * Do not use the value present in DrillThruProtection
     */
    NO('N'),

    /**
     * Use the value present in DrillThruProtection
     */
    YES('Y');

    private static final UseDrillThruOverride[] BY_WIRE = new UseDrillThruOverride[256];

    static {
        for (UseDrillThruOverride value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UseDrillThruOverride(char wire) {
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
    public static UseDrillThruOverride get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
