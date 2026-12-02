package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Bolsa code (Madrid, Barcelona, Bilbao, Valencia)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BolsaCode {

    /**
     * Valencia
     */
    VALENCIA('3'),

    /**
     * Barcelona
     */
    BARCELONA('4'),

    /**
     * Bilbao
     */
    BILBAO('5'),

    /**
     * Madrid
     */
    MADRID('6');

    private static final BolsaCode[] BY_WIRE = new BolsaCode[256];

    static {
        for (BolsaCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BolsaCode(char wire) {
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
    public static BolsaCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
