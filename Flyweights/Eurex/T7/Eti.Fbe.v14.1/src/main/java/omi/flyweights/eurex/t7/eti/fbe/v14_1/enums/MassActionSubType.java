package omi.flyweights.eurex.t7.eti.fbe.v14_1.enums;

/**
 * Defines the MassActionSubType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionSubType {

    /**
     * Book or cancel
     */
    BOOK_OR_CANCEL((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MassActionSubType[] BY_WIRE = new MassActionSubType[256];

    static {
        for (MassActionSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionSubType(short wire) {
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
    public static MassActionSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
