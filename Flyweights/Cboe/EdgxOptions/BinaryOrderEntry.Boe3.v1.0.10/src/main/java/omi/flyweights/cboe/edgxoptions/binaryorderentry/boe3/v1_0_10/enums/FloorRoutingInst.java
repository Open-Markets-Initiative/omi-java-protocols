package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums;

/**
 * FloorRoutingInst
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FloorRoutingInst {

    /**
     * Direct Do Not Attempt To Process Electronically
     */
    DIRECT_DO_NOT_ATTEMPT_TO_PROCESS_ELECTRONICALLY('D'),

    /**
     * Electronic Only
     */
    ELECTRONIC_ONLY('E'),

    /**
     * Route To Floor If Unable To Process Electronically
     */
    ROUTE_TO_FLOOR_IF_UNABLE_TO_PROCESS_ELECTRONICALLY('X'),

    /**
     * Port Level Default
     */
    PORT_LEVEL_DEFAULT(' ');

    private static final FloorRoutingInst[] BY_WIRE = new FloorRoutingInst[256];

    static {
        for (FloorRoutingInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FloorRoutingInst(char wire) {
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
    public static FloorRoutingInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
