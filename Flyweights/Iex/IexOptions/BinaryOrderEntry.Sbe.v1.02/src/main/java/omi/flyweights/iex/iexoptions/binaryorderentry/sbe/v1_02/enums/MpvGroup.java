package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * mpvGroup
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MpvGroup {

    /**
     * AllPenny
     */
    ALL_PENNY((byte) 0),

    /**
     * PennyNickel
     */
    PENNY_NICKEL((byte) 1),

    /**
     * NickelDime
     */
    NICKEL_DIME((byte) 2);

    private static final MpvGroup[] BY_WIRE = new MpvGroup[256];

    static {
        for (MpvGroup value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MpvGroup(byte wire) {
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
    public static MpvGroup get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
