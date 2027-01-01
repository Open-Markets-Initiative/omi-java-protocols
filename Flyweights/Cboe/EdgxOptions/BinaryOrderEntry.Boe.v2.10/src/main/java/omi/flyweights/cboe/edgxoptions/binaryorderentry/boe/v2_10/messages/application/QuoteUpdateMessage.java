package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.PostingInstruction;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.SessionEligibility;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.QuoteUpdateEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.QuoteUpdateList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the QuoteUpdateMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to enter or update one or more quotes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Message";

    /**
     * The least length of the message in bytes, with no Quote Update entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 73;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 16;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 20;

    /**
     * Where {@link #cmtaNumber()} starts, from the message's start.
     */
    public static final int CMTA_NUMBER_OFFSET = 24;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 28;

    /**
     * Where {@link #customGroupId()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OFFSET = 44;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 46;

    /**
     * Where {@link #sendTime()} starts, from the message's start.
     */
    public static final int SEND_TIME_OFFSET = 62;

    /**
     * Where {@link #postingInstruction()} starts, from the message's start.
     */
    public static final int POSTING_INSTRUCTION_OFFSET = 70;

    /**
     * Where {@link #sessionEligibility()} starts, from the message's start.
     */
    public static final int SESSION_ELIGIBILITY_OFFSET = 71;

    /**
     * Where {@link #numberOfQuoteUpdates()} starts, from the message's start.
     */
    public static final int NUMBER_OF_QUOTE_UPDATES_OFFSET = 72;

    /**
     * Where {@link #quoteUpdate()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_OFFSET = 73;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final QuoteUpdateList quoteUpdateList = new QuoteUpdateList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Update entries as {@link #numberOfQuoteUpdates()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_UPDATE_OFFSET + (long) numberOfQuoteUpdates() * QuoteUpdateEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Cmta Number
     *
     * @return the value
     */
    public long cmtaNumber() {
        return Codec.getIntLE(buffer, offset + CMTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Custom Group Id
     *
     * @return the value
     */
    public int customGroupId() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Optional, may be filled with binary zero (0x00).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendTime() {
        return Codec.getLongLE(buffer, offset + SEND_TIME_OFFSET);
    }

    /**
     * Posting Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #postingInstructionRaw()}
     */
    public PostingInstruction postingInstruction() {
        return PostingInstruction.get(postingInstructionRaw());
    }

    /**
     * Posting Instruction
     *
     * @return the value as it was sent
     */
    public char postingInstructionRaw() {
        return (char) (buffer.getByte(offset + POSTING_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Session Eligibility
     *
     * @return the value, or null when the protocol declares none for {@link #sessionEligibilityRaw()}
     */
    public SessionEligibility sessionEligibility() {
        return SessionEligibility.get(sessionEligibilityRaw());
    }

    /**
     * Session Eligibility
     *
     * @return the value as it was sent
     */
    public char sessionEligibilityRaw() {
        return (char) (buffer.getByte(offset + SESSION_ELIGIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Number of repeating groups included in this quote update. Allowed values are 1-20.
     *
     * @return the value
     */
    public short numberOfQuoteUpdates() {
        return (short) (buffer.getByte(offset + NUMBER_OF_QUOTE_UPDATES_OFFSET) & 0xFF);
    }

    /**
     * Quote Update
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfQuoteUpdates()} counts
     */
    public QuoteUpdateList quoteUpdate() {
        return quoteUpdateList.wrap(buffer, offset + QUOTE_UPDATE_OFFSET, (int) numberOfQuoteUpdates());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteUpdateId=").append(quoteUpdateId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", cmtaNumber=").append(cmtaNumber());
        builder.append(", account=").append(account());
        builder.append(", customGroupId=").append(customGroupId());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", sendTime=").append(sendTime());
        PostingInstruction postingInstruction = postingInstruction();
        if (postingInstruction == null) {
            builder.append(", postingInstruction=").append(postingInstructionRaw());
        }
        else {
            builder.append(", postingInstruction=").append(postingInstruction.name());
        }
        SessionEligibility sessionEligibility = sessionEligibility();
        if (sessionEligibility == null) {
            builder.append(", sessionEligibility=").append(sessionEligibilityRaw());
        }
        else {
            builder.append(", sessionEligibility=").append(sessionEligibility.name());
        }
        builder.append(", numberOfQuoteUpdates=").append(numberOfQuoteUpdates());
        builder.append(", quoteUpdate=[");
        QuoteUpdateList entries = quoteUpdate();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
