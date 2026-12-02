package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.enums;

/**
 * multiLegModel
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultiLegModel {

    /**
     * Predefined Multileg Security.
     */
    PREDEFINED((short) 0),

    /**
     * User-Defined Multileg Security.
     */
    USER_DEFINED((short) 1),

    /**
     * multiLegModel
     */
    NO_VALUE((short) 255);

    private static final MultiLegModel[] BY_WIRE = new MultiLegModel[256];

    static {
        for (MultiLegModel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MultiLegModel(short wire) {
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
    public static MultiLegModel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
