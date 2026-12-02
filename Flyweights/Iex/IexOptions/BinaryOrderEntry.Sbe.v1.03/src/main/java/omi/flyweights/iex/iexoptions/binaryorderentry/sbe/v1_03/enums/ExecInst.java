package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * execInst
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExecInst {

    /**
     * ISO
     */
    ISO((byte) 1),

    /**
     * DoNotRoute
     */
    DO_NOT_ROUTE((byte) 2),

    /**
     * execInst
     */
    NO_VALUE((byte) -128);

    private static final ExecInst[] BY_WIRE = new ExecInst[256];

    static {
        for (ExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ExecInst(byte wire) {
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
    public static ExecInst get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
