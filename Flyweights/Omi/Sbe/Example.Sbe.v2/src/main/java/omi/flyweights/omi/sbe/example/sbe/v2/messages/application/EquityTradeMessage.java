package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.AmendmentType;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.ConsolidatedHighLowLastIndicator;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.InstrumentType;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.ParticipantId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.ParticipantOpenHighLowLastIndicator;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.TradeReportingFacility;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.TradeType;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v2.types.TextView;

/**
 * Represents the EquityTradeMessage message from the Example protocol.
 *
 * <p>
 * EquityTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquityTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equity Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 152;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 28;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 32;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 40;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 41;

    /**
     * Where {@link #tradeTimestamp()} starts, from the message's start.
     */
    public static final int TRADE_TIMESTAMP_OFFSET = 49;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 57;

    /**
     * Where {@link #finraTimestamp()} starts, from the message's start.
     */
    public static final int FINRA_TIMESTAMP_OFFSET = 65;

    /**
     * Where {@link #originalTradeTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_TIMESTAMP_OFFSET = 73;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 81;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 89;

    /**
     * The decimal places of {@link #tradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #saleConditions()} starts, from the message's start.
     */
    public static final int SALE_CONDITIONS_OFFSET = 97;

    /**
     * Where {@link #consolidatedHighLowLastIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_LOW_LAST_INDICATOR_OFFSET = 101;

    /**
     * Where {@link #participantOpenHighLowLastIndicator()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OPEN_HIGH_LOW_LAST_INDICATOR_OFFSET = 102;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 103;

    /**
     * Where {@link #tradeThroughExempt()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_OFFSET = 104;

    /**
     * Where {@link #shortSaleRestriction()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_OFFSET = 105;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 106;

    /**
     * Where {@link #heldTradeIndicator()} starts, from the message's start.
     */
    public static final int HELD_TRADE_INDICATOR_OFFSET = 107;

    /**
     * Where {@link #stopStockIndicator()} starts, from the message's start.
     */
    public static final int STOP_STOCK_INDICATOR_OFFSET = 108;

    /**
     * Where {@link #sellersSaleDays()} starts, from the message's start.
     */
    public static final int SELLERS_SALE_DAYS_OFFSET = 109;

    /**
     * Where {@link #tradeReportingFacility()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_OFFSET = 110;

    /**
     * Where {@link #amendmentType()} starts, from the message's start.
     */
    public static final int AMENDMENT_TYPE_OFFSET = 111;

    /**
     * Where {@link #originalTradeId()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_ID_OFFSET = 112;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 120;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #originalTradeVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_VOLUME_OFFSET = 128;

    /**
     * The decimal places of {@link #originalTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #originalSaleConditions()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITIONS_OFFSET = 136;

    /**
     * Where {@link #originalTradeThroughExempt()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_THROUGH_EXEMPT_OFFSET = 140;

    /**
     * Where {@link #originalSellersSaleDays()} starts, from the message's start.
     */
    public static final int ORIGINAL_SELLERS_SALE_DAYS_OFFSET = 141;

    /**
     * Where {@link #originalStopStockIndicator()} starts, from the message's start.
     */
    public static final int ORIGINAL_STOP_STOCK_INDICATOR_OFFSET = 142;

    /**
     * Where {@link #originalShortSaleRestriction()} starts, from the message's start.
     */
    public static final int ORIGINAL_SHORT_SALE_RESTRICTION_OFFSET = 143;

    /**
     * Where {@link #originalParticipantToken()} starts, from the message's start.
     */
    public static final int ORIGINAL_PARTICIPANT_TOKEN_OFFSET = 144;

    private final TextView symbolView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView saleConditionsView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView originalSaleConditionsView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquityTradeMessage() {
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
     * instrumentId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * exchangeId
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * exchangeId
     *
     * @return the value as it was sent
     */
    public long exchangeIdRaw() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * participantId
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * participantId
     *
     * @return the value as it was sent
     */
    public long participantIdRaw() {
        return Codec.getIntLE(buffer, offset + PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradeId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * instrumentType
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * instrumentType
     *
     * @return the value as it was sent
     */
    public short instrumentTypeRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * participantToken
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongLE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * tradeTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRADE_TIMESTAMP_OFFSET);
    }

    /**
     * sipTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongLE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * finraTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long finraTimestamp() {
        return Codec.getLongLE(buffer, offset + FINRA_TIMESTAMP_OFFSET);
    }

    /**
     * originalTradeTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long originalTradeTimestamp() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_TRADE_TIMESTAMP_OFFSET);
    }

    /**
     * tradePrice
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongLE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * tradeVolume
     *
     * @return the raw integer, the value times ten to the power of TRADE_VOLUME_DECIMALS
     */
    public long tradeVolume() {
        return Codec.getLongLE(buffer, offset + TRADE_VOLUME_OFFSET);
    }

    /**
     * saleConditions
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView saleConditions() {
        return saleConditionsView.wrap(buffer, offset + SALE_CONDITIONS_OFFSET);
    }

    /**
     * consolidatedHighLowLastIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #consolidatedHighLowLastIndicatorRaw()}
     */
    public ConsolidatedHighLowLastIndicator consolidatedHighLowLastIndicator() {
        return ConsolidatedHighLowLastIndicator.get(consolidatedHighLowLastIndicatorRaw());
    }

    /**
     * consolidatedHighLowLastIndicator
     *
     * @return the value as it was sent
     */
    public char consolidatedHighLowLastIndicatorRaw() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_HIGH_LOW_LAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * participantOpenHighLowLastIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #participantOpenHighLowLastIndicatorRaw()}
     */
    public ParticipantOpenHighLowLastIndicator participantOpenHighLowLastIndicator() {
        return ParticipantOpenHighLowLastIndicator.get(participantOpenHighLowLastIndicatorRaw());
    }

    /**
     * participantOpenHighLowLastIndicator
     *
     * @return the value as it was sent
     */
    public char participantOpenHighLowLastIndicatorRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_OPEN_HIGH_LOW_LAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * tradeType
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * tradeType
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * tradeThroughExempt
     *
     * @return the value
     */
    public short tradeThroughExempt() {
        return (short) (buffer.getByte(offset + TRADE_THROUGH_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * shortSaleRestriction
     *
     * @return the value
     */
    public short shortSaleRestriction() {
        return (short) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_OFFSET) & 0xFF);
    }

    /**
     * financialStatusIndicator
     *
     * @return the value
     */
    public short financialStatusIndicator() {
        return (short) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * heldTradeIndicator
     *
     * @return the value
     */
    public short heldTradeIndicator() {
        return (short) (buffer.getByte(offset + HELD_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * stopStockIndicator
     *
     * @return the value
     */
    public short stopStockIndicator() {
        return (short) (buffer.getByte(offset + STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * sellersSaleDays
     *
     * @return the value
     */
    public short sellersSaleDays() {
        return (short) (buffer.getByte(offset + SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * tradeReportingFacility
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportingFacilityRaw()}
     */
    public TradeReportingFacility tradeReportingFacility() {
        return TradeReportingFacility.get(tradeReportingFacilityRaw());
    }

    /**
     * tradeReportingFacility
     *
     * @return the value as it was sent
     */
    public short tradeReportingFacilityRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORTING_FACILITY_OFFSET) & 0xFF);
    }

    /**
     * amendmentType
     *
     * @return the value, or null when the protocol declares none for {@link #amendmentTypeRaw()}
     */
    public AmendmentType amendmentType() {
        return AmendmentType.get(amendmentTypeRaw());
    }

    /**
     * amendmentType
     *
     * @return the value as it was sent
     */
    public short amendmentTypeRaw() {
        return (short) (buffer.getByte(offset + AMENDMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * originalTradeId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalTradeId() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_TRADE_ID_OFFSET);
    }

    /**
     * originalTradePrice
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * originalTradeVolume
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_VOLUME_DECIMALS
     */
    public long originalTradeVolume() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_TRADE_VOLUME_OFFSET);
    }

    /**
     * originalSaleConditions
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalSaleConditions() {
        return originalSaleConditionsView.wrap(buffer, offset + ORIGINAL_SALE_CONDITIONS_OFFSET);
    }

    /**
     * originalTradeThroughExempt
     *
     * @return the value
     */
    public short originalTradeThroughExempt() {
        return (short) (buffer.getByte(offset + ORIGINAL_TRADE_THROUGH_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * originalSellersSaleDays
     *
     * @return the value
     */
    public short originalSellersSaleDays() {
        return (short) (buffer.getByte(offset + ORIGINAL_SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * originalStopStockIndicator
     *
     * @return the value
     */
    public short originalStopStockIndicator() {
        return (short) (buffer.getByte(offset + ORIGINAL_STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * originalShortSaleRestriction
     *
     * @return the value
     */
    public short originalShortSaleRestriction() {
        return (short) (buffer.getByte(offset + ORIGINAL_SHORT_SALE_RESTRICTION_OFFSET) & 0xFF);
    }

    /**
     * originalParticipantToken
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalParticipantToken() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_PARTICIPANT_TOKEN_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(Long.toUnsignedString(instrumentId()));
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        builder.append(", symbol=").append(symbol());
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append(", participantId=").append(participantIdRaw());
        }
        else {
            builder.append(", participantId=").append(participantId.name());
        }
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", tradeTimestamp=").append(tradeTimestamp());
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", finraTimestamp=").append(finraTimestamp());
        builder.append(", originalTradeTimestamp=").append(originalTradeTimestamp());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", saleConditions=").append(saleConditions());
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
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", tradeThroughExempt=").append(tradeThroughExempt());
        builder.append(", shortSaleRestriction=").append(shortSaleRestriction());
        builder.append(", financialStatusIndicator=").append(financialStatusIndicator());
        builder.append(", heldTradeIndicator=").append(heldTradeIndicator());
        builder.append(", stopStockIndicator=").append(stopStockIndicator());
        builder.append(", sellersSaleDays=").append(sellersSaleDays());
        TradeReportingFacility tradeReportingFacility = tradeReportingFacility();
        if (tradeReportingFacility == null) {
            builder.append(", tradeReportingFacility=").append(tradeReportingFacilityRaw());
        }
        else {
            builder.append(", tradeReportingFacility=").append(tradeReportingFacility.name());
        }
        AmendmentType amendmentType = amendmentType();
        if (amendmentType == null) {
            builder.append(", amendmentType=").append(amendmentTypeRaw());
        }
        else {
            builder.append(", amendmentType=").append(amendmentType.name());
        }
        builder.append(", originalTradeId=").append(Long.toUnsignedString(originalTradeId()));
        builder.append(", originalTradePrice=").append(originalTradePrice());
        builder.append(", originalTradeVolume=").append(originalTradeVolume());
        builder.append(", originalSaleConditions=").append(originalSaleConditions());
        builder.append(", originalTradeThroughExempt=").append(originalTradeThroughExempt());
        builder.append(", originalSellersSaleDays=").append(originalSellersSaleDays());
        builder.append(", originalStopStockIndicator=").append(originalStopStockIndicator());
        builder.append(", originalShortSaleRestriction=").append(originalShortSaleRestriction());
        builder.append(", originalParticipantToken=").append(Long.toUnsignedString(originalParticipantToken()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
