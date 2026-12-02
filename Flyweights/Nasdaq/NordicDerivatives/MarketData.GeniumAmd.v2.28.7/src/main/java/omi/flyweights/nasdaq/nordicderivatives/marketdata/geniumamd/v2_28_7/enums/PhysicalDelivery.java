package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums;

/**
 * Defines if the order book is physically delivered. 0 = Not applicable 1 = Yes 2 = No
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PhysicalDelivery {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No
     */
    NO((short) 2);

    private static final PhysicalDelivery[] BY_WIRE = new PhysicalDelivery[256];

    static {
        for (PhysicalDelivery value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PhysicalDelivery(short wire) {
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
    public static PhysicalDelivery get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
