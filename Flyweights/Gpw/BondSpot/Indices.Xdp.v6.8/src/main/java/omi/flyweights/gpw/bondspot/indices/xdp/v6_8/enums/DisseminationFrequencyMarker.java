package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * One letter marker determining, whether the information on index value will be published in the next message at a particular level
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisseminationFrequencyMarker {

    /**
     * When The Message At A Particular Level Is Published Regularly At The Session
     */
    WHEN_THE_MESSAGE_AT_A_PARTICULAR_LEVEL_IS_PUBLISHED_REGULARLY_AT_THE_SESSION('0'),

    /**
     * When The Message At A Particular Level Is Published At The Session On A One Time Basis
     */
    WHEN_THE_MESSAGE_AT_A_PARTICULAR_LEVEL_IS_PUBLISHED_AT_THE_SESSION_ON_A_ONE_TIME_BASIS('1');

    private static final DisseminationFrequencyMarker[] BY_WIRE = new DisseminationFrequencyMarker[256];

    static {
        for (DisseminationFrequencyMarker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisseminationFrequencyMarker(char wire) {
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
    public static DisseminationFrequencyMarker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
