package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.enums;

/**
 * Modify Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ModifyReasonCode {

    /**
     * Change Lost Position In Book
     */
    CHANGE_LOST_POSITION_IN_BOOK((short) 5),

    /**
     * Routed Keep Position In Book
     */
    ROUTED_KEEP_POSITION_IN_BOOK((short) 6),

    /**
     * Modify Fill Keep Position
     */
    MODIFY_FILL_KEEP_POSITION((short) 7),

    /**
     * Default
     */
    DEFAULT((short) 0);

    private static final ModifyReasonCode[] BY_WIRE = new ModifyReasonCode[256];

    static {
        for (ModifyReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ModifyReasonCode(short wire) {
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
    public static ModifyReasonCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
