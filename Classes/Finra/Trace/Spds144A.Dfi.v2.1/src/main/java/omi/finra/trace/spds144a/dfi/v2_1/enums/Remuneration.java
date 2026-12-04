package omi.finra.trace.spds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Identifies if the reported trade price includes remuneration
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Remuneration {

    /**
     * Commission Is Included In The Price
     */
    COMMISSION_IS_INCLUDED_IN_THE_PRICE('C', "Commission Is Included In The Price"),

    /**
     * A Markup Or Markdown Is Included In The Price
     */
    A_MARKUP_OR_MARKDOWN_IS_INCLUDED_IN_THE_PRICE('M', "A Markup Or Markdown Is Included In The Price"),

    /**
     * No Commission Or Markup Markdown Is Included In The Price
     */
    NO_COMMISSION_OR_MARKUP_MARKDOWN_IS_INCLUDED_IN_THE_PRICE('N', "No Commission Or Markup Markdown Is Included In The Price"),

    /**
     * No Value Assigned On Inter Dealer Trades
     */
    NO_VALUE_ASSIGNED_ON_INTER_DEALER_TRADES(' ', "No Value Assigned On Inter Dealer Trades");

    private final char wire;

    private final String description;

    Remuneration(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<Remuneration> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(COMMISSION_IS_INCLUDED_IN_THE_PRICE);
            case 'M' -> Optional.of(A_MARKUP_OR_MARKDOWN_IS_INCLUDED_IN_THE_PRICE);
            case 'N' -> Optional.of(NO_COMMISSION_OR_MARKUP_MARKDOWN_IS_INCLUDED_IN_THE_PRICE);
            case ' ' -> Optional.of(NO_VALUE_ASSIGNED_ON_INTER_DEALER_TRADES);
            default -> Optional.empty();
        };
    }
}
