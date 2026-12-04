package omi.flyweights.siac.cqs.snapshot.cta.v3_1.messages.application;

import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.ParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.types.Flyweight;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.types.Message;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.types.TextView;

/**
 * Represents the OddLotQuoteSnapshotMessage message from the Snapshot protocol.
 *
 * <p>
 * Reports Odd Lot quotes for each Participant via repeating Odd Lot Quote Appendages, all bids first followed by all offers
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OddLotQuoteSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Odd Lot Quote Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #countOfOddLotBidAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_BID_APPENDAGES_OFFSET = 12;

    /**
     * Where {@link #countOfOddLotOfferAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_OFFER_APPENDAGES_OFFSET = 13;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OddLotQuoteSnapshotMessage() {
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
     * Identifies the Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains the security symbol, left justified, space filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the number of odd lot bid appendages, populated before any odd lot offer appendage
     *
     * @return the value
     */
    public short countOfOddLotBidAppendages() {
        return (short) (buffer.getByte(offset + COUNT_OF_ODD_LOT_BID_APPENDAGES_OFFSET) & 0xFF);
    }

    /**
     * Identifies the number of odd lot offer appendages, populated after any odd lot bid appendages
     *
     * @return the value
     */
    public short countOfOddLotOfferAppendages() {
        return (short) (buffer.getByte(offset + COUNT_OF_ODD_LOT_OFFER_APPENDAGES_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", countOfOddLotBidAppendages=").append(countOfOddLotBidAppendages());
        builder.append(", countOfOddLotOfferAppendages=").append(countOfOddLotOfferAppendages());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
