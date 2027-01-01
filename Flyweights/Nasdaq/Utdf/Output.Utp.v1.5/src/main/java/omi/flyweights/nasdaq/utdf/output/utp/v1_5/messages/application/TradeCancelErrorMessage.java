package omi.flyweights.nasdaq.utdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.ConsolidatedPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.Level1;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.Level2;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.Level3;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.TextView;

/**
 * Represents the TradeCancelErrorMessage message from the Output protocol.
 *
 * <p>
 * Used to disseminate trade cancels or errors
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 139;

    /**
     * Where {@link #messageInfoMarketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MESSAGE_INFO_MARKET_CENTER_ORIGINATOR_ID_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #participantTimestamp()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #finraTimestamp()} starts, from the message's start.
     */
    public static final int FINRA_TIMESTAMP_OFFSET = 26;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 34;

    /**
     * Where {@link #tradeCancellationType()} starts, from the message's start.
     */
    public static final int TRADE_CANCELLATION_TYPE_OFFSET = 45;

    /**
     * Where {@link #originalTradeId()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_ID_OFFSET = 46;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_VOLUME_OFFSET = 62;

    /**
     * Where {@link #level1()} starts, from the message's start.
     */
    public static final int LEVEL_1_OFFSET = 66;

    /**
     * Where {@link #level2()} starts, from the message's start.
     */
    public static final int LEVEL_2_OFFSET = 67;

    /**
     * Where {@link #level3()} starts, from the message's start.
     */
    public static final int LEVEL_3_OFFSET = 68;

    /**
     * Where {@link #level4()} starts, from the message's start.
     */
    public static final int LEVEL_4_OFFSET = 69;

    /**
     * Where {@link #originalTradeThroughExemptFlag()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_THROUGH_EXEMPT_FLAG_OFFSET = 70;

    /**
     * Where {@link #originalSellersSaleDays()} starts, from the message's start.
     */
    public static final int ORIGINAL_SELLERS_SALE_DAYS_OFFSET = 71;

    /**
     * Where {@link #consolidatedHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_OFFSET = 73;

    /**
     * The decimal places of {@link #consolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_OFFSET = 81;

    /**
     * The decimal places of {@link #consolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLastPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PRICE_OFFSET = 89;

    /**
     * The decimal places of {@link #consolidatedLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 97;

    /**
     * The decimal places of {@link #consolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #consolidatedPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PRICE_CHANGE_INDICATOR_OFFSET = 105;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 106;

    /**
     * Where {@link #marketParticipantHighPrice()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_HIGH_PRICE_OFFSET = 107;

    /**
     * The decimal places of {@link #marketParticipantHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketParticipantLowPrice()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_LOW_PRICE_OFFSET = 115;

    /**
     * The decimal places of {@link #marketParticipantLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketParticipantLastPrice()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_LAST_PRICE_OFFSET = 123;

    /**
     * The decimal places of {@link #marketParticipantLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketParticipantVolume()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_VOLUME_OFFSET = 131;

    /**
     * The decimal places of {@link #marketParticipantVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_VOLUME_DECIMALS = 6;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelErrorMessage() {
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
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #messageInfoMarketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId messageInfoMarketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(messageInfoMarketCenterOriginatorIdRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char messageInfoMarketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_INFO_MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
    }

    /**
     * Sub Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub Market Center ID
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
    public long participantTimestamp() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TIMESTAMP_OFFSET);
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
     * FINRA Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long finraTimestamp() {
        return Codec.getLongBE(buffer, offset + FINRA_TIMESTAMP_OFFSET);
    }

    /**
     * Security Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Trade Cancellation Type
     *
     * @return the character
     */
    public char tradeCancellationType() {
        return (char) (buffer.getByte(offset + TRADE_CANCELLATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Original Trade Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalTradeId() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_ID_OFFSET);
    }

    /**
     * Original Trade Price
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Original Volume
     *
     * @return the value
     */
    public long originalVolume() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement Type
     *
     * @return the value, or null when the protocol declares none for {@link #level1Raw()}
     */
    public Level1 level1() {
        return Level1.get(level1Raw());
    }

    /**
     * Settlement Type
     *
     * @return the value as it was sent
     */
    public char level1Raw() {
        return (char) (buffer.getByte(offset + LEVEL_1_OFFSET) & 0xFF);
    }

    /**
     * Reason for TT Exemption
     *
     * @return the value, or null when the protocol declares none for {@link #level2Raw()}
     */
    public Level2 level2() {
        return Level2.get(level2Raw());
    }

    /**
     * Reason for TT Exemption
     *
     * @return the value as it was sent
     */
    public char level2Raw() {
        return (char) (buffer.getByte(offset + LEVEL_2_OFFSET) & 0xFF);
    }

    /**
     * Extended Hours or Sold
     *
     * @return the value, or null when the protocol declares none for {@link #level3Raw()}
     */
    public Level3 level3() {
        return Level3.get(level3Raw());
    }

    /**
     * Extended Hours or Sold
     *
     * @return the value as it was sent
     */
    public char level3Raw() {
        return (char) (buffer.getByte(offset + LEVEL_3_OFFSET) & 0xFF);
    }

    /**
     * SRO Trade Detail
     *
     * @return the character
     */
    public char level4() {
        return (char) (buffer.getByte(offset + LEVEL_4_OFFSET) & 0xFF);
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
     * Original Seller’s Sale Days
     *
     * @return the value
     */
    public int originalSellersSaleDays() {
        return Codec.getShortBE(buffer, offset + ORIGINAL_SELLERS_SALE_DAYS_OFFSET) & 0xFFFF;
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
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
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
        MarketCenterOriginatorId messageInfoMarketCenterOriginatorId = messageInfoMarketCenterOriginatorId();
        if (messageInfoMarketCenterOriginatorId == null) {
            builder.append("messageInfoMarketCenterOriginatorId=").append(messageInfoMarketCenterOriginatorIdRaw());
        }
        else {
            builder.append("messageInfoMarketCenterOriginatorId=").append(messageInfoMarketCenterOriginatorId.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", participantTimestamp=").append(participantTimestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", finraTimestamp=").append(finraTimestamp());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", tradeCancellationType=").append(tradeCancellationType());
        builder.append(", originalTradeId=").append(Long.toUnsignedString(originalTradeId()));
        builder.append(", originalTradePrice=").append(Long.toUnsignedString(originalTradePrice()));
        builder.append(", originalVolume=").append(originalVolume());
        Level1 level1 = level1();
        if (level1 == null) {
            builder.append(", level1=").append(level1Raw());
        }
        else {
            builder.append(", level1=").append(level1.name());
        }
        Level2 level2 = level2();
        if (level2 == null) {
            builder.append(", level2=").append(level2Raw());
        }
        else {
            builder.append(", level2=").append(level2.name());
        }
        Level3 level3 = level3();
        if (level3 == null) {
            builder.append(", level3=").append(level3Raw());
        }
        else {
            builder.append(", level3=").append(level3.name());
        }
        builder.append(", level4=").append(level4());
        builder.append(", originalTradeThroughExemptFlag=").append(originalTradeThroughExemptFlag());
        builder.append(", originalSellersSaleDays=").append(originalSellersSaleDays());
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
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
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
