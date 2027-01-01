package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * Option-embedded_Type Code 1:Call(Call) 2:Put(Put) 3:CallandPut(Call and Put)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionEmbeddedTypeCode {

    /**
     * Call(Call)
     */
    CALL('1'),

    /**
     * Put(Put)
     */
    PUT('2'),

    /**
     * Call&amp;Put(Call &amp; Put)
     */
    CALL_AND_PUT('3');

    private static final OptionEmbeddedTypeCode[] BY_WIRE = new OptionEmbeddedTypeCode[256];

    static {
        for (OptionEmbeddedTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionEmbeddedTypeCode(char wire) {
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
    public static OptionEmbeddedTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
