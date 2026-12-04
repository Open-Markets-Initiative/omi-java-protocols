package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

/**
 * Locate requirement indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LocateReqdU {

    /**
     * No locate required
     */
    NO_LOCATE_REQD((short) 0);

    private static final LocateReqdU[] BY_WIRE = new LocateReqdU[256];

    static {
        for (LocateReqdU value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LocateReqdU(short wire) {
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
    public static LocateReqdU get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
