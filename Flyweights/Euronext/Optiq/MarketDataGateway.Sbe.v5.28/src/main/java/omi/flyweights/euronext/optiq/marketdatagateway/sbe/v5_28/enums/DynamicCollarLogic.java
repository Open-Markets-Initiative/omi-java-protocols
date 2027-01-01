package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums;

/**
 * dynamicCollarLogic
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DynamicCollarLogic {

    /**
     * Not_Active
     */
    NOT_ACTIVE((short) 0),

    /**
     * No_Halt_with_Reject
     */
    NO_HALT_WITH_REJECT((short) 2),

    /**
     * Halt_with_Acceptation
     */
    HALT_WITH_ACCEPTATION((short) 3),

    /**
     * dynamicCollarLogic
     */
    NO_VALUE((short) 255);

    private static final DynamicCollarLogic[] BY_WIRE = new DynamicCollarLogic[256];

    static {
        for (DynamicCollarLogic value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DynamicCollarLogic(short wire) {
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
    public static DynamicCollarLogic get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
