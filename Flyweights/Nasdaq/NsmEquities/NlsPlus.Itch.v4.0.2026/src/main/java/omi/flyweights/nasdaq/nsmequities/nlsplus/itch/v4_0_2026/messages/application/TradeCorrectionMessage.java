package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.enums.OriginatingMarketCenterIdentifier;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Message;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the NlsPlus protocol.
 *
 * <p>
 * The following message is used in the event that a trade transaction is corrected on the same business day that it is reported.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 94;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #clientTimestamp()} starts, from the message's start.
     */
    public static final int CLIENT_TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #originatingMarketCenterIdentifier()} starts, from the message's start.
     */
    public static final int ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET = 16;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 17;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 25;

    /**
     * Where {@link #originalTradeControlNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_CONTROL_NUMBER_OFFSET = 26;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #originalTradeSize()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_SIZE_OFFSET = 44;

    /**
     * The decimal places of {@link #originalTradeSize()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_SIZE_DECIMALS = 6;

    /**
     * Where {@link #originalSaleConditionModifier()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_MODIFIER_OFFSET = 52;

    /**
     * Where {@link #correctedTradeControlNumber()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_CONTROL_NUMBER_OFFSET = 56;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 66;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #correctedTradeSize()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_SIZE_OFFSET = 74;

    /**
     * The decimal places of {@link #correctedTradeSize()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_SIZE_DECIMALS = 6;

    /**
     * Where {@link #correctedSaleConditionModifier()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_MODIFIER_OFFSET = 82;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 86;

    /**
     * The decimal places of {@link #consolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_VOLUME_DECIMALS = 6;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView originalTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView originalSaleConditionModifierView = new TextView(4, (byte) ' ', false, true);

    private final TextView correctedTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView correctedSaleConditionModifierView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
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
     * Timestamp
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * TRF Reported timestamp. Set to 0 for non-TRF trades.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clientTimestamp() {
        return Codec.getLongBE(buffer, offset + CLIENT_TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the Nasdaq market system that generated the trade report message.
     *
     * @return the value, or null when the protocol declares none for {@link #originatingMarketCenterIdentifierRaw()}
     */
    public OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier() {
        return OriginatingMarketCenterIdentifier.get(originatingMarketCenterIdentifierRaw());
    }

    /**
     * Denotes the Nasdaq market system that generated the trade report message.
     *
     * @return the value as it was sent
     */
    public char originatingMarketCenterIdentifierRaw() {
        return (char) (buffer.getByte(offset + ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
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
     * Indicates the source's internal control number associated with the given trade transaction.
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
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Reported number of shares for transaction.
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_SIZE_DECIMALS
     */
    public long originalTradeSize() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_SIZE_OFFSET);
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
     * Indicates the Nasdaq internal control number associated with the adjusted trade transaction.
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
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * Indicates the number of shares for the corrected trade transaction.
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_SIZE_DECIMALS
     */
    public long correctedTradeSize() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_SIZE_OFFSET);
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

    /**
     * Reflects the volume for the Issue Symbol as reported on the consolidated market data feed at the time that the trade message was generated.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_VOLUME_DECIMALS
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", clientTimestamp=").append(Long.toUnsignedString(clientTimestamp()));
        OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier = originatingMarketCenterIdentifier();
        if (originatingMarketCenterIdentifier == null) {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifierRaw());
        }
        else {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifier.name());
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
        builder.append(", originalTradePrice=").append(Long.toUnsignedString(originalTradePrice()));
        builder.append(", originalTradeSize=").append(Long.toUnsignedString(originalTradeSize()));
        builder.append(", originalSaleConditionModifier=").append(originalSaleConditionModifier());
        builder.append(", correctedTradeControlNumber=").append(correctedTradeControlNumber());
        builder.append(", correctedTradePrice=").append(Long.toUnsignedString(correctedTradePrice()));
        builder.append(", correctedTradeSize=").append(Long.toUnsignedString(correctedTradeSize()));
        builder.append(", correctedSaleConditionModifier=").append(correctedSaleConditionModifier());
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
