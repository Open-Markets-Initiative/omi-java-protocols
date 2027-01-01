package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.TextView;

/**
 * Represents the InvestorActivitiesPerBondTypesMessage message from the BondA protocol.
 *
 * <p>
 * Investor Activities per Bond Types. Aggregated bid/ask volumes and values per investor category and bond type.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InvestorActivitiesPerBondTypesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Investor Activities Per Bond Types Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 85;

    /**
     * Where {@link #investorCode()} starts, from the message's start.
     */
    public static final int INVESTOR_CODE_OFFSET = 0;

    /**
     * Where {@link #bondCategoryCode()} starts, from the message's start.
     */
    public static final int BOND_CATEGORY_CODE_OFFSET = 4;

    /**
     * Where {@link #accumulatedAskTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_ASK_TRADING_VOLUME_OFFSET = 10;

    /**
     * Where {@link #accumulatedAskTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_ASK_TRADING_VALUE_OFFSET = 25;

    /**
     * The decimal places of {@link #accumulatedAskTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_ASK_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #accumulatedBidTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_BID_TRADING_VOLUME_OFFSET = 47;

    /**
     * Where {@link #accumulatedBidTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_BID_TRADING_VALUE_OFFSET = 62;

    /**
     * The decimal places of {@link #accumulatedBidTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_BID_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 84;

    private final TextView investorCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView bondCategoryCodeView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InvestorActivitiesPerBondTypesMessage() {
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
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorCode() {
        return investorCodeView.wrap(buffer, offset + INVESTOR_CODE_OFFSET);
    }

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long investorCodeRaw() {
        return (Codec.getIntBE(buffer, offset + INVESTOR_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Category code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondCategoryCode() {
        return bondCategoryCodeView.wrap(buffer, offset + BOND_CATEGORY_CODE_OFFSET);
    }

    /**
     * Category code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondCategoryCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + BOND_CATEGORY_CODE_OFFSET);
    }

    /**
     * Accumulated Ask Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedAskTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_ASK_TRADING_VOLUME_OFFSET, 15);
    }

    /**
     * Accumulated Ask Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_ASK_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedAskTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_ASK_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Accumulated Bid Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedBidTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_BID_TRADING_VOLUME_OFFSET, 15);
    }

    /**
     * Accumulated Bid Trading Volume.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_BID_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedBidTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_BID_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("investorCode=").append(investorCode());
        builder.append(", bondCategoryCode=").append(bondCategoryCode());
        builder.append(", accumulatedAskTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_ASK_TRADING_VOLUME_OFFSET, 15);
        builder.append(", accumulatedAskTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_ASK_TRADING_VALUE_OFFSET, 22);
        builder.append(", accumulatedBidTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_BID_TRADING_VOLUME_OFFSET, 15);
        builder.append(", accumulatedBidTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_BID_TRADING_VALUE_OFFSET, 22);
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
