package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.messages.application;

import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.enums.ExtendedHoursOrSoldCode;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.enums.MarketCenterIdentifier;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.enums.SettlementType;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.enums.SpecialSaleCondition;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.enums.TradeThroughExemption;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.types.Codec;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.types.Message;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.types.TextView;

/**
 * Represents the TradeReportMessage message from the LastSaleTrfTradesFilterView protocol.
 *
 * <p>
 * The following message is used to relay NASDAQ execution system and TRF trade transactions that are reported for the current business day. Please note that NASDAQ only reports one-side of a trade execution on the NASDAQ Last Sale (NLS) feed and other data feed products.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #marketCenterIdentifier()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 7;

    /**
     * Where {@link #tradeControlNumber()} starts, from the message's start.
     */
    public static final int TRADE_CONTROL_NUMBER_OFFSET = 8;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeSize()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_OFFSET = 28;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 37;

    /**
     * Where {@link #tradeThroughExemption()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPTION_OFFSET = 38;

    /**
     * Where {@link #extendedHoursOrSoldCode()} starts, from the message's start.
     */
    public static final int EXTENDED_HOURS_OR_SOLD_CODE_OFFSET = 39;

    /**
     * Where {@link #specialSaleCondition()} starts, from the message's start.
     */
    public static final int SPECIAL_SALE_CONDITION_OFFSET = 40;

    private final TextView issueSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView tradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportMessage() {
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
     * Denotes the NASDAQ market system that generated the trade report message.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterIdentifierRaw()}
     */
    public MarketCenterIdentifier marketCenterIdentifier() {
        return MarketCenterIdentifier.get(marketCenterIdentifierRaw());
    }

    /**
     * Denotes the NASDAQ market system that generated the trade report message.
     *
     * @return the value as it was sent
     */
    public char marketCenterIdentifierRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the NASDAQ-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the NASDAQ-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ISSUE_SYMBOL_OFFSET);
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
     * Indicates the NASDAQ internal control number associated with the given trade transaction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeControlNumber() {
        return tradeControlNumberView.wrap(buffer, offset + TRADE_CONTROL_NUMBER_OFFSET);
    }

    /**
     * Denotes the report price on the trade transaction. Price format is $$$$$$dddd.
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long tradePrice() {
        return Codec.getTextDecimal(buffer, offset + TRADE_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * Indicates the reported number of shares on the trade transaction.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeSize() {
        return Codec.getDigits(buffer, offset + TRADE_SIZE_OFFSET, 9);
    }

    /**
     * Sale Condition Modifier Level 1, used for Settlement Type information
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Sale Condition Modifier Level 1, used for Settlement Type information
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 2, used for SEC Regulation NMS Trade Through Exemption Codes
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptionRaw()}
     */
    public TradeThroughExemption tradeThroughExemption() {
        return TradeThroughExemption.get(tradeThroughExemptionRaw());
    }

    /**
     * Sale Condition Modifier Level 2, used for SEC Regulation NMS Trade Through Exemption Codes
     *
     * @return the value as it was sent
     */
    public char tradeThroughExemptionRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_EXEMPTION_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 3, used for Extended Hours or Sold Codes
     *
     * @return the value, or null when the protocol declares none for {@link #extendedHoursOrSoldCodeRaw()}
     */
    public ExtendedHoursOrSoldCode extendedHoursOrSoldCode() {
        return ExtendedHoursOrSoldCode.get(extendedHoursOrSoldCodeRaw());
    }

    /**
     * Sale Condition Modifier Level 3, used for Extended Hours or Sold Codes
     *
     * @return the value as it was sent
     */
    public char extendedHoursOrSoldCodeRaw() {
        return (char) (buffer.getByte(offset + EXTENDED_HOURS_OR_SOLD_CODE_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 4, used for special sale condition codes
     *
     * @return the value, or null when the protocol declares none for {@link #specialSaleConditionRaw()}
     */
    public SpecialSaleCondition specialSaleCondition() {
        return SpecialSaleCondition.get(specialSaleConditionRaw());
    }

    /**
     * Sale Condition Modifier Level 4, used for special sale condition codes
     *
     * @return the value as it was sent
     */
    public char specialSaleConditionRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_SALE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterIdentifier marketCenterIdentifier = marketCenterIdentifier();
        if (marketCenterIdentifier == null) {
            builder.append("marketCenterIdentifier=").append(marketCenterIdentifierRaw());
        }
        else {
            builder.append("marketCenterIdentifier=").append(marketCenterIdentifier.name());
        }
        builder.append(", issueSymbol=").append(issueSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", tradeControlNumber=").append(tradeControlNumber());
        builder.append(", tradePrice=");
        Codec.appendText(builder, buffer, offset + TRADE_PRICE_OFFSET, 10);
        builder.append(", tradeSize=");
        Codec.appendText(builder, buffer, offset + TRADE_SIZE_OFFSET, 9);
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        TradeThroughExemption tradeThroughExemption = tradeThroughExemption();
        if (tradeThroughExemption == null) {
            builder.append(", tradeThroughExemption=").append(tradeThroughExemptionRaw());
        }
        else {
            builder.append(", tradeThroughExemption=").append(tradeThroughExemption.name());
        }
        ExtendedHoursOrSoldCode extendedHoursOrSoldCode = extendedHoursOrSoldCode();
        if (extendedHoursOrSoldCode == null) {
            builder.append(", extendedHoursOrSoldCode=").append(extendedHoursOrSoldCodeRaw());
        }
        else {
            builder.append(", extendedHoursOrSoldCode=").append(extendedHoursOrSoldCode.name());
        }
        SpecialSaleCondition specialSaleCondition = specialSaleCondition();
        if (specialSaleCondition == null) {
            builder.append(", specialSaleCondition=").append(specialSaleConditionRaw());
        }
        else {
            builder.append(", specialSaleCondition=").append(specialSaleCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
