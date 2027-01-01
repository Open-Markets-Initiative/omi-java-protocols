package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.TextView;

/**
 * Represents the SecuritiesDividendYieldPerIndustryMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Dividend Yield per Industry reference (IFMSBTD0003) — KOSPI variant.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesDividendYieldPerIndustryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Dividend Yield Per Industry Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 8;

    /**
     * Where {@link #dividendYield()} starts, from the message's start.
     */
    public static final int DIVIDEND_YIELD_OFFSET = 14;

    /**
     * The decimal places of {@link #dividendYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DIVIDEND_YIELD_DECIMALS = 6;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 30;

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesDividendYieldPerIndustryMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * The dividend yield is a ratio that how much dividends an investor would receive relative to the amounts of investment.
     *
     * @return the raw integer, the value times ten to the power of DIVIDEND_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long dividendYield() {
        return Codec.getTextDecimal(buffer, offset + DIVIDEND_YIELD_OFFSET, 13, 6, true);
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
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", indexId=").append(indexId());
        builder.append(", dividendYield=");
        Codec.appendText(builder, buffer, offset + DIVIDEND_YIELD_OFFSET, 13);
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
