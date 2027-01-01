package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.Sign;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the MkfIndexMessage message from the Koscom protocol.
 *
 * <p>
 * MKF Index real-time message. Reports current index value, sign and magnitude of change against the previous day, and accumulated trading volume and value for one MKF index identifier.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MkfIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mkf Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 0;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 6;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 18;

    /**
     * Where {@link #index()} starts, from the message's start.
     */
    public static final int INDEX_OFFSET = 24;

    /**
     * The decimal places of {@link #index()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int INDEX_DECIMALS = 2;

    /**
     * Where {@link #sign()} starts, from the message's start.
     */
    public static final int SIGN_OFFSET = 33;

    /**
     * Where {@link #comparison()} starts, from the message's start.
     */
    public static final int COMPARISON_OFFSET = 34;

    /**
     * The decimal places of {@link #comparison()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int COMPARISON_DECIMALS = 2;

    /**
     * Where {@link #tradingVolumeLong()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_LONG_OFFSET = 43;

    /**
     * Where {@link #tradingValue()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_OFFSET = 55;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 71;

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MkfIndexMessage() {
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
     * MKF Bond Index identifier. Refer to the Code Table sheet.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * MKF Bond Index identifier. Refer to the Code Table sheet.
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
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * During market: HHMMSS (Time:min:Sec) 090000 ~ Market Closing: JUNJJJ.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Current MKF Index value (999999.99, the decimal point written).
     *
     * @return the raw integer, the value times ten to the power of INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long index() {
        return Codec.getTextDecimal(buffer, offset + INDEX_OFFSET, 9, 2, true);
    }

    /**
     * Sign of the index change against the previous day. '+' ascended, ' ' steadiness, '-' declined.
     *
     * @return the value, or null when the protocol declares none for {@link #signRaw()}
     */
    public Sign sign() {
        return Sign.get(signRaw());
    }

    /**
     * Sign of the index change against the previous day. '+' ascended, ' ' steadiness, '-' declined.
     *
     * @return the value as it was sent
     */
    public char signRaw() {
        return (char) (buffer.getByte(offset + SIGN_OFFSET) & 0xFF);
    }

    /**
     * Magnitude of the index change against the previous day (999999.99, the decimal point written).
     *
     * @return the raw integer, the value times ten to the power of COMPARISON_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long comparison() {
        return Codec.getTextDecimal(buffer, offset + COMPARISON_OFFSET, 9, 2, true);
    }

    /**
     * Accumulated trading volume (12 ASCII digits). Unit: 1,000 shares.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingVolumeLong() {
        return Codec.getDigits(buffer, offset + TRADING_VOLUME_LONG_OFFSET, 12);
    }

    /**
     * Accumulated trading value (12 ASCII digits). Unit: 1,000,000 KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingValue() {
        return Codec.getDigits(buffer, offset + TRADING_VALUE_OFFSET, 12);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexId=").append(indexId());
        builder.append(", isin=").append(isin());
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", index=");
        Codec.appendText(builder, buffer, offset + INDEX_OFFSET, 9);
        Sign sign = sign();
        if (sign == null) {
            builder.append(", sign=").append(signRaw());
        }
        else {
            builder.append(", sign=").append(sign.name());
        }
        builder.append(", comparison=");
        Codec.appendText(builder, buffer, offset + COMPARISON_OFFSET, 9);
        builder.append(", tradingVolumeLong=");
        Codec.appendText(builder, buffer, offset + TRADING_VOLUME_LONG_OFFSET, 12);
        builder.append(", tradingValue=");
        Codec.appendText(builder, buffer, offset + TRADING_VALUE_OFFSET, 12);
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
