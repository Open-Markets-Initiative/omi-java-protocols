package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Codec;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.DecodeException;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Flyweight;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.TextView;

/**
 * Represents the IssueSymbolParticipationMessage message from the Gids protocol.
 *
 * <p>
 * Relays the component securities for select Nasdaq indexes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IssueSymbolParticipationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Issue Symbol Participation Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 46;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 22;

    /**
     * Where {@link #issueMic()} starts, from the message's start.
     */
    public static final int ISSUE_MIC_OFFSET = 40;

    /**
     * Where {@link #nameLength()} starts, from the message's start.
     */
    public static final int NAME_LENGTH_OFFSET = 44;

    /**
     * Where {@link #issueName()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_OFFSET = 46;

    private final TextView instrumentIdView = new TextView(18, (byte) ' ', false, true);

    private final TextView issueSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView issueMicView = new TextView(4, (byte) ' ', false, true);

    private final TextView issueNameView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IssueSymbolParticipationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #issueName()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #nameLength()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = nameLength();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Issue Symbol Participation Message states a Issue Name of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Reflects nanosecond portion of timestamp.
     *
     * @return the value
     */
    public int nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * The instrument identifier for the Index.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentId() {
        return instrumentIdView.wrap(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * The security trading symbol for the component security, as assigned by the Issue MIC.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueMic() {
        return issueMicView.wrap(buffer, offset + ISSUE_MIC_OFFSET);
    }

    /**
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueMicRaw() {
        return (Codec.getIntBE(buffer, offset + ISSUE_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The number of bytes for the Instrument Name field to follow.
     *
     * @return the value
     */
    public short nameLength() {
        return Codec.getShortBE(buffer, offset + NAME_LENGTH_OFFSET);
    }

    /**
     * The issue name for the component security, as defined by the Issue MIC.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView issueName() {
        return issueNameView.wrap(buffer, offset + ISSUE_NAME_OFFSET, byteLength() - ISSUE_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", issueSymbol=").append(issueSymbol());
        builder.append(", issueMic=").append(issueMic());
        builder.append(", nameLength=").append(nameLength());
        builder.append(", issueName=").append(issueName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
