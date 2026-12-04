package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the ExistenceOfBidsAtMidPriceMessage message from the Snapshot protocol.
 *
 * <p>
 * This message is generated when an instrument enters a bid in the hidden electronic book At Mean Price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExistenceOfBidsAtMidPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Existence Of Bids At Mid Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #bidsExisting()} starts, from the message's start.
     */
    public static final int BIDS_EXISTING_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExistenceOfBidsAtMidPriceMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * If the value is "1", it will be construed as true (there are bids), in any other case it will be false (there are no bids).
     *
     * @return the character
     */
    public char bidsExisting() {
        return (char) (buffer.getByte(offset + BIDS_EXISTING_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", bidsExisting=").append(bidsExisting());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
