package omi.flyweights.siac.cts.input.cta.v2_7_f.messages.application;

import omi.flyweights.siac.cts.input.cta.v2_7_f.enums.SaleConditionCategory;
import omi.flyweights.siac.cts.input.cta.v2_7_f.types.Codec;
import omi.flyweights.siac.cts.input.cta.v2_7_f.types.Flyweight;
import omi.flyweights.siac.cts.input.cta.v2_7_f.types.Message;
import omi.flyweights.siac.cts.input.cta.v2_7_f.types.TextView;

/**
 * Represents the FractionalShortTradeMessage message from the Input protocol.
 *
 * <p>
 * Reports trade information with fractional volume when the trade meets all criteria for the compact Short format; otherwise the Long Trade or Fractional Long Trade message is used.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalShortTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Short Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #securitySymbolShort()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_SHORT_OFFSET = 0;

    /**
     * Where {@link #saleConditionShort()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_SHORT_OFFSET = 5;

    /**
     * Where {@link #saleConditionCategory()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_CATEGORY_OFFSET = 6;

    /**
     * Where {@link #tradePriceShort()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_SHORT_OFFSET = 7;

    /**
     * The decimal places of {@link #tradePriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #fractionalTradeVolumeShort()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_SHORT_OFFSET = 9;

    /**
     * The decimal places of {@link #fractionalTradeVolumeShort()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_SHORT_DECIMALS = 6;

    private final TextView securitySymbolShortView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalShortTradeMessage() {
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
     * Left justified, space-filled. Short form security symbol used in Short Trade messages
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbolShort() {
        return securitySymbolShortView.wrap(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET);
    }

    /**
     * Left justified, space-filled. Short form security symbol used in Short Trade messages
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolShortRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET);
    }

    /**
     * Sale Condition for Short-form messages. Must belong to the Sale Condition Category given in the message
     *
     * @return the character
     */
    public char saleConditionShort() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_SHORT_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Sale Condition Category level associated with a Short Trade
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionCategoryRaw()}
     */
    public SaleConditionCategory saleConditionCategory() {
        return SaleConditionCategory.get(saleConditionCategoryRaw());
    }

    /**
     * Identifies the Sale Condition Category level associated with a Short Trade
     *
     * @return the value as it was sent
     */
    public char saleConditionCategoryRaw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Monetary value of an individual share at the time of the trade (short form). Implied 2 decimal places
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_SHORT_DECIMALS
     */
    public int tradePriceShort() {
        return Codec.getShortBE(buffer, offset + TRADE_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Total number of shares (represented in fraction) traded in a single transaction (short form). Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_TRADE_VOLUME_SHORT_DECIMALS
     */
    public long fractionalTradeVolumeShort() {
        return Codec.getIntBE(buffer, offset + FRACTIONAL_TRADE_VOLUME_SHORT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbolShort=").append(securitySymbolShort());
        builder.append(", saleConditionShort=").append(saleConditionShort());
        SaleConditionCategory saleConditionCategory = saleConditionCategory();
        if (saleConditionCategory == null) {
            builder.append(", saleConditionCategory=").append(saleConditionCategoryRaw());
        }
        else {
            builder.append(", saleConditionCategory=").append(saleConditionCategory.name());
        }
        builder.append(", tradePriceShort=").append(tradePriceShort());
        builder.append(", fractionalTradeVolumeShort=").append(fractionalTradeVolumeShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
