package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application;

import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.CorrectedExtendedHoursOrSoldCode;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.CorrectedSettlementType;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.CorrectedSpecialSaleCondition;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.CorrectedTradeThroughExemption;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.OriginalExtendedHoursOrSoldCode;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.OriginalSettlementType;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.OriginalSpecialSaleCondition;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.OriginalTradeThroughExemption;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.OriginatingMarketCenterIdentifier;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.Codec;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.Message;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.TextView;

/**
 * Represents the LongFormTradeCorrectionMessage message from the LastSaleTrfTradesFilterView protocol.
 *
 * <p>
 * The following message is used in the event that a Nasdaq trade transaction is corrected on the same business day that it is reported, only for trades that have exceeded the upper limit of a 4-byte price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongFormTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Form Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #originatingMarketCenterIdentifier()} starts, from the message's start.
     */
    public static final int ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 9;

    /**
     * Where {@link #originalTradeControlNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_CONTROL_NUMBER_OFFSET = 10;

    /**
     * Where {@link #originalTradePriceLong()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_LONG_OFFSET = 20;

    /**
     * The decimal places of {@link #originalTradePriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #originalTradeSize()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_SIZE_OFFSET = 28;

    /**
     * Where {@link #originalSettlementType()} starts, from the message's start.
     */
    public static final int ORIGINAL_SETTLEMENT_TYPE_OFFSET = 32;

    /**
     * Where {@link #originalTradeThroughExemption()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_THROUGH_EXEMPTION_OFFSET = 33;

    /**
     * Where {@link #originalExtendedHoursOrSoldCode()} starts, from the message's start.
     */
    public static final int ORIGINAL_EXTENDED_HOURS_OR_SOLD_CODE_OFFSET = 34;

    /**
     * Where {@link #originalSpecialSaleCondition()} starts, from the message's start.
     */
    public static final int ORIGINAL_SPECIAL_SALE_CONDITION_OFFSET = 35;

    /**
     * Where {@link #correctedTradeControlNumber()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_CONTROL_NUMBER_OFFSET = 36;

    /**
     * Where {@link #correctedTradePriceLong()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_LONG_OFFSET = 46;

    /**
     * The decimal places of {@link #correctedTradePriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #correctedTradeSize()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_SIZE_OFFSET = 54;

    /**
     * Where {@link #correctedSettlementType()} starts, from the message's start.
     */
    public static final int CORRECTED_SETTLEMENT_TYPE_OFFSET = 58;

    /**
     * Where {@link #correctedTradeThroughExemption()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_THROUGH_EXEMPTION_OFFSET = 59;

    /**
     * Where {@link #correctedExtendedHoursOrSoldCode()} starts, from the message's start.
     */
    public static final int CORRECTED_EXTENDED_HOURS_OR_SOLD_CODE_OFFSET = 60;

    /**
     * Where {@link #correctedSpecialSaleCondition()} starts, from the message's start.
     */
    public static final int CORRECTED_SPECIAL_SALE_CONDITION_OFFSET = 61;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView originalTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView correctedTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongFormTradeCorrectionMessage() {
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
     * Reported price for the original trade transaction.
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_LONG_DECIMALS
     */
    public long originalTradePriceLong() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_LONG_OFFSET);
    }

    /**
     * Reported number of shares for transaction.
     *
     * @return the value
     */
    public long originalTradeSize() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sale Condition Modifier Level 1, used for Settlement Type information
     *
     * @return the value, or null when the protocol declares none for {@link #originalSettlementTypeRaw()}
     */
    public OriginalSettlementType originalSettlementType() {
        return OriginalSettlementType.get(originalSettlementTypeRaw());
    }

    /**
     * Sale Condition Modifier Level 1, used for Settlement Type information
     *
     * @return the value as it was sent
     */
    public char originalSettlementTypeRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 2, used for SEC Regulation NMS Trade Through Exemption Codes
     *
     * @return the value, or null when the protocol declares none for {@link #originalTradeThroughExemptionRaw()}
     */
    public OriginalTradeThroughExemption originalTradeThroughExemption() {
        return OriginalTradeThroughExemption.get(originalTradeThroughExemptionRaw());
    }

    /**
     * Sale Condition Modifier Level 2, used for SEC Regulation NMS Trade Through Exemption Codes
     *
     * @return the value as it was sent
     */
    public char originalTradeThroughExemptionRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_TRADE_THROUGH_EXEMPTION_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 3, used for Extended Hours or Sold Codes
     *
     * @return the value, or null when the protocol declares none for {@link #originalExtendedHoursOrSoldCodeRaw()}
     */
    public OriginalExtendedHoursOrSoldCode originalExtendedHoursOrSoldCode() {
        return OriginalExtendedHoursOrSoldCode.get(originalExtendedHoursOrSoldCodeRaw());
    }

    /**
     * Sale Condition Modifier Level 3, used for Extended Hours or Sold Codes
     *
     * @return the value as it was sent
     */
    public char originalExtendedHoursOrSoldCodeRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_EXTENDED_HOURS_OR_SOLD_CODE_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 4, used for special sale condition codes
     *
     * @return the value, or null when the protocol declares none for {@link #originalSpecialSaleConditionRaw()}
     */
    public OriginalSpecialSaleCondition originalSpecialSaleCondition() {
        return OriginalSpecialSaleCondition.get(originalSpecialSaleConditionRaw());
    }

    /**
     * Sale Condition Modifier Level 4, used for special sale condition codes
     *
     * @return the value as it was sent
     */
    public char originalSpecialSaleConditionRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SPECIAL_SALE_CONDITION_OFFSET) & 0xFF);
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
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_LONG_DECIMALS
     */
    public long correctedTradePriceLong() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_LONG_OFFSET);
    }

    /**
     * Indicates the number of shares for the corrected trade transaction.
     *
     * @return the value
     */
    public long correctedTradeSize() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sale Condition Modifier Level 1, used for Settlement Type information
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSettlementTypeRaw()}
     */
    public CorrectedSettlementType correctedSettlementType() {
        return CorrectedSettlementType.get(correctedSettlementTypeRaw());
    }

    /**
     * Sale Condition Modifier Level 1, used for Settlement Type information
     *
     * @return the value as it was sent
     */
    public char correctedSettlementTypeRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 2, used for SEC Regulation NMS Trade Through Exemption Codes
     *
     * @return the value, or null when the protocol declares none for {@link #correctedTradeThroughExemptionRaw()}
     */
    public CorrectedTradeThroughExemption correctedTradeThroughExemption() {
        return CorrectedTradeThroughExemption.get(correctedTradeThroughExemptionRaw());
    }

    /**
     * Sale Condition Modifier Level 2, used for SEC Regulation NMS Trade Through Exemption Codes
     *
     * @return the value as it was sent
     */
    public char correctedTradeThroughExemptionRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_TRADE_THROUGH_EXEMPTION_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 3, used for Extended Hours or Sold Codes
     *
     * @return the value, or null when the protocol declares none for {@link #correctedExtendedHoursOrSoldCodeRaw()}
     */
    public CorrectedExtendedHoursOrSoldCode correctedExtendedHoursOrSoldCode() {
        return CorrectedExtendedHoursOrSoldCode.get(correctedExtendedHoursOrSoldCodeRaw());
    }

    /**
     * Sale Condition Modifier Level 3, used for Extended Hours or Sold Codes
     *
     * @return the value as it was sent
     */
    public char correctedExtendedHoursOrSoldCodeRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_EXTENDED_HOURS_OR_SOLD_CODE_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 4, used for special sale condition codes
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSpecialSaleConditionRaw()}
     */
    public CorrectedSpecialSaleCondition correctedSpecialSaleCondition() {
        return CorrectedSpecialSaleCondition.get(correctedSpecialSaleConditionRaw());
    }

    /**
     * Sale Condition Modifier Level 4, used for special sale condition codes
     *
     * @return the value as it was sent
     */
    public char correctedSpecialSaleConditionRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_SPECIAL_SALE_CONDITION_OFFSET) & 0xFF);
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
        builder.append(", issueSymbol=").append(issueSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", originalTradeControlNumber=").append(originalTradeControlNumber());
        builder.append(", originalTradePriceLong=").append(Long.toUnsignedString(originalTradePriceLong()));
        builder.append(", originalTradeSize=").append(originalTradeSize());
        OriginalSettlementType originalSettlementType = originalSettlementType();
        if (originalSettlementType == null) {
            builder.append(", originalSettlementType=").append(originalSettlementTypeRaw());
        }
        else {
            builder.append(", originalSettlementType=").append(originalSettlementType.name());
        }
        OriginalTradeThroughExemption originalTradeThroughExemption = originalTradeThroughExemption();
        if (originalTradeThroughExemption == null) {
            builder.append(", originalTradeThroughExemption=").append(originalTradeThroughExemptionRaw());
        }
        else {
            builder.append(", originalTradeThroughExemption=").append(originalTradeThroughExemption.name());
        }
        OriginalExtendedHoursOrSoldCode originalExtendedHoursOrSoldCode = originalExtendedHoursOrSoldCode();
        if (originalExtendedHoursOrSoldCode == null) {
            builder.append(", originalExtendedHoursOrSoldCode=").append(originalExtendedHoursOrSoldCodeRaw());
        }
        else {
            builder.append(", originalExtendedHoursOrSoldCode=").append(originalExtendedHoursOrSoldCode.name());
        }
        OriginalSpecialSaleCondition originalSpecialSaleCondition = originalSpecialSaleCondition();
        if (originalSpecialSaleCondition == null) {
            builder.append(", originalSpecialSaleCondition=").append(originalSpecialSaleConditionRaw());
        }
        else {
            builder.append(", originalSpecialSaleCondition=").append(originalSpecialSaleCondition.name());
        }
        builder.append(", correctedTradeControlNumber=").append(correctedTradeControlNumber());
        builder.append(", correctedTradePriceLong=").append(Long.toUnsignedString(correctedTradePriceLong()));
        builder.append(", correctedTradeSize=").append(correctedTradeSize());
        CorrectedSettlementType correctedSettlementType = correctedSettlementType();
        if (correctedSettlementType == null) {
            builder.append(", correctedSettlementType=").append(correctedSettlementTypeRaw());
        }
        else {
            builder.append(", correctedSettlementType=").append(correctedSettlementType.name());
        }
        CorrectedTradeThroughExemption correctedTradeThroughExemption = correctedTradeThroughExemption();
        if (correctedTradeThroughExemption == null) {
            builder.append(", correctedTradeThroughExemption=").append(correctedTradeThroughExemptionRaw());
        }
        else {
            builder.append(", correctedTradeThroughExemption=").append(correctedTradeThroughExemption.name());
        }
        CorrectedExtendedHoursOrSoldCode correctedExtendedHoursOrSoldCode = correctedExtendedHoursOrSoldCode();
        if (correctedExtendedHoursOrSoldCode == null) {
            builder.append(", correctedExtendedHoursOrSoldCode=").append(correctedExtendedHoursOrSoldCodeRaw());
        }
        else {
            builder.append(", correctedExtendedHoursOrSoldCode=").append(correctedExtendedHoursOrSoldCode.name());
        }
        CorrectedSpecialSaleCondition correctedSpecialSaleCondition = correctedSpecialSaleCondition();
        if (correctedSpecialSaleCondition == null) {
            builder.append(", correctedSpecialSaleCondition=").append(correctedSpecialSaleConditionRaw());
        }
        else {
            builder.append(", correctedSpecialSaleCondition=").append(correctedSpecialSaleCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
