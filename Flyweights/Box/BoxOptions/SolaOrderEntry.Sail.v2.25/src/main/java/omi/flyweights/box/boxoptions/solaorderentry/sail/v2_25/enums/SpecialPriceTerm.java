package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialPriceTerm {

    /**
     * Solicitation Auction
     */
    SOLICITATION_AUCTION('B'),

    /**
     * Facilitation Auction
     */
    FACILITATION_AUCTION('C'),

    /**
     * Regular Pip
     */
    REGULAR_PIP('G'),

    /**
     * Customer Cross Order Or Qualified Contingent Cross Order
     */
    CUSTOMER_CROSS_ORDER_OR_QUALIFIED_CONTINGENT_CROSS_ORDER('X'),

    /**
     * Directed Order
     */
    DIRECTED_ORDER('O'),

    /**
     * Preferenced Order
     */
    PREFERENCED_ORDER('P'),

    /**
     * Floor Trade
     */
    FLOOR_TRADE('R'),

    /**
     * Indication Of Interest
     */
    INDICATION_OF_INTEREST('A');

    private static final SpecialPriceTerm[] BY_WIRE = new SpecialPriceTerm[256];

    static {
        for (SpecialPriceTerm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialPriceTerm(char wire) {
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
    public static SpecialPriceTerm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
