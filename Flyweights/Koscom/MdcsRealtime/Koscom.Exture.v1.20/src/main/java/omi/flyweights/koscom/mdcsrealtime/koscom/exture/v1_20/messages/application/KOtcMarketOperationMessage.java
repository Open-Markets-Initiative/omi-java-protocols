package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.Type;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the KOtcMarketOperationMessage message from the Koscom protocol.
 *
 * <p>
 * K-OTC Market Operation. Trading halt / lift-after-halt events with reason code.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KOtcMarketOperationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "K Otc Market Operation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #dataSeqNumber()} starts, from the message's start.
     */
    public static final int DATA_SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 20;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 21;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 24;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView reasonView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KOtcMarketOperationMessage() {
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
     * Transmission seq. number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dataSeqNumber() {
        return Codec.getDigits(buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
    }

    /**
     * 1:trading halt 2: lift after trading halt.
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * 1:trading halt 2: lift after trading halt.
     *
     * @return the value as it was sent
     */
    public char typeRaw() {
        return (char) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
    }

    /**
     * Reason.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
    }

    /**
     * Reason.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonRaw() {
        return (Codec.getShortBE(buffer, offset + REASON_OFFSET) & 0xFFFFL);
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
        builder.append("isin=").append(isin());
        builder.append(", dataSeqNumber=");
        Codec.appendText(builder, buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        builder.append(", reason=").append(reason());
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
