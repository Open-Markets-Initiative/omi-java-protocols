package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Settlement System
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementSystem {

    /**
     * Iberclear Cade
     */
    IBERCLEAR_CADE('A'),

    /**
     * Dlt Bme
     */
    DLT_BME('D'),

    /**
     * Other
     */
    OTHER('O');

    private static final SettlementSystem[] BY_WIRE = new SettlementSystem[256];

    static {
        for (SettlementSystem value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementSystem(char wire) {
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
    public static SettlementSystem get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
