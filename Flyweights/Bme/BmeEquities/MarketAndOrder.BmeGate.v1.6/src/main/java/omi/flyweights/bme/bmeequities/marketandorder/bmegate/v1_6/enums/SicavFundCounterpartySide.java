package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Indicates the side of the Counterparty member in a SICAV or Mutual Fund
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SicavFundCounterpartySide {

    /**
     * Buyer
     */
    BUYER('1'),

    /**
     * Seller
     */
    SELLER('2'),

    /**
     * N/A
     */
    NOT_APPLICABLE(' ');

    private static final SicavFundCounterpartySide[] BY_WIRE = new SicavFundCounterpartySide[256];

    static {
        for (SicavFundCounterpartySide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SicavFundCounterpartySide(char wire) {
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
    public static SicavFundCounterpartySide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
