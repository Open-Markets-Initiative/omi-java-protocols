package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the FloorRoutingInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FloorRoutingInst {

    /**
     * Direct (do not attempt to process electronically) 1
     */
    DIRECT('D'),

    /**
     * Electronic only
     */
    ELECTRONIC_ONLY('E'),

    /**
     * Route to floor if unable to process electronically
     */
    ROUTE_TO_FLOOR_IF_UNABLE_TO_PROCESS_ELECTRONICALLY('X'),

    /**
     * Port level default The default value for any given port can be changed by requesting an update to the "Default FloorRoutingInst" port attribute. 1When FloorRoutingInst is D or X, RoutingInst must be set to B or R for simple orders; or B for complex instruments.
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
