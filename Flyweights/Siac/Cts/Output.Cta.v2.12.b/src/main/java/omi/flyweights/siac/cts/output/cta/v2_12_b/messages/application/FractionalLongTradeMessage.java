package omi.flyweights.siac.cts.output.cta.v2_12_b.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.Category1;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.Category2;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.Category3;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.Category4;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.ConsolidatedHighLowLastIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.HeldTradeIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.ParticipantOpenHighLowLastIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.StopStockIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.TradeReportingFacilityId;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.TradeThroughExemptIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.TextView;

/**
 * Represents the FractionalLongTradeMessage message from the Output protocol.
 *
 * <p>
 * Used to report trade information for CTA eligible Equity, Local Issue or Bonds. Volume is represented as a fractional value
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalLongTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Long Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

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
     * Where {@link #fractionalTradeVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_OFFSET = 46;

    /**
     * The decimal places of {@link #fractionalTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #sellersSaleDays()} starts, from the message's start.
     */
    public static final int SELLERS_SALE_DAYS_OFFSET = 54;

    /**
     * Where {@link #stopStockIndicator()} starts, from the message's start.
     */
    public static final int STOP_STOCK_INDICATOR_OFFSET = 55;

    /**
     * Where {@link #tradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 56;

    /**
     * Where {@link #tradeReportingFacilityId()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_ID_OFFSET = 57;

    /**
     * Where {@link #timestamp2Seconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_SECONDS_OFFSET = 58;

    /**
     * Where {@link #timestamp2Nanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_NANOSECONDS_OFFSET = 62;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 66;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 67;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 68;

    /**
     * Where {@link #heldTradeIndicator()} starts, from the message's start.
     */
    public static final int HELD_TRADE_INDICATOR_OFFSET = 69;

    /**
     * Where {@link #consolidatedHighLowLastIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_LOW_LAST_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #participantOpenHighLowLastIndicator()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OPEN_HIGH_LOW_LAST_INDICATOR_OFFSET = 71;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalLongTradeMessage() {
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
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains The Number Seconds From Epoch 111970000000 Utc
     *
     * @return the value
     */
    public long timestamp1Seconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_1_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nanosecond Portion Of The Time Currently Rounded To The Nearest Microsecond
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
     * Identifies the transaction
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the Participant Reference Number
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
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
     * Contains The Number Seconds From Epoch 111970000000 Utc
     *
     * @return the value
     */
    public long timestamp2Seconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_2_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nanosecond Portion Of The Time Currently Rounded To The Nearest Microsecond
     *
     * @return the value
     */
    public long timestamp2Nanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_2_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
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
     * Reflects whether a held trade qualifies for the Participant or Consolidated Last Price at the time it is disseminated
     *
     * @return the value, or null when the protocol declares none for {@link #heldTradeIndicatorRaw()}
     */
    public HeldTradeIndicator heldTradeIndicator() {
        return HeldTradeIndicator.get(heldTradeIndicatorRaw());
    }

    /**
     * Reflects whether a held trade qualifies for the Participant or Consolidated Last Price at the time it is disseminated
     *
     * @return the value as it was sent
     */
    public char heldTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + HELD_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Consolidated High/Low/Last Price applicable to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #consolidatedHighLowLastIndicatorRaw()}
     */
    public ConsolidatedHighLowLastIndicator consolidatedHighLowLastIndicator() {
        return ConsolidatedHighLowLastIndicator.get(consolidatedHighLowLastIndicatorRaw());
    }

    /**
     * Identifies the Consolidated High/Low/Last Price applicable to the trade
     *
     * @return the value as it was sent
     */
    public char consolidatedHighLowLastIndicatorRaw() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_HIGH_LOW_LAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Participant Open/High/Low/Last applicable to the transaction
     *
     * @return the value, or null when the protocol declares none for {@link #participantOpenHighLowLastIndicatorRaw()}
     */
    public ParticipantOpenHighLowLastIndicator participantOpenHighLowLastIndicator() {
        return ParticipantOpenHighLowLastIndicator.get(participantOpenHighLowLastIndicatorRaw());
    }

    /**
     * Identifies the Participant Open/High/Low/Last applicable to the transaction
     *
     * @return the value as it was sent
     */
    public char participantOpenHighLowLastIndicatorRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_OPEN_HIGH_LOW_LAST_INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", timestamp2Seconds=").append(timestamp2Seconds());
        builder.append(", timestamp2Nanoseconds=").append(timestamp2Nanoseconds());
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
        HeldTradeIndicator heldTradeIndicator = heldTradeIndicator();
        if (heldTradeIndicator == null) {
            builder.append(", heldTradeIndicator=").append(heldTradeIndicatorRaw());
        }
        else {
            builder.append(", heldTradeIndicator=").append(heldTradeIndicator.name());
        }
        ConsolidatedHighLowLastIndicator consolidatedHighLowLastIndicator = consolidatedHighLowLastIndicator();
        if (consolidatedHighLowLastIndicator == null) {
            builder.append(", consolidatedHighLowLastIndicator=").append(consolidatedHighLowLastIndicatorRaw());
        }
        else {
            builder.append(", consolidatedHighLowLastIndicator=").append(consolidatedHighLowLastIndicator.name());
        }
        ParticipantOpenHighLowLastIndicator participantOpenHighLowLastIndicator = participantOpenHighLowLastIndicator();
        if (participantOpenHighLowLastIndicator == null) {
            builder.append(", participantOpenHighLowLastIndicator=").append(participantOpenHighLowLastIndicatorRaw());
        }
        else {
            builder.append(", participantOpenHighLowLastIndicator=").append(participantOpenHighLowLastIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
