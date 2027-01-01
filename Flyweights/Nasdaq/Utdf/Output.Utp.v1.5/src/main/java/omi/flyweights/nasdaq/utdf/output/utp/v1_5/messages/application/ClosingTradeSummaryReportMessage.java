package omi.flyweights.nasdaq.utdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.TradingActionIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.groups.MarketCenterClosingPriceAndVolumeSummaryEntry;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.groups.MarketCenterClosingPriceAndVolumeSummaryList;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.TextView;

/**
 * Represents the ClosingTradeSummaryReportMessage message from the Output protocol.
 *
 * <p>
 * The Closing Trade Summary Report will be disseminated three times daily
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClosingTradeSummaryReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Closing Trade Summary Report Message";

    /**
     * The least length of the message in bytes, with no Market Center Closing Price And Volume Summary entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 73;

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
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

    /**
     * Where {@link #dailyConsolidatedHighPrice()} starts, from the message's start.
     */
    public static final int DAILY_CONSOLIDATED_HIGH_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #dailyConsolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_CONSOLIDATED_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #dailyConsolidatedLowPrice()} starts, from the message's start.
     */
    public static final int DAILY_CONSOLIDATED_LOW_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #dailyConsolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_CONSOLIDATED_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #dailyConsolidatedClosingPrice()} starts, from the message's start.
     */
    public static final int DAILY_CONSOLIDATED_CLOSING_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #dailyConsolidatedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_CONSOLIDATED_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 61;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 62;

    /**
     * The decimal places of {@link #consolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #tradingActionIndicator()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #numberOfMarketCenterSummaries()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MARKET_CENTER_SUMMARIES_OFFSET = 71;

    /**
     * Where {@link #marketCenterClosingPriceAndVolumeSummary()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_CLOSING_PRICE_AND_VOLUME_SUMMARY_OFFSET = 73;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final MarketCenterClosingPriceAndVolumeSummaryList marketCenterClosingPriceAndVolumeSummaryList = new MarketCenterClosingPriceAndVolumeSummaryList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClosingTradeSummaryReportMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Market Center Closing Price And Volume Summary entries as {@link #numberOfMarketCenterSummaries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MARKET_CENTER_CLOSING_PRICE_AND_VOLUME_SUMMARY_OFFSET + (long) numberOfMarketCenterSummaries() * MarketCenterClosingPriceAndVolumeSummaryEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Daily Consolidated High Price
     *
     * @return the raw integer, the value times ten to the power of DAILY_CONSOLIDATED_HIGH_PRICE_DECIMALS
     */
    public long dailyConsolidatedHighPrice() {
        return Codec.getLongBE(buffer, offset + DAILY_CONSOLIDATED_HIGH_PRICE_OFFSET);
    }

    /**
     * Daily Consolidated Low Price
     *
     * @return the raw integer, the value times ten to the power of DAILY_CONSOLIDATED_LOW_PRICE_DECIMALS
     */
    public long dailyConsolidatedLowPrice() {
        return Codec.getLongBE(buffer, offset + DAILY_CONSOLIDATED_LOW_PRICE_OFFSET);
    }

    /**
     * Daily Consolidated Closing Price
     *
     * @return the raw integer, the value times ten to the power of DAILY_CONSOLIDATED_CLOSING_PRICE_DECIMALS
     */
    public long dailyConsolidatedClosingPrice() {
        return Codec.getLongBE(buffer, offset + DAILY_CONSOLIDATED_CLOSING_PRICE_OFFSET);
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
     * Consolidated Volume
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_VOLUME_DECIMALS
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * Trading Action Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionIndicatorRaw()}
     */
    public TradingActionIndicator tradingActionIndicator() {
        return TradingActionIndicator.get(tradingActionIndicatorRaw());
    }

    /**
     * Trading Action Indicator
     *
     * @return the value as it was sent
     */
    public char tradingActionIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADING_ACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of Market Center Summaries
     *
     * @return the value
     */
    public int numberOfMarketCenterSummaries() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_MARKET_CENTER_SUMMARIES_OFFSET) & 0xFFFF;
    }

    /**
     * Market Center Closing Price And Volume Summary
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMarketCenterSummaries()} counts
     */
    public MarketCenterClosingPriceAndVolumeSummaryList marketCenterClosingPriceAndVolumeSummary() {
        return marketCenterClosingPriceAndVolumeSummaryList.wrap(buffer, offset + MARKET_CENTER_CLOSING_PRICE_AND_VOLUME_SUMMARY_OFFSET, numberOfMarketCenterSummaries());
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
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", dailyConsolidatedHighPrice=").append(Long.toUnsignedString(dailyConsolidatedHighPrice()));
        builder.append(", dailyConsolidatedLowPrice=").append(Long.toUnsignedString(dailyConsolidatedLowPrice()));
        builder.append(", dailyConsolidatedClosingPrice=").append(Long.toUnsignedString(dailyConsolidatedClosingPrice()));
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        TradingActionIndicator tradingActionIndicator = tradingActionIndicator();
        if (tradingActionIndicator == null) {
            builder.append(", tradingActionIndicator=").append(tradingActionIndicatorRaw());
        }
        else {
            builder.append(", tradingActionIndicator=").append(tradingActionIndicator.name());
        }
        builder.append(", numberOfMarketCenterSummaries=").append(numberOfMarketCenterSummaries());
        builder.append(", marketCenterClosingPriceAndVolumeSummary=[");
        MarketCenterClosingPriceAndVolumeSummaryList entries = marketCenterClosingPriceAndVolumeSummary();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
