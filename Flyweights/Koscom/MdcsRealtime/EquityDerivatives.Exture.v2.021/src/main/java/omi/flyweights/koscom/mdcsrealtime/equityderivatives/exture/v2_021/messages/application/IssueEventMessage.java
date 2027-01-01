package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the IssueEventMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Issue Event. Per-issue lifecycle event log.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IssueEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Issue Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #eventTypeCode()} starts, from the message's start.
     */
    public static final int EVENT_TYPE_CODE_OFFSET = 20;

    /**
     * Where {@link #eventReasonCode()} starts, from the message's start.
     */
    public static final int EVENT_REASON_CODE_OFFSET = 22;

    /**
     * Where {@link #eventStartDate()} starts, from the message's start.
     */
    public static final int EVENT_START_DATE_OFFSET = 26;

    /**
     * Where {@link #eventEndDate()} starts, from the message's start.
     */
    public static final int EVENT_END_DATE_OFFSET = 34;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 42;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView eventTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView eventReasonCodeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IssueEventMessage() {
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
     * Event Type Code 01: Trading Halt 02: Oversight Issues 03: Unfaithful Disclosure 04: Liquidation Trade 05: Backdoor Listing 06: Abeyance of Collateralized Security 07: Superior Corporate Governance 08:.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView eventTypeCode() {
        return eventTypeCodeView.wrap(buffer, offset + EVENT_TYPE_CODE_OFFSET);
    }

    /**
     * Event Type Code 01: Trading Halt 02: Oversight Issues 03: Unfaithful Disclosure 04: Liquidation Trade 05: Backdoor Listing 06: Abeyance of Collateralized Security 07: Superior Corporate Governance 08:.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long eventTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + EVENT_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * When Event Type Code is 01(Trading Halt), 02(Oversight Issues), 05(Backdoor Listing), please refer to the below for more details. "0000" is N/A. 01: (Designation Alert) Application for restoration pro.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView eventReasonCode() {
        return eventReasonCodeView.wrap(buffer, offset + EVENT_REASON_CODE_OFFSET);
    }

    /**
     * When Event Type Code is 01(Trading Halt), 02(Oversight Issues), 05(Backdoor Listing), please refer to the below for more details. "0000" is N/A. 01: (Designation Alert) Application for restoration pro.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long eventReasonCodeRaw() {
        return (Codec.getIntBE(buffer, offset + EVENT_REASON_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Start date of Issue Event.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long eventStartDate() {
        return Codec.getClock(buffer, offset + EVENT_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * End date of Issue Event.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long eventEndDate() {
        return Codec.getClock(buffer, offset + EVENT_END_DATE_OFFSET, 8, "yyyyoodd");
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
        builder.append(", eventTypeCode=").append(eventTypeCode());
        builder.append(", eventReasonCode=").append(eventReasonCode());
        builder.append(", eventStartDate=");
        Codec.appendText(builder, buffer, offset + EVENT_START_DATE_OFFSET, 8);
        builder.append(", eventEndDate=");
        Codec.appendText(builder, buffer, offset + EVENT_END_DATE_OFFSET, 8);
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
