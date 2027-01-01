package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.MarketCenterIdentifier;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.SecurityClass;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.Message;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.TextView;

/**
 * Represents the TradeCorrectionForNextSharesMessage message from the LastSale protocol.
 *
 * <p>
 * The following message is used in the event that a TRF trade transaction for a NextShares is corrected on the same business day that it is reported.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionForNextSharesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction For Next Shares Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 70;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #marketCenterIdentifier()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_IDENTIFIER_OFFSET = 8;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 17;

    /**
     * Where {@link #originalTradeControlNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_CONTROL_NUMBER_OFFSET = 18;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #originalNavPremiumDiscountAmount()} starts, from the message's start.
     */
    public static final int ORIGINAL_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET = 32;

    /**
     * The decimal places of {@link #originalNavPremiumDiscountAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #originalTradeSize()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_SIZE_OFFSET = 36;

    /**
     * Where {@link #originalSaleConditionModifier()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_MODIFIER_OFFSET = 40;

    /**
     * Where {@link #correctedTradeControlNumber()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_CONTROL_NUMBER_OFFSET = 44;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #correctedNavPremiumDiscountAmount()} starts, from the message's start.
     */
    public static final int CORRECTED_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET = 58;

    /**
     * The decimal places of {@link #correctedNavPremiumDiscountAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #correctedTradeSize()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_SIZE_OFFSET = 62;

    /**
     * Where {@link #correctedSaleConditionModifier()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_MODIFIER_OFFSET = 66;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView originalTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView originalSaleConditionModifierView = new TextView(4, (byte) ' ', false, true);

    private final TextView correctedTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView correctedSaleConditionModifierView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionForNextSharesMessage() {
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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds past midnight (US Eastern Time)
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the PSX market system that generated the trade report message.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterIdentifierRaw()}
     */
    public MarketCenterIdentifier marketCenterIdentifier() {
        return MarketCenterIdentifier.get(marketCenterIdentifierRaw());
    }

    /**
     * Denotes the PSX market system that generated the trade report message.
     *
     * @return the value as it was sent
     */
    public char marketCenterIdentifierRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the security symbol for the issue of the security for which the trade report is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue of the security for which the trade report is being generated.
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
     * Indicates the PSX system internal control number associated with the given trade transaction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalTradeControlNumber() {
        return originalTradeControlNumberView.wrap(buffer, offset + ORIGINAL_TRADE_CONTROL_NUMBER_OFFSET);
    }

    /**
     * Reported price for the transaction.
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original NAV premium or discount originally applied to the Proxy Price.
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS
     */
    public int originalNavPremiumDiscountAmount() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET);
    }

    /**
     * Reported number of shares for transaction.
     *
     * @return the value
     */
    public long originalTradeSize() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the sale condition modifiers as reported on the original trade transaction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalSaleConditionModifier() {
        return originalSaleConditionModifierView.wrap(buffer, offset + ORIGINAL_SALE_CONDITION_MODIFIER_OFFSET);
    }

    /**
     * Defines the sale condition modifiers as reported on the original trade transaction.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long originalSaleConditionModifierRaw() {
        return (Codec.getIntBE(buffer, offset + ORIGINAL_SALE_CONDITION_MODIFIER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the PSX internal control number associated with the adjusted trade transaction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView correctedTradeControlNumber() {
        return correctedTradeControlNumberView.wrap(buffer, offset + CORRECTED_TRADE_CONTROL_NUMBER_OFFSET);
    }

    /**
     * Indicates the price for the corrected trade transaction.
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the corrected NAV premium or discount originally applied to the Proxy Price.
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS
     */
    public int correctedNavPremiumDiscountAmount() {
        return Codec.getIntBE(buffer, offset + CORRECTED_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET);
    }

    /**
     * Indicates the number of shares for the corrected trade transaction.
     *
     * @return the value
     */
    public long correctedTradeSize() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the sale condition modifiers associated with the corrected trade transaction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView correctedSaleConditionModifier() {
        return correctedSaleConditionModifierView.wrap(buffer, offset + CORRECTED_SALE_CONDITION_MODIFIER_OFFSET);
    }

    /**
     * Denotes the sale condition modifiers associated with the corrected trade transaction.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long correctedSaleConditionModifierRaw() {
        return (Codec.getIntBE(buffer, offset + CORRECTED_SALE_CONDITION_MODIFIER_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        MarketCenterIdentifier marketCenterIdentifier = marketCenterIdentifier();
        if (marketCenterIdentifier == null) {
            builder.append(", marketCenterIdentifier=").append(marketCenterIdentifierRaw());
        }
        else {
            builder.append(", marketCenterIdentifier=").append(marketCenterIdentifier.name());
        }
        builder.append(", issueSymbol=").append(issueSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", originalTradeControlNumber=").append(originalTradeControlNumber());
        builder.append(", originalTradePrice=").append(originalTradePrice());
        builder.append(", originalNavPremiumDiscountAmount=").append(originalNavPremiumDiscountAmount());
        builder.append(", originalTradeSize=").append(originalTradeSize());
        builder.append(", originalSaleConditionModifier=").append(originalSaleConditionModifier());
        builder.append(", correctedTradeControlNumber=").append(correctedTradeControlNumber());
        builder.append(", correctedTradePrice=").append(correctedTradePrice());
        builder.append(", correctedNavPremiumDiscountAmount=").append(correctedNavPremiumDiscountAmount());
        builder.append(", correctedTradeSize=").append(correctedTradeSize());
        builder.append(", correctedSaleConditionModifier=").append(correctedSaleConditionModifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
