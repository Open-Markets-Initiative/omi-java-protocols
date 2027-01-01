package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.ExtendedHoursOrSoldCode;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.OriginatingMarketCenterIdentifier;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.SettlementType;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.SpecialSaleCondition;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.TradeThroughExemption;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.TextView;

/**
 * Represents the NextSharesTradeReportMessage message from the NlsPlus protocol.
 *
 * <p>
 * Relays trade transactions for NextShares exchange traded managed funds, reported as a proxy price with the Nav offset to apply to it.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NextSharesTradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Next Shares Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #originatingMarketCenterIdentifier()} starts, from the message's start.
     */
    public static final int ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #nextSharesSymbol()} starts, from the message's start.
     */
    public static final int NEXT_SHARES_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 9;

    /**
     * Where {@link #tradeControlNumber()} starts, from the message's start.
     */
    public static final int TRADE_CONTROL_NUMBER_OFFSET = 10;

    /**
     * Where {@link #proxyPrice()} starts, from the message's start.
     */
    public static final int PROXY_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #proxyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PROXY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeSize()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_OFFSET = 24;

    /**
     * Where {@link #navOffsetAmount()} starts, from the message's start.
     */
    public static final int NAV_OFFSET_AMOUNT_OFFSET = 28;

    /**
     * The decimal places of {@link #navOffsetAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int NAV_OFFSET_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 32;

    /**
     * Where {@link #tradeThroughExemption()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPTION_OFFSET = 33;

    /**
     * Where {@link #extendedHoursOrSoldCode()} starts, from the message's start.
     */
    public static final int EXTENDED_HOURS_OR_SOLD_CODE_OFFSET = 34;

    /**
     * Where {@link #specialSaleCondition()} starts, from the message's start.
     */
    public static final int SPECIAL_SALE_CONDITION_OFFSET = 35;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 36;

    private final TextView nextSharesSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NextSharesTradeReportMessage() {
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
     * Denotes the Nasdaq market system that generated the trade report message
     *
     * @return the value, or null when the protocol declares none for {@link #originatingMarketCenterIdentifierRaw()}
     */
    public OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier() {
        return OriginatingMarketCenterIdentifier.get(originatingMarketCenterIdentifierRaw());
    }

    /**
     * Denotes the Nasdaq market system that generated the trade report message
     *
     * @return the value as it was sent
     */
    public char originatingMarketCenterIdentifierRaw() {
        return (char) (buffer.getByte(offset + ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the NextShares symbol for which the trade report is being generated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nextSharesSymbol() {
        return nextSharesSymbolView.wrap(buffer, offset + NEXT_SHARES_SYMBOL_OFFSET);
    }

    /**
     * Denotes the NextShares symbol for which the trade report is being generated
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nextSharesSymbolRaw() {
        return Codec.getLongBE(buffer, offset + NEXT_SHARES_SYMBOL_OFFSET);
    }

    /**
     * Indicates the primary listing market for the issue
     *
     * @return the value, or null when the protocol declares none for {@link #securityClassRaw()}
     */
    public SecurityClass securityClass() {
        return SecurityClass.get(securityClassRaw());
    }

    /**
     * Indicates the primary listing market for the issue
     *
     * @return the value as it was sent
     */
    public char securityClassRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CLASS_OFFSET) & 0xFF);
    }

    /**
     * Indicates the source's internal control number associated with the given trade transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeControlNumber() {
        return tradeControlNumberView.wrap(buffer, offset + TRADE_CONTROL_NUMBER_OFFSET);
    }

    /**
     * Reported proxy price for the transaction
     *
     * @return the raw integer, the value times ten to the power of PROXY_PRICE_DECIMALS
     */
    public long proxyPrice() {
        return Codec.getIntBE(buffer, offset + PROXY_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the reported number of shares on the trade transaction
     *
     * @return the value
     */
    public long tradeSize() {
        return Codec.getIntBE(buffer, offset + TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nav offset that should be applied to the Proxy Price
     *
     * @return the raw integer, the value times ten to the power of NAV_OFFSET_AMOUNT_DECIMALS
     */
    public int navOffsetAmount() {
        return Codec.getIntBE(buffer, offset + NAV_OFFSET_AMOUNT_OFFSET);
    }

    /**
     * Used for Settlement Type information
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Used for Settlement Type information
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Used for Sec Regulation Nms Trade Through Exemption codes
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptionRaw()}
     */
    public TradeThroughExemption tradeThroughExemption() {
        return TradeThroughExemption.get(tradeThroughExemptionRaw());
    }

    /**
     * Used for Sec Regulation Nms Trade Through Exemption codes
     *
     * @return the value as it was sent
     */
    public char tradeThroughExemptionRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_EXEMPTION_OFFSET) & 0xFF);
    }

    /**
     * Used for Extended Hours or Sold codes
     *
     * @return the value, or null when the protocol declares none for {@link #extendedHoursOrSoldCodeRaw()}
     */
    public ExtendedHoursOrSoldCode extendedHoursOrSoldCode() {
        return ExtendedHoursOrSoldCode.get(extendedHoursOrSoldCodeRaw());
    }

    /**
     * Used for Extended Hours or Sold codes
     *
     * @return the value as it was sent
     */
    public char extendedHoursOrSoldCodeRaw() {
        return (char) (buffer.getByte(offset + EXTENDED_HOURS_OR_SOLD_CODE_OFFSET) & 0xFF);
    }

    /**
     * Used for special sale condition codes. This field is case sensitive
     *
     * @return the value, or null when the protocol declares none for {@link #specialSaleConditionRaw()}
     */
    public SpecialSaleCondition specialSaleCondition() {
        return SpecialSaleCondition.get(specialSaleConditionRaw());
    }

    /**
     * Used for special sale condition codes. This field is case sensitive
     *
     * @return the value as it was sent
     */
    public char specialSaleConditionRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_SALE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Reflects the volume for the Issue Symbol as reported on the consolidated market data feed at the time the trade message was generated
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier = originatingMarketCenterIdentifier();
        if (originatingMarketCenterIdentifier == null) {
            builder.append("originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifierRaw());
        }
        else {
            builder.append("originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifier.name());
        }
        builder.append(", nextSharesSymbol=").append(nextSharesSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", tradeControlNumber=").append(tradeControlNumber());
        builder.append(", proxyPrice=").append(proxyPrice());
        builder.append(", tradeSize=").append(tradeSize());
        builder.append(", navOffsetAmount=").append(navOffsetAmount());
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
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
