package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesEtnProfitStructureMessage message from the SecuritiesC protocol.
 *
 * <p>
 * ETN Profit Structure (IFMSBTD0008) — Securities C. Contains 2000-byte details of ETN profit structure.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesEtnProfitStructureMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Etn Profit Structure Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2021;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #detailsOfEtnProfitStructure()} starts, from the message's start.
     */
    public static final int DETAILS_OF_ETN_PROFIT_STRUCTURE_OFFSET = 20;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 2020;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView detailsOfEtnProfitStructureView = new TextView(2000, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesEtnProfitStructureMessage() {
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
     * An explanation of profit structure of ETN(for loss protection ETN)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView detailsOfEtnProfitStructure() {
        return detailsOfEtnProfitStructureView.wrap(buffer, offset + DETAILS_OF_ETN_PROFIT_STRUCTURE_OFFSET);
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
        builder.append(", isinCode=").append(isinCode());
        builder.append(", detailsOfEtnProfitStructure=").append(detailsOfEtnProfitStructure());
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
