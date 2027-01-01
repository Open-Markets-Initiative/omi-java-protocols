package omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.ConsolidatedPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.TextView;

/**
 * Represents the FractionalTradeCorrectionMessage message from the Output protocol.
 *
 * <p>
 * Fractional Trade Correction Message. Introduced with the Fractional Share Release on February 23, 2026.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 173;

    /**
     * Where {@link #marketCenterOriginator()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #timestamp1()} starts, from the message's start.
     */
    public static final int TIMESTAMP_1_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #timestamp2()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_OFFSET = 26;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 34;

    /**
     * Where {@link #originalTradeId()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_ID_OFFSET = 45;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalVolumeLong()} starts, from the message's start.
     */
    public static final int ORIGINAL_VOLUME_LONG_OFFSET = 61;

    /**
     * The decimal places of {@link #originalVolumeLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_VOLUME_LONG_DECIMALS = 6;

    /**
     * Where {@link #originalSaleCondition()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_OFFSET = 69;

    /**
     * Where {@link #originalTradeThroughExemptFlag()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_THROUGH_EXEMPT_FLAG_OFFSET = 73;

    /**
     * Where {@link #originalSellersSaleDays()} starts, from the message's start.
     */
    public static final int ORIGINAL_SELLERS_SALE_DAYS_OFFSET = 74;

    /**
     * Where {@link #correctedTradeId()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_ID_OFFSET = 76;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 84;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #correctedVolumeLong()} starts, from the message's start.
     */
    public static final int CORRECTED_VOLUME_LONG_OFFSET = 92;

    /**
     * The decimal places of {@link #correctedVolumeLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_VOLUME_LONG_DECIMALS = 6;

    /**
     * Where {@link #correctedSaleCondition()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_OFFSET = 100;

    /**
     * Where {@link #correctedTradeThroughExemptFlag()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_THROUGH_EXEMPT_FLAG_OFFSET = 104;

    /**
     * Where {@link #correctedSellersSaleDays()} starts, from the message's start.
     */
    public static final int CORRECTED_SELLERS_SALE_DAYS_OFFSET = 105;

    /**
     * Where {@link #consolidatedHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_OFFSET = 107;

    /**
     * The decimal places of {@link #consolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_OFFSET = 115;

    /**
     * The decimal places of {@link #consolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLastPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PRICE_OFFSET = 123;

    /**
     * The decimal places of {@link #consolidatedLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 131;

    /**
     * The decimal places of {@link #consolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #consolidatedPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PRICE_CHANGE_INDICATOR_OFFSET = 139;

    /**
     * Where {@link #consolidatedLastPriceOriginator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PRICE_ORIGINATOR_OFFSET = 140;

    /**
     * Where {@link #marketParticipantHighPrice()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_HIGH_PRICE_OFFSET = 141;

    /**
     * The decimal places of {@link #marketParticipantHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketParticipantLowPrice()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_LOW_PRICE_OFFSET = 149;

    /**
     * The decimal places of {@link #marketParticipantLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketParticipantLastPrice()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_LAST_PRICE_OFFSET = 157;

    /**
     * The decimal places of {@link #marketParticipantLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketParticipantVolume()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_VOLUME_OFFSET = 165;

    /**
     * The decimal places of {@link #marketParticipantVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_VOLUME_DECIMALS = 6;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView originalSaleConditionView = new TextView(4, (byte) ' ', false, true);

    private final TextView correctedSaleConditionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeCorrectionMessage() {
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
     * Market Center Originator
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorRaw()}
     */
    public MarketCenterOriginator marketCenterOriginator() {
        return MarketCenterOriginator.get(marketCenterOriginatorRaw());
    }

    /**
     * Market Center Originator
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp1() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_1_OFFSET);
    }

    /**
     * Participant Token
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * FINRA Timestamp, nanoseconds since Epoch. Set to 0 if from an exchange
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp2() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_2_OFFSET);
    }

    /**
     * Security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Original Trade Id of the trade being canceled
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalTradeId() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_ID_OFFSET);
    }

    /**
     * Original Trade Price, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Original Volume, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_VOLUME_LONG_DECIMALS
     */
    public long originalVolumeLong() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_VOLUME_LONG_OFFSET);
    }

    /**
     * Original Sale Condition
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalSaleCondition() {
        return originalSaleConditionView.wrap(buffer, offset + ORIGINAL_SALE_CONDITION_OFFSET);
    }

    /**
     * Original Sale Condition
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long originalSaleConditionRaw() {
        return (Codec.getIntBE(buffer, offset + ORIGINAL_SALE_CONDITION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Original Trade Through Exempt Flag
     *
     * @return the character
     */
    public char originalTradeThroughExemptFlag() {
        return (char) (buffer.getByte(offset + ORIGINAL_TRADE_THROUGH_EXEMPT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Original Seller's Sale Days
     *
     * @return the value
     */
    public int originalSellersSaleDays() {
        return Codec.getShortBE(buffer, offset + ORIGINAL_SELLERS_SALE_DAYS_OFFSET) & 0xFFFF;
    }

    /**
     * Corrected Trade Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long correctedTradeId() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_ID_OFFSET);
    }

    /**
     * Corrected Trade Price
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * Corrected Volume, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_VOLUME_LONG_DECIMALS
     */
    public long correctedVolumeLong() {
        return Codec.getLongBE(buffer, offset + CORRECTED_VOLUME_LONG_OFFSET);
    }

    /**
     * Corrected Sale Condition
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView correctedSaleCondition() {
        return correctedSaleConditionView.wrap(buffer, offset + CORRECTED_SALE_CONDITION_OFFSET);
    }

    /**
     * Corrected Sale Condition
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long correctedSaleConditionRaw() {
        return (Codec.getIntBE(buffer, offset + CORRECTED_SALE_CONDITION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corrected Trade Through Exempt Flag
     *
     * @return the character
     */
    public char correctedTradeThroughExemptFlag() {
        return (char) (buffer.getByte(offset + CORRECTED_TRADE_THROUGH_EXEMPT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Corrected Seller's Sale Days
     *
     * @return the value
     */
    public int correctedSellersSaleDays() {
        return Codec.getShortBE(buffer, offset + CORRECTED_SELLERS_SALE_DAYS_OFFSET) & 0xFFFF;
    }

    /**
     * Consolidated High Price
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_HIGH_PRICE_DECIMALS
     */
    public long consolidatedHighPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_HIGH_PRICE_OFFSET);
    }

    /**
     * Consolidated Low Price
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LOW_PRICE_DECIMALS
     */
    public long consolidatedLowPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LOW_PRICE_OFFSET);
    }

    /**
     * Consolidated Last Price
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LAST_PRICE_DECIMALS
     */
    public long consolidatedLastPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LAST_PRICE_OFFSET);
    }

    /**
     * Consolidated Volume
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_VOLUME_DECIMALS
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * Consolidated Price Change Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #consolidatedPriceChangeIndicatorRaw()}
     */
    public ConsolidatedPriceChangeIndicator consolidatedPriceChangeIndicator() {
        return ConsolidatedPriceChangeIndicator.get(consolidatedPriceChangeIndicatorRaw());
    }

    /**
     * Consolidated Price Change Indicator
     *
     * @return the value as it was sent
     */
    public char consolidatedPriceChangeIndicatorRaw() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_PRICE_CHANGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Market Center Originator for consolidated last price
     *
     * @return the character
     */
    public char consolidatedLastPriceOriginator() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_LAST_PRICE_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Market Participant High Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_PARTICIPANT_HIGH_PRICE_DECIMALS
     */
    public long marketParticipantHighPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_PARTICIPANT_HIGH_PRICE_OFFSET);
    }

    /**
     * Market Participant Low Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_PARTICIPANT_LOW_PRICE_DECIMALS
     */
    public long marketParticipantLowPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_PARTICIPANT_LOW_PRICE_OFFSET);
    }

    /**
     * Market Participant Last Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_PARTICIPANT_LAST_PRICE_DECIMALS
     */
    public long marketParticipantLastPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_PARTICIPANT_LAST_PRICE_OFFSET);
    }

    /**
     * Market Participant Volume
     *
     * @return the raw integer, the value times ten to the power of MARKET_PARTICIPANT_VOLUME_DECIMALS
     */
    public long marketParticipantVolume() {
        return Codec.getLongBE(buffer, offset + MARKET_PARTICIPANT_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginator marketCenterOriginator = marketCenterOriginator();
        if (marketCenterOriginator == null) {
            builder.append("marketCenterOriginator=").append(marketCenterOriginatorRaw());
        }
        else {
            builder.append("marketCenterOriginator=").append(marketCenterOriginator.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", timestamp1=").append(timestamp1());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", timestamp2=").append(timestamp2());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", originalTradeId=").append(Long.toUnsignedString(originalTradeId()));
        builder.append(", originalTradePrice=").append(Long.toUnsignedString(originalTradePrice()));
        builder.append(", originalVolumeLong=").append(Long.toUnsignedString(originalVolumeLong()));
        builder.append(", originalSaleCondition=").append(originalSaleCondition());
        builder.append(", originalTradeThroughExemptFlag=").append(originalTradeThroughExemptFlag());
        builder.append(", originalSellersSaleDays=").append(originalSellersSaleDays());
        builder.append(", correctedTradeId=").append(Long.toUnsignedString(correctedTradeId()));
        builder.append(", correctedTradePrice=").append(Long.toUnsignedString(correctedTradePrice()));
        builder.append(", correctedVolumeLong=").append(Long.toUnsignedString(correctedVolumeLong()));
        builder.append(", correctedSaleCondition=").append(correctedSaleCondition());
        builder.append(", correctedTradeThroughExemptFlag=").append(correctedTradeThroughExemptFlag());
        builder.append(", correctedSellersSaleDays=").append(correctedSellersSaleDays());
        builder.append(", consolidatedHighPrice=").append(Long.toUnsignedString(consolidatedHighPrice()));
        builder.append(", consolidatedLowPrice=").append(Long.toUnsignedString(consolidatedLowPrice()));
        builder.append(", consolidatedLastPrice=").append(Long.toUnsignedString(consolidatedLastPrice()));
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        ConsolidatedPriceChangeIndicator consolidatedPriceChangeIndicator = consolidatedPriceChangeIndicator();
        if (consolidatedPriceChangeIndicator == null) {
            builder.append(", consolidatedPriceChangeIndicator=").append(consolidatedPriceChangeIndicatorRaw());
        }
        else {
            builder.append(", consolidatedPriceChangeIndicator=").append(consolidatedPriceChangeIndicator.name());
        }
        builder.append(", consolidatedLastPriceOriginator=").append(consolidatedLastPriceOriginator());
        builder.append(", marketParticipantHighPrice=").append(Long.toUnsignedString(marketParticipantHighPrice()));
        builder.append(", marketParticipantLowPrice=").append(Long.toUnsignedString(marketParticipantLowPrice()));
        builder.append(", marketParticipantLastPrice=").append(Long.toUnsignedString(marketParticipantLastPrice()));
        builder.append(", marketParticipantVolume=").append(Long.toUnsignedString(marketParticipantVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
