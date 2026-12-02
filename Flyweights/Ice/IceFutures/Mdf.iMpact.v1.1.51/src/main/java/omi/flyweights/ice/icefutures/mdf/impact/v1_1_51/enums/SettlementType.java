package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Settlement Type: ‘0’ - financial, ‘1’ - physical
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementType {

    /**
     * Financial
     */
    FINANCIAL('0'),

    /**
     * Physical
     */
    PHYSICAL('1');

    private static final SettlementType[] BY_WIRE = new SettlementType[256];

    static {
        for (SettlementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementType(char wire) {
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
    public static SettlementType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
