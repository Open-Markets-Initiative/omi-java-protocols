package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums;

/**
 * When a company implements a right/bonus issue or an issue is suspended in the long-term, such issue will use an opening price as a base price instead of closing price. Y/N refers to yes/no to this dec.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice[] BY_WIRE = new TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice[256];

    static {
        for (TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice(char wire) {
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
    public static TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
