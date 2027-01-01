package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.TextView;

/**
 * Represents the SecuritiesMemberInformationMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Member firm information reference data (IFMSBTD0012) — Securities C STK variant.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesMemberInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Member Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 202;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 8;

    /**
     * Where {@link #marketParticipantNumber()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_NUMBER_OFFSET = 16;

    /**
     * Where {@link #nameOfAMarketParticipantInKr()} starts, from the message's start.
     */
    public static final int NAME_OF_A_MARKET_PARTICIPANT_IN_KR_OFFSET = 21;

    /**
     * Where {@link #nameOfAMarketParticipantInEn()} starts, from the message's start.
     */
    public static final int NAME_OF_A_MARKET_PARTICIPANT_IN_EN_OFFSET = 101;

    /**
     * Where {@link #anAbbreviatedNameOfAMarketParticipantInKr()} starts, from the message's start.
     */
    public static final int AN_ABBREVIATED_NAME_OF_A_MARKET_PARTICIPANT_IN_KR_OFFSET = 181;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 201;

    private final TextView marketParticipantNumberView = new TextView(5, (byte) ' ', false, true);

    private final TextView nameOfAMarketParticipantInKrView = new TextView(80, (byte) ' ', false, true);

    private final TextView nameOfAMarketParticipantInEnView = new TextView(80, (byte) ' ', false, true);

    private final TextView anAbbreviatedNameOfAMarketParticipantInKrView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesMemberInformationMessage() {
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
     * Business Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long businessDate() {
        return Codec.getClock(buffer, offset + BUSINESS_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantNumber() {
        return marketParticipantNumberView.wrap(buffer, offset + MARKET_PARTICIPANT_NUMBER_OFFSET);
    }

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MARKET_PARTICIPANT_NUMBER_OFFSET);
    }

    /**
     * Name of a Market Participant in KR.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameOfAMarketParticipantInKr() {
        return nameOfAMarketParticipantInKrView.wrap(buffer, offset + NAME_OF_A_MARKET_PARTICIPANT_IN_KR_OFFSET);
    }

    /**
     * Name of a Market Participant in EN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameOfAMarketParticipantInEn() {
        return nameOfAMarketParticipantInEnView.wrap(buffer, offset + NAME_OF_A_MARKET_PARTICIPANT_IN_EN_OFFSET);
    }

    /**
     * Managing an abbreviated name of a market participant in KR.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView anAbbreviatedNameOfAMarketParticipantInKr() {
        return anAbbreviatedNameOfAMarketParticipantInKrView.wrap(buffer, offset + AN_ABBREVIATED_NAME_OF_A_MARKET_PARTICIPANT_IN_KR_OFFSET);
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
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        builder.append(", marketParticipantNumber=").append(marketParticipantNumber());
        builder.append(", nameOfAMarketParticipantInKr=").append(nameOfAMarketParticipantInKr());
        builder.append(", nameOfAMarketParticipantInEn=").append(nameOfAMarketParticipantInEn());
        builder.append(", anAbbreviatedNameOfAMarketParticipantInKr=").append(anAbbreviatedNameOfAMarketParticipantInKr());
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
