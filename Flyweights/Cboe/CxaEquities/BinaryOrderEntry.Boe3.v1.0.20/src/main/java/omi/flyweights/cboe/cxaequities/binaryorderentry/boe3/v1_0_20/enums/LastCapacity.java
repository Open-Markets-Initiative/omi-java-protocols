package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Capacity of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastCapacity {

    /**
     * Agent
     */
    AGENT('1'),

    /**
     * Cross As Agent
     */
    CROSS_AS_AGENT('2'),

    /**
     * Cross As Principal
     */
    CROSS_AS_PRINCIPAL('3'),

    /**
     * Principal
     */
    PRINCIPAL('4'),

    /**
     * Mixed
     */
    MIXED('5'),

    /**
     * Cross As Mixed
     */
    CROSS_AS_MIXED('6');

    private static final LastCapacity[] BY_WIRE = new LastCapacity[256];

    static {
        for (LastCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastCapacity(char wire) {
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
    public static LastCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
