package omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.enums;

/**
 * Indicates if the order was initially received manually (as opposed to electronically)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ManualOrderIndicator {

    /**
     * Automated
     */
    AUTOMATED((short) 0),

    /**
     * Manual
     */
    MANUAL((short) 1);

    private static final ManualOrderIndicator[] BY_WIRE = new ManualOrderIndicator[256];

    static {
        for (ManualOrderIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ManualOrderIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ManualOrderIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
