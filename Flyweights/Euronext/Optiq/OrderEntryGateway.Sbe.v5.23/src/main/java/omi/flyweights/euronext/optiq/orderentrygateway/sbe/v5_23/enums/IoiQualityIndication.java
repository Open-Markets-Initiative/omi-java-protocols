package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_23.enums;

/**
 * iOIQualityIndication
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiQualityIndication {

    /**
     * High
     */
    HIGH((short) 1),

    /**
     * Low
     */
    LOW((short) 2),

    /**
     * Medium
     */
    MEDIUM((short) 3),

    /**
     * iOIQualityIndication
     */
    NO_VALUE((short) 255);

    private static final IoiQualityIndication[] BY_WIRE = new IoiQualityIndication[256];

    static {
        for (IoiQualityIndication value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IoiQualityIndication(short wire) {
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
    public static IoiQualityIndication get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
