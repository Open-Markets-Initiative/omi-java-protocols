package omi.flyweights.cboe.cboeeurope.latencyfeed.pitch.v1_4.enums;

/**
 * 0 (zero) = Order to Quote
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MeasurementType {

    /**
     * Order To Quote
     */
    ORDER_TO_QUOTE((short) 0);

    private static final MeasurementType[] BY_WIRE = new MeasurementType[256];

    static {
        for (MeasurementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MeasurementType(short wire) {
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
    public static MeasurementType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
