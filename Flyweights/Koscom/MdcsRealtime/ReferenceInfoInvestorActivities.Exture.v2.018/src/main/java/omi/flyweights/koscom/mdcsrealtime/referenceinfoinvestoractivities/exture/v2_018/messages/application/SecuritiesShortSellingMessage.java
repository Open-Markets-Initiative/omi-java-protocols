package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.TextView;

/**
 * Represents the SecuritiesShortSellingMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Short Selling activity per issue.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesShortSellingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Short Selling Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 115;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #coveredShortSellingTradingVolume()} starts, from the message's start.
     */
    public static final int COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET = 12;

    /**
     * Where {@link #coveredShortSellingTradingValue()} starts, from the message's start.
     */
    public static final int COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET = 24;

    /**
     * The decimal places of {@link #coveredShortSellingTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int COVERED_SHORT_SELLING_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #uptickRuleAppliedCoveredShortSellingTradingVolume()} starts, from the message's start.
     */
    public static final int UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET = 46;

    /**
     * Where {@link #uptickRuleAppliedCoveredShortSellingTradingValue()} starts, from the message's start.
     */
    public static final int UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET = 58;

    /**
     * The decimal places of {@link #uptickRuleAppliedCoveredShortSellingTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #uptickRuleUnappliedCoveredShortSellingTradingVolume()} starts, from the message's start.
     */
    public static final int UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET = 80;

    /**
     * Where {@link #uptickRuleUnappliedCoveredShortSellingTradingValue()} starts, from the message's start.
     */
    public static final int UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET = 92;

    /**
     * The decimal places of {@link #uptickRuleUnappliedCoveredShortSellingTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 114;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesShortSellingMessage() {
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
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Covered Short Selling_Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long coveredShortSellingTradingVolume() {
        return Codec.getDigits(buffer, offset + COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Covered Short Selling_Trading Value.
     *
     * @return the raw integer, the value times ten to the power of COVERED_SHORT_SELLING_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long coveredShortSellingTradingValue() {
        return Codec.getTextDecimal(buffer, offset + COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Uptick Rule Applied Covered Short Selling Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long uptickRuleAppliedCoveredShortSellingTradingVolume() {
        return Codec.getDigits(buffer, offset + UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Uptick Rule Applied Covered Short Selling Trading Value.
     *
     * @return the raw integer, the value times ten to the power of UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long uptickRuleAppliedCoveredShortSellingTradingValue() {
        return Codec.getTextDecimal(buffer, offset + UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Uptick Rule Unapplied Covered Short Selling Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long uptickRuleUnappliedCoveredShortSellingTradingVolume() {
        return Codec.getDigits(buffer, offset + UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Uptick Rule Unapplied Covered Short Selling Trading Value.
     *
     * @return the raw integer, the value times ten to the power of UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long uptickRuleUnappliedCoveredShortSellingTradingValue() {
        return Codec.getTextDecimal(buffer, offset + UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isinCode=").append(isinCode());
        builder.append(", coveredShortSellingTradingVolume=");
        Codec.appendText(builder, buffer, offset + COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET, 12);
        builder.append(", coveredShortSellingTradingValue=");
        Codec.appendText(builder, buffer, offset + COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET, 22);
        builder.append(", uptickRuleAppliedCoveredShortSellingTradingVolume=");
        Codec.appendText(builder, buffer, offset + UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET, 12);
        builder.append(", uptickRuleAppliedCoveredShortSellingTradingValue=");
        Codec.appendText(builder, buffer, offset + UPTICK_RULE_APPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET, 22);
        builder.append(", uptickRuleUnappliedCoveredShortSellingTradingVolume=");
        Codec.appendText(builder, buffer, offset + UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VOLUME_OFFSET, 12);
        builder.append(", uptickRuleUnappliedCoveredShortSellingTradingValue=");
        Codec.appendText(builder, buffer, offset + UPTICK_RULE_UNAPPLIED_COVERED_SHORT_SELLING_TRADING_VALUE_OFFSET, 22);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
