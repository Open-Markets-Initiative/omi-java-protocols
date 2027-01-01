package omi.flyweights.siac.cts.output.cta.v1_91.messages.application;

import omi.flyweights.siac.cts.output.cta.v1_91.enums.CancelErrorAction;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.Category2;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.Category3;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.Category4;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.LastParticipantId;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.StopStockIndicator;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.Tick;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.TradeReportingFacilityId;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.TradeThroughExemptIndicator;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Codec;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Message;
import omi.flyweights.siac.cts.output.cta.v1_91.types.TextView;

/**
 * Represents the TradeCancelErrorMessage message from the Output protocol.
 *
 * <p>
 * The Trade Cancel/Error message is used cancel or error Cta eligible securities, Local Issues or Bond information.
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
    public static final int BYTE_LENGTH = 150;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp1Seconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_1_SECONDS_OFFSET = 1;

    /**
     * Where {@link #timestamp1Nanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_1_NANOSECONDS_OFFSET = 5;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 9;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 10;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 22;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 33;

    /**
     * Where {@link #category1()} starts, from the message's start.
     */
    public static final int CATEGORY_1_OFFSET = 34;

    /**
     * Where {@link #category2()} starts, from the message's start.
     */
    public static final int CATEGORY_2_OFFSET = 35;

    /**
     * Where {@link #category3()} starts, from the message's start.
     */
    public static final int CATEGORY_3_OFFSET = 36;

    /**
     * Where {@link #category4()} starts, from the message's start.
     */
    public static final int CATEGORY_4_OFFSET = 37;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 46;

    /**
     * Where {@link #sellersSaleDays()} starts, from the message's start.
     */
    public static final int SELLERS_SALE_DAYS_OFFSET = 50;

    /**
     * Where {@link #stopStockIndicator()} starts, from the message's start.
     */
    public static final int STOP_STOCK_INDICATOR_OFFSET = 51;

    /**
     * Where {@link #tradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 52;

    /**
     * Where {@link #tradeReportingFacilityId()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_ID_OFFSET = 53;

    /**
     * Where {@link #originalParticipantReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET = 54;

    /**
     * Where {@link #timestamp2Seconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_SECONDS_OFFSET = 62;

    /**
     * Where {@link #timestamp2Nanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_NANOSECONDS_OFFSET = 66;

    /**
     * Where {@link #cancelErrorAction()} starts, from the message's start.
     */
    public static final int CANCEL_ERROR_ACTION_OFFSET = 70;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 71;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 72;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 73;

    /**
     * Where {@link #consolidatedDataPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_DATA_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 74;

    /**
     * Where {@link #consolidatedDataLastParticipantId()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_DATA_LAST_PARTICIPANT_ID_OFFSET = 78;

    /**
     * Where {@link #consolidatedDataLastPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_DATA_LAST_PRICE_OFFSET = 79;

    /**
     * The decimal places of {@link #consolidatedDataLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_DATA_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedDataHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_DATA_HIGH_PRICE_OFFSET = 87;

    /**
     * The decimal places of {@link #consolidatedDataHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_DATA_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedDataLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_DATA_LOW_PRICE_OFFSET = 95;

    /**
     * The decimal places of {@link #consolidatedDataLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_DATA_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedDataTotalVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_DATA_TOTAL_VOLUME_OFFSET = 103;

    /**
     * Where {@link #consolidatedDataTick()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_DATA_TICK_OFFSET = 111;

    /**
     * Where {@link #participantDataPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int PARTICIPANT_DATA_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 112;

    /**
     * Where {@link #participantDataLastParticipantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_DATA_LAST_PARTICIPANT_ID_OFFSET = 116;

    /**
     * Where {@link #participantDataLastPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_DATA_LAST_PRICE_OFFSET = 117;

    /**
     * The decimal places of {@link #participantDataLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_DATA_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantDataHighPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_DATA_HIGH_PRICE_OFFSET = 125;

    /**
     * The decimal places of {@link #participantDataHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_DATA_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantDataLowPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_DATA_LOW_PRICE_OFFSET = 133;

    /**
     * The decimal places of {@link #participantDataLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_DATA_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantDataTotalVolume()} starts, from the message's start.
     */
    public static final int PARTICIPANT_DATA_TOTAL_VOLUME_OFFSET = 141;

    /**
     * Where {@link #participantDataTick()} starts, from the message's start.
     */
    public static final int PARTICIPANT_DATA_TICK_OFFSET = 149;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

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
     * Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * contains the number of seconds from Epoch 1/1/1970, 00:00:00 UTC
     *
     * @return the value
     */
    public long timestamp1Seconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_1_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the time
     *
     * @return the value
     */
    public long timestamp1Nanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_1_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     *
     * @return the value
     */
    public short messageId() {
        return (short) (buffer.getByte(offset + MESSAGE_ID_OFFSET) & 0xFF);
    }

    /**
     * The Transaction Id will be populated by CQS and is Reserved for Internal Use only
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Contains the security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Settlement Type sale condition
     *
     * @return the character
     */
    public char category1() {
        return (char) (buffer.getByte(offset + CATEGORY_1_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Reason Type sale condition
     *
     * @return the value, or null when the protocol declares none for {@link #category2Raw()}
     */
    public Category2 category2() {
        return Category2.get(category2Raw());
    }

    /**
     * Denotes the Reason Type sale condition
     *
     * @return the value as it was sent
     */
    public char category2Raw() {
        return (char) (buffer.getByte(offset + CATEGORY_2_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Sequence Type sale condition
     *
     * @return the value, or null when the protocol declares none for {@link #category3Raw()}
     */
    public Category3 category3() {
        return Category3.get(category3Raw());
    }

    /**
     * Denotes the Sequence Type sale condition
     *
     * @return the value as it was sent
     */
    public char category3Raw() {
        return (char) (buffer.getByte(offset + CATEGORY_3_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Trade Detail sale condition
     *
     * @return the value, or null when the protocol declares none for {@link #category4Raw()}
     */
    public Category4 category4() {
        return Category4.get(category4Raw());
    }

    /**
     * Denotes the Trade Detail sale condition
     *
     * @return the value as it was sent
     */
    public char category4Raw() {
        return (char) (buffer.getByte(offset + CATEGORY_4_OFFSET) & 0xFF);
    }

    /**
     * The Trade Price is the monetary value of an individual share of security at the time of the trade
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Contains the total number of shares traded in a single transaction for an individual security
     *
     * @return the value
     */
    public long tradeVolume() {
        return Codec.getIntBE(buffer, offset + TRADE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies the number of days that may elapse before delivery of the security
     *
     * @return the value
     */
    public short sellersSaleDays() {
        return (short) (buffer.getByte(offset + SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * The transaction that constituted the trade-through was the execution by a trading center of an order for which, at the time of receipt of the order, the trading center had guaranteed an execution at no worse than a specified price
     *
     * @return the value, or null when the protocol declares none for {@link #stopStockIndicatorRaw()}
     */
    public StopStockIndicator stopStockIndicator() {
        return StopStockIndicator.get(stopStockIndicatorRaw());
    }

    /**
     * The transaction that constituted the trade-through was the execution by a trading center of an order for which, at the time of receipt of the order, the trading center had guaranteed an execution at no worse than a specified price
     *
     * @return the value as it was sent
     */
    public char stopStockIndicatorRaw() {
        return (char) (buffer.getByte(offset + STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611) and when used jointly with certain Sale Conditions, will more fully describe the characteristics of a particular trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptIndicatorRaw()}
     */
    public TradeThroughExemptIndicator tradeThroughExemptIndicator() {
        return TradeThroughExemptIndicator.get(tradeThroughExemptIndicatorRaw());
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611) and when used jointly with certain Sale Conditions, will more fully describe the characteristics of a particular trade
     *
     * @return the value as it was sent
     */
    public char tradeThroughExemptIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility has been formed
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportingFacilityIdRaw()}
     */
    public TradeReportingFacilityId tradeReportingFacilityId() {
        return TradeReportingFacilityId.get(tradeReportingFacilityIdRaw());
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility has been formed
     *
     * @return the value as it was sent
     */
    public char tradeReportingFacilityIdRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORTING_FACILITY_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains the Participant Reference Number of transaction to be corrected, cancelled or error
     *
     * @return the value
     */
    public long originalParticipantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * contains the number of seconds from Epoch 1/1/1970, 00:00:00 UTC
     *
     * @return the value
     */
    public long timestamp2Seconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_2_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the time
     *
     * @return the value
     */
    public long timestamp2Nanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_2_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes whether the referenced transaction is to be cancelled or error
     *
     * @return the value, or null when the protocol declares none for {@link #cancelErrorActionRaw()}
     */
    public CancelErrorAction cancelErrorAction() {
        return CancelErrorAction.get(cancelErrorActionRaw());
    }

    /**
     * Denotes whether the referenced transaction is to be cancelled or error
     *
     * @return the value as it was sent
     */
    public char cancelErrorActionRaw() {
        return (char) (buffer.getByte(offset + CANCEL_ERROR_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect for a security
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionIndicatorRaw()}
     */
    public ShortSaleRestrictionIndicator shortSaleRestrictionIndicator() {
        return ShortSaleRestrictionIndicator.get(shortSaleRestrictionIndicatorRaw());
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect for a security
     *
     * @return the value as it was sent
     */
    public char shortSaleRestrictionIndicatorRaw() {
        return (char) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Primary Listing Market of the security symbol
     *
     * @return the value, or null when the protocol declares none for {@link #primaryListingMarketParticipantIdRaw()}
     */
    public PrimaryListingMarketParticipantId primaryListingMarketParticipantId() {
        return PrimaryListingMarketParticipantId.get(primaryListingMarketParticipantIdRaw());
    }

    /**
     * Identifies the Primary Listing Market of the security symbol
     *
     * @return the value as it was sent
     */
    public char primaryListingMarketParticipantIdRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the financial status of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * Identifies the financial status of the security.
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Represents the date the security last traded
     *
     * @return the value
     */
    public long consolidatedDataPreviousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + CONSOLIDATED_DATA_PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Refer to Participant ID field description for Participant codes
     *
     * @return the value, or null when the protocol declares none for {@link #consolidatedDataLastParticipantIdRaw()}
     */
    public LastParticipantId consolidatedDataLastParticipantId() {
        return LastParticipantId.get(consolidatedDataLastParticipantIdRaw());
    }

    /**
     * Refer to Participant ID field description for Participant codes
     *
     * @return the value as it was sent
     */
    public char consolidatedDataLastParticipantIdRaw() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_DATA_LAST_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * The Last Price represents the last price for that security either on a Consolidated or an individual Participant basis at the time it is disseminated
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_DATA_LAST_PRICE_DECIMALS
     */
    public long consolidatedDataLastPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_DATA_LAST_PRICE_OFFSET);
    }

    /**
     * The High Price represents the highest price paid for a security during the trading day
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_DATA_HIGH_PRICE_DECIMALS
     */
    public long consolidatedDataHighPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_DATA_HIGH_PRICE_OFFSET);
    }

    /**
     * The Low Price represents the lowest price paid for a security during the trading day
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_DATA_LOW_PRICE_DECIMALS
     */
    public long consolidatedDataLowPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_DATA_LOW_PRICE_OFFSET);
    }

    /**
     * Contains Total Volume of shares traded in a security either on a Consolidated or an individual Participant basis at the time it is disseminated
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedDataTotalVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_DATA_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value, or null when the protocol declares none for {@link #consolidatedDataTickRaw()}
     */
    public Tick consolidatedDataTick() {
        return Tick.get(consolidatedDataTickRaw());
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value as it was sent
     */
    public char consolidatedDataTickRaw() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_DATA_TICK_OFFSET) & 0xFF);
    }

    /**
     * Represents the date the security last traded
     *
     * @return the value
     */
    public long participantDataPreviousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_DATA_PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Refer to Participant ID field description for Participant codes
     *
     * @return the value, or null when the protocol declares none for {@link #participantDataLastParticipantIdRaw()}
     */
    public LastParticipantId participantDataLastParticipantId() {
        return LastParticipantId.get(participantDataLastParticipantIdRaw());
    }

    /**
     * Refer to Participant ID field description for Participant codes
     *
     * @return the value as it was sent
     */
    public char participantDataLastParticipantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_DATA_LAST_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * The Last Price represents the last price for that security either on a Consolidated or an individual Participant basis at the time it is disseminated
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_DATA_LAST_PRICE_DECIMALS
     */
    public long participantDataLastPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_DATA_LAST_PRICE_OFFSET);
    }

    /**
     * The High Price represents the highest price paid for a security during the trading day
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_DATA_HIGH_PRICE_DECIMALS
     */
    public long participantDataHighPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_DATA_HIGH_PRICE_OFFSET);
    }

    /**
     * The Low Price represents the lowest price paid for a security during the trading day
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_DATA_LOW_PRICE_DECIMALS
     */
    public long participantDataLowPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_DATA_LOW_PRICE_OFFSET);
    }

    /**
     * Contains Total Volume of shares traded in a security either on a Consolidated or an individual Participant basis at the time it is disseminated
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantDataTotalVolume() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_DATA_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value, or null when the protocol declares none for {@link #participantDataTickRaw()}
     */
    public Tick participantDataTick() {
        return Tick.get(participantDataTickRaw());
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value as it was sent
     */
    public char participantDataTickRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_DATA_TICK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", timestamp1Seconds=").append(timestamp1Seconds());
        builder.append(", timestamp1Nanoseconds=").append(timestamp1Nanoseconds());
        builder.append(", messageId=").append(messageId());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", category1=").append(category1());
        Category2 category2 = category2();
        if (category2 == null) {
            builder.append(", category2=").append(category2Raw());
        }
        else {
            builder.append(", category2=").append(category2.name());
        }
        Category3 category3 = category3();
        if (category3 == null) {
            builder.append(", category3=").append(category3Raw());
        }
        else {
            builder.append(", category3=").append(category3.name());
        }
        Category4 category4 = category4();
        if (category4 == null) {
            builder.append(", category4=").append(category4Raw());
        }
        else {
            builder.append(", category4=").append(category4.name());
        }
        builder.append(", tradePrice=").append(Long.toUnsignedString(tradePrice()));
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", sellersSaleDays=").append(sellersSaleDays());
        StopStockIndicator stopStockIndicator = stopStockIndicator();
        if (stopStockIndicator == null) {
            builder.append(", stopStockIndicator=").append(stopStockIndicatorRaw());
        }
        else {
            builder.append(", stopStockIndicator=").append(stopStockIndicator.name());
        }
        TradeThroughExemptIndicator tradeThroughExemptIndicator = tradeThroughExemptIndicator();
        if (tradeThroughExemptIndicator == null) {
            builder.append(", tradeThroughExemptIndicator=").append(tradeThroughExemptIndicatorRaw());
        }
        else {
            builder.append(", tradeThroughExemptIndicator=").append(tradeThroughExemptIndicator.name());
        }
        TradeReportingFacilityId tradeReportingFacilityId = tradeReportingFacilityId();
        if (tradeReportingFacilityId == null) {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityIdRaw());
        }
        else {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityId.name());
        }
        builder.append(", originalParticipantReferenceNumber=").append(originalParticipantReferenceNumber());
        builder.append(", timestamp2Seconds=").append(timestamp2Seconds());
        builder.append(", timestamp2Nanoseconds=").append(timestamp2Nanoseconds());
        CancelErrorAction cancelErrorAction = cancelErrorAction();
        if (cancelErrorAction == null) {
            builder.append(", cancelErrorAction=").append(cancelErrorActionRaw());
        }
        else {
            builder.append(", cancelErrorAction=").append(cancelErrorAction.name());
        }
        ShortSaleRestrictionIndicator shortSaleRestrictionIndicator = shortSaleRestrictionIndicator();
        if (shortSaleRestrictionIndicator == null) {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicatorRaw());
        }
        else {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicator.name());
        }
        PrimaryListingMarketParticipantId primaryListingMarketParticipantId = primaryListingMarketParticipantId();
        if (primaryListingMarketParticipantId == null) {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantIdRaw());
        }
        else {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantId.name());
        }
        FinancialStatusIndicator financialStatusIndicator = financialStatusIndicator();
        if (financialStatusIndicator == null) {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicatorRaw());
        }
        else {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicator.name());
        }
        builder.append(", consolidatedDataPreviousClosePriceDate=").append(consolidatedDataPreviousClosePriceDate());
        LastParticipantId consolidatedDataLastParticipantId = consolidatedDataLastParticipantId();
        if (consolidatedDataLastParticipantId == null) {
            builder.append(", consolidatedDataLastParticipantId=").append(consolidatedDataLastParticipantIdRaw());
        }
        else {
            builder.append(", consolidatedDataLastParticipantId=").append(consolidatedDataLastParticipantId.name());
        }
        builder.append(", consolidatedDataLastPrice=").append(Long.toUnsignedString(consolidatedDataLastPrice()));
        builder.append(", consolidatedDataHighPrice=").append(Long.toUnsignedString(consolidatedDataHighPrice()));
        builder.append(", consolidatedDataLowPrice=").append(Long.toUnsignedString(consolidatedDataLowPrice()));
        builder.append(", consolidatedDataTotalVolume=").append(Long.toUnsignedString(consolidatedDataTotalVolume()));
        Tick consolidatedDataTick = consolidatedDataTick();
        if (consolidatedDataTick == null) {
            builder.append(", consolidatedDataTick=").append(consolidatedDataTickRaw());
        }
        else {
            builder.append(", consolidatedDataTick=").append(consolidatedDataTick.name());
        }
        builder.append(", participantDataPreviousClosePriceDate=").append(participantDataPreviousClosePriceDate());
        LastParticipantId participantDataLastParticipantId = participantDataLastParticipantId();
        if (participantDataLastParticipantId == null) {
            builder.append(", participantDataLastParticipantId=").append(participantDataLastParticipantIdRaw());
        }
        else {
            builder.append(", participantDataLastParticipantId=").append(participantDataLastParticipantId.name());
        }
        builder.append(", participantDataLastPrice=").append(Long.toUnsignedString(participantDataLastPrice()));
        builder.append(", participantDataHighPrice=").append(Long.toUnsignedString(participantDataHighPrice()));
        builder.append(", participantDataLowPrice=").append(Long.toUnsignedString(participantDataLowPrice()));
        builder.append(", participantDataTotalVolume=").append(Long.toUnsignedString(participantDataTotalVolume()));
        Tick participantDataTick = participantDataTick();
        if (participantDataTick == null) {
            builder.append(", participantDataTick=").append(participantDataTickRaw());
        }
        else {
            builder.append(", participantDataTick=").append(participantDataTick.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
