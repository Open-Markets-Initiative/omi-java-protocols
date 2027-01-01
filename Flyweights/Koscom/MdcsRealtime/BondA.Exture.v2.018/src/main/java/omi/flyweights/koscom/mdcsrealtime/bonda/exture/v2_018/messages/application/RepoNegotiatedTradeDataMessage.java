package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.TextView;

/**
 * Represents the RepoNegotiatedTradeDataMessage message from the BondA protocol.
 *
 * <p>
 * REPO Negotiated Trade Data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RepoNegotiatedTradeDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Repo Negotiated Trade Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #rfqAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int RFQ_ACCUMULATED_TRADING_VALUE_OFFSET = 12;

    /**
     * The decimal places of {@link #rfqAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int RFQ_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #reportTradingTotalTradingVolume()} starts, from the message's start.
     */
    public static final int REPORT_TRADING_TOTAL_TRADING_VOLUME_OFFSET = 34;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 49;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RepoNegotiatedTradeDataMessage() {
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
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * RFQ Accumulated Trading value.
     *
     * @return the raw integer, the value times ten to the power of RFQ_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long rfqAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + RFQ_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Report Trading_Total Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long reportTradingTotalTradingVolume() {
        return Codec.getDigits(buffer, offset + REPORT_TRADING_TOTAL_TRADING_VOLUME_OFFSET, 15);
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
        builder.append("isinCode=").append(isinCode());
        builder.append(", rfqAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + RFQ_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", reportTradingTotalTradingVolume=");
        Codec.appendText(builder, buffer, offset + REPORT_TRADING_TOTAL_TRADING_VOLUME_OFFSET, 15);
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
