package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.CorrectedExtendedHoursOrSoldCode;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.CorrectedSettlementType;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.CorrectedSpecialSaleCondition;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.CorrectedTradeThroughExemption;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.MarketCenter;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.OriginalExtendedHoursOrSoldCode;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.OriginalSettlementType;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.OriginalSpecialSaleCondition;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.OriginalTradeThroughExemption;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.TextView;

/**
 * Represents the NextSharesTradeCorrectionMessage message from the NlsPlus protocol.
 *
 * <p>
 * Indicates that a previously reported NextShares trade transaction has been corrected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NextSharesTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Next Shares Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 70;

    /**
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 0;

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
     * Where {@link #originalProxyPrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_PROXY_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #originalProxyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_PROXY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #originalNavOffsetAmount()} starts, from the message's start.
     */
    public static final int ORIGINAL_NAV_OFFSET_AMOUNT_OFFSET = 24;

    /**
     * The decimal places of {@link #originalNavOffsetAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_NAV_OFFSET_AMOUNT_DECIMALS = 4;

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
     * Where {@link #correctedProxyPrice()} starts, from the message's start.
     */
    public static final int CORRECTED_PROXY_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #correctedProxyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_PROXY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #correctedNavOffsetAmount()} starts, from the message's start.
     */
    public static final int CORRECTED_NAV_OFFSET_AMOUNT_OFFSET = 50;

    /**
     * The decimal places of {@link #correctedNavOffsetAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_NAV_OFFSET_AMOUNT_DECIMALS = 4;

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

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 62;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView originalTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView correctedTradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NextSharesTradeCorrectionMessage() {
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
     * Denotes the Nasdaq market system that generated the original trade report message
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * Denotes the Nasdaq market system that generated the original trade report message
     *
     * @return the value as it was sent
     */
    public char marketCenterRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated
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
     * Indicates the source's internal control number associated with the original trade transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalTradeControlNumber() {
        return originalTradeControlNumberView.wrap(buffer, offset + ORIGINAL_TRADE_CONTROL_NUMBER_OFFSET);
    }

    /**
     * The proxy price reported on the original trade transaction
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_PROXY_PRICE_DECIMALS
     */
    public long originalProxyPrice() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_PROXY_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nav offset originally applied to the Proxy Price
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_NAV_OFFSET_AMOUNT_DECIMALS
     */
    public int originalNavOffsetAmount() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_NAV_OFFSET_AMOUNT_OFFSET);
    }

    /**
     * The number of shares reported on the original trade transaction
     *
     * @return the value
     */
    public long originalTradeSize() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used for Settlement Type information
     *
     * @return the value, or null when the protocol declares none for {@link #originalSettlementTypeRaw()}
     */
    public OriginalSettlementType originalSettlementType() {
        return OriginalSettlementType.get(originalSettlementTypeRaw());
    }

    /**
     * Used for Settlement Type information
     *
     * @return the value as it was sent
     */
    public char originalSettlementTypeRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Used for Sec Regulation Nms Trade Through Exemption codes
     *
     * @return the value, or null when the protocol declares none for {@link #originalTradeThroughExemptionRaw()}
     */
    public OriginalTradeThroughExemption originalTradeThroughExemption() {
        return OriginalTradeThroughExemption.get(originalTradeThroughExemptionRaw());
    }

    /**
     * Used for Sec Regulation Nms Trade Through Exemption codes
     *
     * @return the value as it was sent
     */
    public char originalTradeThroughExemptionRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_TRADE_THROUGH_EXEMPTION_OFFSET) & 0xFF);
    }

    /**
     * Used for Extended Hours or Sold codes
     *
     * @return the value, or null when the protocol declares none for {@link #originalExtendedHoursOrSoldCodeRaw()}
     */
    public OriginalExtendedHoursOrSoldCode originalExtendedHoursOrSoldCode() {
        return OriginalExtendedHoursOrSoldCode.get(originalExtendedHoursOrSoldCodeRaw());
    }

    /**
     * Used for Extended Hours or Sold codes
     *
     * @return the value as it was sent
     */
    public char originalExtendedHoursOrSoldCodeRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_EXTENDED_HOURS_OR_SOLD_CODE_OFFSET) & 0xFF);
    }

    /**
     * Used for special sale condition codes. This field is case sensitive
     *
     * @return the value, or null when the protocol declares none for {@link #originalSpecialSaleConditionRaw()}
     */
    public OriginalSpecialSaleCondition originalSpecialSaleCondition() {
        return OriginalSpecialSaleCondition.get(originalSpecialSaleConditionRaw());
    }

    /**
     * Used for special sale condition codes. This field is case sensitive
     *
     * @return the value as it was sent
     */
    public char originalSpecialSaleConditionRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SPECIAL_SALE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the source's internal control number associated with the corrected trade transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView correctedTradeControlNumber() {
        return correctedTradeControlNumberView.wrap(buffer, offset + CORRECTED_TRADE_CONTROL_NUMBER_OFFSET);
    }

    /**
     * The proxy price reported on the corrected trade transaction
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_PROXY_PRICE_DECIMALS
     */
    public long correctedProxyPrice() {
        return Codec.getIntBE(buffer, offset + CORRECTED_PROXY_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The corrected Nav offset applied to the Proxy Price
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_NAV_OFFSET_AMOUNT_DECIMALS
     */
    public int correctedNavOffsetAmount() {
        return Codec.getIntBE(buffer, offset + CORRECTED_NAV_OFFSET_AMOUNT_OFFSET);
    }

    /**
     * The number of shares reported on the corrected trade transaction
     *
     * @return the value
     */
    public long correctedTradeSize() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used for Settlement Type information
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSettlementTypeRaw()}
     */
    public CorrectedSettlementType correctedSettlementType() {
        return CorrectedSettlementType.get(correctedSettlementTypeRaw());
    }

    /**
     * Used for Settlement Type information
     *
     * @return the value as it was sent
     */
    public char correctedSettlementTypeRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Used for Sec Regulation Nms Trade Through Exemption codes
     *
     * @return the value, or null when the protocol declares none for {@link #correctedTradeThroughExemptionRaw()}
     */
    public CorrectedTradeThroughExemption correctedTradeThroughExemption() {
        return CorrectedTradeThroughExemption.get(correctedTradeThroughExemptionRaw());
    }

    /**
     * Used for Sec Regulation Nms Trade Through Exemption codes
     *
     * @return the value as it was sent
     */
    public char correctedTradeThroughExemptionRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_TRADE_THROUGH_EXEMPTION_OFFSET) & 0xFF);
    }

    /**
     * Used for Extended Hours or Sold codes
     *
     * @return the value, or null when the protocol declares none for {@link #correctedExtendedHoursOrSoldCodeRaw()}
     */
    public CorrectedExtendedHoursOrSoldCode correctedExtendedHoursOrSoldCode() {
        return CorrectedExtendedHoursOrSoldCode.get(correctedExtendedHoursOrSoldCodeRaw());
    }

    /**
     * Used for Extended Hours or Sold codes
     *
     * @return the value as it was sent
     */
    public char correctedExtendedHoursOrSoldCodeRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_EXTENDED_HOURS_OR_SOLD_CODE_OFFSET) & 0xFF);
    }

    /**
     * Used for special sale condition codes. This field is case sensitive
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSpecialSaleConditionRaw()}
     */
    public CorrectedSpecialSaleCondition correctedSpecialSaleCondition() {
        return CorrectedSpecialSaleCondition.get(correctedSpecialSaleConditionRaw());
    }

    /**
     * Used for special sale condition codes. This field is case sensitive
     *
     * @return the value as it was sent
     */
    public char correctedSpecialSaleConditionRaw() {
        return (char) (buffer.getByte(offset + CORRECTED_SPECIAL_SALE_CONDITION_OFFSET) & 0xFF);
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
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append("marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append("marketCenter=").append(marketCenter.name());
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
        builder.append(", originalProxyPrice=").append(originalProxyPrice());
        builder.append(", originalNavOffsetAmount=").append(originalNavOffsetAmount());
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
        builder.append(", correctedProxyPrice=").append(correctedProxyPrice());
        builder.append(", correctedNavOffsetAmount=").append(correctedNavOffsetAmount());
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
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
