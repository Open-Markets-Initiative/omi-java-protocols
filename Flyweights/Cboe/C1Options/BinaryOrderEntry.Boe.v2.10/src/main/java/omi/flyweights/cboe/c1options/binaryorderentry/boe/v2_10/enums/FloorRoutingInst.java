package omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums;

/**
 * Defines the FloorRoutingInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FloorRoutingInst {

    /**
     * Direct
     */
    DIRECT('D'),

    /**
     * Electronic Only
     */
    ELECTRONIC_ONLY('E'),

    /**
     * Route To Floor If Not Electronic
     */
    ROUTE_TO_FLOOR_IF_NOT_ELECTRONIC('X');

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
