package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the ConsolidatedInavMessage message from the Snapshot protocol.
 *
 * <p>
 * Disclosure of the TRACS during the trading hours of the ongoing market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedInavMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Inav Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #numberOfTheTrac()} starts, from the message's start.
     */
    public static final int NUMBER_OF_THE_TRAC_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #currentTheoreticalPrice()} starts, from the message's start.
     */
    public static final int CURRENT_THEORETICAL_PRICE_OFFSET = 5;

    /**
     * The decimal places of {@link #currentTheoreticalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_THEORETICAL_PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedInavMessage() {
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
     * Sole code throughout the life of the instrument
     *
     * @return the value
     */
    public int numberOfTheTrac() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_THE_TRAC_OFFSET);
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
     * Last theoretical price of the Trac
     *
     * @return the raw integer, the value times ten to the power of CURRENT_THEORETICAL_PRICE_DECIMALS
     */
    public long currentTheoreticalPrice() {
        return Codec.getLongBE(buffer, offset + CURRENT_THEORETICAL_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("numberOfTheTrac=").append(numberOfTheTrac());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", currentTheoreticalPrice=").append(currentTheoreticalPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
