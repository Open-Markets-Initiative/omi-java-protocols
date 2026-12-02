package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * iocAttribution
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum IocAttribution {

    /**
     * IncludeIOC
     */
    INCLUDE_IOC((byte) 1),

    /**
     * ExcludeIOC
     */
    EXCLUDE_IOC((byte) 2),

    /**
     * iocAttribution
     */
    NO_VALUE((byte) -128);

    private static final IocAttribution[] BY_WIRE = new IocAttribution[256];

    static {
        for (IocAttribution value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    IocAttribution(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static IocAttribution get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
