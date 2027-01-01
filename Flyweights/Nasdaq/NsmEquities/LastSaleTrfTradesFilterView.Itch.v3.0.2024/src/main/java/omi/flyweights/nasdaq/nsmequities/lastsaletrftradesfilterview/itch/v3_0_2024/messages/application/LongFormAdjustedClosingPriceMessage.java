package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application;

import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.Codec;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.Message;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.TextView;

/**
 * Represents the LongFormAdjustedClosingPriceMessage message from the LastSaleTrfTradesFilterView protocol.
 *
 * <p>
 * At the start of each trading day, Nasdaq disseminates the adjusted closing price for all active symbols in the Nasdaq system, only for securities that have exceeded the upper limit of a 4-byte price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongFormAdjustedClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Form Adjusted Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 8;

    /**
     * Where {@link #adjustedClosingPriceLong()} starts, from the message's start.
     */
    public static final int ADJUSTED_CLOSING_PRICE_LONG_OFFSET = 9;

    /**
     * The decimal places of {@link #adjustedClosingPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ADJUSTED_CLOSING_PRICE_LONG_DECIMALS = 4;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongFormAdjustedClosingPriceMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSymbolRaw() {
        return Codec.getLongBE(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #securityClassRaw()}
     */
    public SecurityClass securityClass() {
        return SecurityClass.get(securityClassRaw());
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value as it was sent
     */
    public char securityClassRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CLASS_OFFSET) & 0xFF);
    }

    /**
     * The previous trading day's official closing price adjusted for any applicable corporate actions.
     *
     * @return the raw integer, the value times ten to the power of ADJUSTED_CLOSING_PRICE_LONG_DECIMALS
     */
    public long adjustedClosingPriceLong() {
        return Codec.getLongBE(buffer, offset + ADJUSTED_CLOSING_PRICE_LONG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("issueSymbol=").append(issueSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", adjustedClosingPriceLong=").append(Long.toUnsignedString(adjustedClosingPriceLong()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
