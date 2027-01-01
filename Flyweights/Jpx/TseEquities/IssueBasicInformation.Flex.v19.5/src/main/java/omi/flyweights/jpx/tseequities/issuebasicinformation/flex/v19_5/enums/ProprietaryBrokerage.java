package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the prohibited ordering for the proprietary / brokerage classification of a new order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProprietaryBrokerage {

    /**
     * Only Proprietary Order Is Prohibited
     */
    ONLY_PROPRIETARY_ORDER_IS_PROHIBITED('1'),

    /**
     * Both Proprietary And Brokerage Orders Are Prohibited
     */
    BOTH_PROPRIETARY_AND_BROKERAGE_ORDERS_ARE_PROHIBITED('2'),

    /**
     * Nothing is prohibited for this type of order.
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final ProprietaryBrokerage[] BY_WIRE = new ProprietaryBrokerage[256];

    static {
        for (ProprietaryBrokerage value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProprietaryBrokerage(char wire) {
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
    public static ProprietaryBrokerage get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
