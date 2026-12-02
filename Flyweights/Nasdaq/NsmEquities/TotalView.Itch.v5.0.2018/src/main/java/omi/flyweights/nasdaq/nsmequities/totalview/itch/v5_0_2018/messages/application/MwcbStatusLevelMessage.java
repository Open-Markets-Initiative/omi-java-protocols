package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2018.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2018.enums.BreachedLevel;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2018.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2018.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2018.types.Message;

/**
 * Represents the MwcbStatusLevelMessage message from the TotalView protocol.
 *
 * <p>
 * Informs data recipients when a MWCB has breached one of the established levels
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MwcbStatusLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mwcb Status Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #breachedLevel()} starts, from the message's start.
     */
    public static final int BREACHED_LEVEL_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MwcbStatusLevelMessage() {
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
     * Locate Code uniquely assigned to the security symbol for the day
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * Denotes the MWCB Level that was breached
     *
     * @return the value, or null when the protocol declares none for {@link #breachedLevelRaw()}
     */
    public BreachedLevel breachedLevel() {
        return BreachedLevel.get(breachedLevelRaw());
    }

    /**
     * Denotes the MWCB Level that was breached
     *
     * @return the value as it was sent
     */
    public char breachedLevelRaw() {
        return (char) (buffer.getByte(offset + BREACHED_LEVEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        BreachedLevel breachedLevel = breachedLevel();
        if (breachedLevel == null) {
            builder.append(", breachedLevel=").append(breachedLevelRaw());
        }
        else {
            builder.append(", breachedLevel=").append(breachedLevel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
