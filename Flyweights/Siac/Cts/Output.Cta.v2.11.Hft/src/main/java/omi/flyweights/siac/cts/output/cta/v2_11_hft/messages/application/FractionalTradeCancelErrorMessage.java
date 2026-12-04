package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.CancelErrorAction;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.Category1;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.Category2;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.Category3;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.Category4;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.StopStockIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.TradeReportingFacilityId;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.TradeThroughExemptIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.TextView;

/**
 * Represents the FractionalTradeCancelErrorMessage message from the Output protocol.
 *
 * <p>
 * Used to cancel or error CTA eligible securities, Local Issues or Bond information. Volume is represented as a fractional value
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeCancelErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Cancel Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 139;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #category1()} starts, from the message's start.
     */
    public static final int CATEGORY_1_OFFSET = 12;

    /**
     * Where {@link #category2()} starts, from the message's start.
     */
    public static final int CATEGORY_2_OFFSET = 13;

    /**
     * Where {@link #category3()} starts, from the message's start.
     */
    public static final int CATEGORY_3_OFFSET = 14;

    /**
     * Where {@link #category4()} starts, from the message's start.
     */
    public static final int CATEGORY_4_OFFSET = 15;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #fractionalTradeVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_OFFSET = 24;

    /**
     * The decimal places of {@link #fractionalTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #sellersSaleDays()} starts, from the message's start.
     */
    public static final int SELLERS_SALE_DAYS_OFFSET = 32;

    /**
     * Where {@link #stopStockIndicator()} starts, from the message's start.
     */
    public static final int STOP_STOCK_INDICATOR_OFFSET = 33;

    /**
     * Where {@link #tradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 34;

    /**
     * Where {@link #tradeReportingFacilityId()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_ID_OFFSET = 35;

    /**
     * Where {@link #originalParticipantReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET = 36;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 44;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 48;

    /**
     * Where {@link #cancelErrorAction()} starts, from the message's start.
     */
    public static final int CANCEL_ERROR_ACTION_OFFSET = 52;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 53;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 54;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 55;

    /**
     * Where {@link #consolidatedPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 56;

    /**
     * Where {@link #consolidatedLastParticipantId()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PARTICIPANT_ID_OFFSET = 60;

    /**
     * Where {@link #consolidatedLastPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PRICE_OFFSET = 61;

    /**
     * The decimal places of {@link #consolidatedLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_OFFSET = 69;

    /**
     * The decimal places of {@link #consolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_OFFSET = 77;

    /**
     * The decimal places of {@link #consolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedFractionalTotalVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_OFFSET = 85;

    /**
     * The decimal places of {@link #consolidatedFractionalTotalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #consolidatedTick()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_TICK_OFFSET = 93;

    /**
     * Where {@link #participantPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int PARTICIPANT_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 94;

    /**
     * Where {@link #participantLastPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_LAST_PRICE_OFFSET = 98;

    /**
     * The decimal places of {@link #participantLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantHighPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_HIGH_PRICE_OFFSET = 106;

    /**
     * The decimal places of {@link #participantHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantLowPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_LOW_PRICE_OFFSET = 114;

    /**
     * The decimal places of {@link #participantLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantOpenPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OPEN_PRICE_OFFSET = 122;

    /**
     * The decimal places of {@link #participantOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_OPEN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantFractionalTotalVolume()} starts, from the message's start.
     */
    public static final int PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_OFFSET = 130;

    /**
     * The decimal places of {@link #participantFractionalTotalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #participantTick()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TICK_OFFSET = 138;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeCancelErrorMessage() {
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
     * Identifies the Security Symbol. Left justified, space-filled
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
     * Settlement Type
     *
     * @return the value, or null when the protocol declares none for {@link #category1Raw()}
     */
    public Category1 category1() {
        return Category1.get(category1Raw());
    }

    /**
     * Settlement Type
     *
     * @return the value as it was sent
     */
    public char category1Raw() {
        return (char) (buffer.getByte(offset + CATEGORY_1_OFFSET) & 0xFF);
    }

    /**
     * Reason for Trade-Through Exemption / Other Reason
     *
     * @return the value, or null when the protocol declares none for {@link #category2Raw()}
     */
    public Category2 category2() {
        return Category2.get(category2Raw());
    }

    /**
     * Reason for Trade-Through Exemption / Other Reason
     *
     * @return the value as it was sent
     */
    public char category2Raw() {
        return (char) (buffer.getByte(offset + CATEGORY_2_OFFSET) & 0xFF);
    }

    /**
     * Extended Hours / Sequence Type
     *
     * @return the value, or null when the protocol declares none for {@link #category3Raw()}
     */
    public Category3 category3() {
        return Category3.get(category3Raw());
    }

    /**
     * Extended Hours / Sequence Type
     *
     * @return the value as it was sent
     */
    public char category3Raw() {
        return (char) (buffer.getByte(offset + CATEGORY_3_OFFSET) & 0xFF);
    }

    /**
     * SRO Trade Detail
     *
     * @return the value, or null when the protocol declares none for {@link #category4Raw()}
     */
    public Category4 category4() {
        return Category4.get(category4Raw());
    }

    /**
     * SRO Trade Detail
     *
     * @return the value as it was sent
     */
    public char category4Raw() {
        return (char) (buffer.getByte(offset + CATEGORY_4_OFFSET) & 0xFF);
    }

    /**
     * Represents the monetary value of an individual share of security at the time of the trade. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Contains the total number of shares which traded in a single transaction for an individual security. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_TRADE_VOLUME_DECIMALS
     */
    public long fractionalTradeVolume() {
        return Codec.getLongBE(buffer, offset + FRACTIONAL_TRADE_VOLUME_OFFSET);
    }

    /**
     * Specifies the number of days that may elapse before delivery of the security. Allowed values 2 through 60 days
     *
     * @return the value
     */
    public short sellersSaleDays() {
        return (short) (buffer.getByte(offset + SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * Identifies whether the transaction constituted a stopped order
     *
     * @return the value, or null when the protocol declares none for {@link #stopStockIndicatorRaw()}
     */
    public StopStockIndicator stopStockIndicator() {
        return StopStockIndicator.get(stopStockIndicatorRaw());
    }

    /**
     * Identifies whether the transaction constituted a stopped order
     *
     * @return the value as it was sent
     */
    public char stopStockIndicatorRaw() {
        return (char) (buffer.getByte(offset + STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611)
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptIndicatorRaw()}
     */
    public TradeThroughExemptIndicator tradeThroughExemptIndicator() {
        return TradeThroughExemptIndicator.get(tradeThroughExemptIndicatorRaw());
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611)
     *
     * @return the value as it was sent
     */
    public char tradeThroughExemptIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportingFacilityIdRaw()}
     */
    public TradeReportingFacilityId tradeReportingFacilityId() {
        return TradeReportingFacilityId.get(tradeReportingFacilityIdRaw());
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled
     *
     * @return the value as it was sent
     */
    public char tradeReportingFacilityIdRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORTING_FACILITY_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains the Participant Reference Number of transaction to be corrected, cancelled or errored
     *
     * @return the value
     */
    public long originalParticipantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Contains The Number Seconds From Epoch 111970000000 Utc
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nanosecond Portion Of The Time Currently Rounded To The Nearest Microsecond
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes whether the referenced transaction is to be cancelled or errored
     *
     * @return the value, or null when the protocol declares none for {@link #cancelErrorActionRaw()}
     */
    public CancelErrorAction cancelErrorAction() {
        return CancelErrorAction.get(cancelErrorActionRaw());
    }

    /**
     * Denotes whether the referenced transaction is to be cancelled or errored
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
     * Identifies the financial status of the security
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * Identifies the financial status of the security
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Consolidated date the security last traded. Represented in seconds since Epoch
     *
     * @return the value
     */
    public long consolidatedPreviousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + CONSOLIDATED_PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Consolidated last participant ID
     *
     * @return the character
     */
    public char consolidatedLastParticipantId() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_LAST_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Consolidated last price. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LAST_PRICE_DECIMALS
     */
    public long consolidatedLastPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LAST_PRICE_OFFSET);
    }

    /**
     * Consolidated highest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_HIGH_PRICE_DECIMALS
     */
    public long consolidatedHighPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_HIGH_PRICE_OFFSET);
    }

    /**
     * Consolidated lowest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LOW_PRICE_DECIMALS
     */
    public long consolidatedLowPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LOW_PRICE_OFFSET);
    }

    /**
     * Consolidated total volume of shares traded. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_DECIMALS
     */
    public long consolidatedFractionalTotalVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Consolidated tick direction
     *
     * @return the character
     */
    public char consolidatedTick() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_TICK_OFFSET) & 0xFF);
    }

    /**
     * Participant date the security last traded. Represented in seconds since Epoch
     *
     * @return the value
     */
    public long participantPreviousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant last price. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_LAST_PRICE_DECIMALS
     */
    public long participantLastPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_LAST_PRICE_OFFSET);
    }

    /**
     * Participant highest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_HIGH_PRICE_DECIMALS
     */
    public long participantHighPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_HIGH_PRICE_OFFSET);
    }

    /**
     * Participant lowest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_LOW_PRICE_DECIMALS
     */
    public long participantLowPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_LOW_PRICE_OFFSET);
    }

    /**
     * Participant first qualifying price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_OPEN_PRICE_DECIMALS
     */
    public long participantOpenPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_OPEN_PRICE_OFFSET);
    }

    /**
     * Participant total volume of shares traded. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_DECIMALS
     */
    public long participantFractionalTotalVolume() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Participant tick direction
     *
     * @return the character
     */
    public char participantTick() {
        return (char) (buffer.getByte(offset + PARTICIPANT_TICK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        Category1 category1 = category1();
        if (category1 == null) {
            builder.append(", category1=").append(category1Raw());
        }
        else {
            builder.append(", category1=").append(category1.name());
        }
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
        builder.append(", fractionalTradeVolume=").append(Long.toUnsignedString(fractionalTradeVolume()));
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
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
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
        builder.append(", consolidatedPreviousClosePriceDate=").append(consolidatedPreviousClosePriceDate());
        builder.append(", consolidatedLastParticipantId=").append(consolidatedLastParticipantId());
        builder.append(", consolidatedLastPrice=").append(Long.toUnsignedString(consolidatedLastPrice()));
        builder.append(", consolidatedHighPrice=").append(Long.toUnsignedString(consolidatedHighPrice()));
        builder.append(", consolidatedLowPrice=").append(Long.toUnsignedString(consolidatedLowPrice()));
        builder.append(", consolidatedFractionalTotalVolume=").append(Long.toUnsignedString(consolidatedFractionalTotalVolume()));
        builder.append(", consolidatedTick=").append(consolidatedTick());
        builder.append(", participantPreviousClosePriceDate=").append(participantPreviousClosePriceDate());
        builder.append(", participantLastPrice=").append(Long.toUnsignedString(participantLastPrice()));
        builder.append(", participantHighPrice=").append(Long.toUnsignedString(participantHighPrice()));
        builder.append(", participantLowPrice=").append(Long.toUnsignedString(participantLowPrice()));
        builder.append(", participantOpenPrice=").append(Long.toUnsignedString(participantOpenPrice()));
        builder.append(", participantFractionalTotalVolume=").append(Long.toUnsignedString(participantFractionalTotalVolume()));
        builder.append(", participantTick=").append(participantTick());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
