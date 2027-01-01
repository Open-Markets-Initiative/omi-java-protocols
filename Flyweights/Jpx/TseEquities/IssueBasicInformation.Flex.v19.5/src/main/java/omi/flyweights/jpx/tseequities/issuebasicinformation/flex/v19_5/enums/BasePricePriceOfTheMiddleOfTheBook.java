package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the Base Price/Price of the Middle of the Book.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BasePricePriceOfTheMiddleOfTheBook {

    /**
     * Base Price
     */
    BASE_PRICE('1'),

    /**
     * Price Of The Middle Of The Book
     */
    PRICE_OF_THE_MIDDLE_OF_THE_BOOK('2');

    private static final BasePricePriceOfTheMiddleOfTheBook[] BY_WIRE = new BasePricePriceOfTheMiddleOfTheBook[256];

    static {
        for (BasePricePriceOfTheMiddleOfTheBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BasePricePriceOfTheMiddleOfTheBook(char wire) {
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
    public static BasePricePriceOfTheMiddleOfTheBook get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
