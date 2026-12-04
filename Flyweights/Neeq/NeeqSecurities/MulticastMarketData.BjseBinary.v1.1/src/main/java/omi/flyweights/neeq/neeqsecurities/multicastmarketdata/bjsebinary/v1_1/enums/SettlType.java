package omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

/**
 * Settlement method
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlType {

    /**
     * Trade by trade gross settlement
     */
    GROSS('1'),

    /**
     * Multilateral Net
     */
    MULTILATERAL_NET('2');

    private static final SettlType[] BY_WIRE = new SettlType[256];

    static {
        for (SettlType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlType(char wire) {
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
    public static SettlType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
