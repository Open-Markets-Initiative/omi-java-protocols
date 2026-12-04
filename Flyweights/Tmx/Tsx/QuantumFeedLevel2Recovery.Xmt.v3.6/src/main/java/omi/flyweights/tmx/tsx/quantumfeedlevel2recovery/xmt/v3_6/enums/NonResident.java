package omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums;

/**
 * A Terms Marker Indicating That Trade Participant Is Not A Canadian Resident
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NonResident {

    /**
     * Participant Is Not A Canadian Resident
     */
    YES('Y'),

    /**
     * Participant Is A Canadian Resident
     */
    NO('N');

    private static final NonResident[] BY_WIRE = new NonResident[256];

    static {
        for (NonResident value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NonResident(char wire) {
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
    public static NonResident get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
