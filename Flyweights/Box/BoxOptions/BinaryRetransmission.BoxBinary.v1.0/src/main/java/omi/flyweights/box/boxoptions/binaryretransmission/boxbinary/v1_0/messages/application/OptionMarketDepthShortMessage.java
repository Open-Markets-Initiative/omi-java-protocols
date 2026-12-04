package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Status;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.MarketDepthShortLevelEntry;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.MarketDepthShortLevelList;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the OptionMarketDepthShortMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Market Depth (MD) Short message is applicable to Options only
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionMarketDepthShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Market Depth Short Message";

    /**
     * The least length of the message in bytes, with no Market Depth Short Level entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 4;

    /**
     * Where {@link #numberOfLevels()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEVELS_OFFSET = 7;

    /**
     * Where {@link #marketDepthShortLevel()} starts, from the message's start.
     */
    public static final int MARKET_DEPTH_SHORT_LEVEL_OFFSET = 8;

    private final MarketDepthShortLevelList marketDepthShortLevelList = new MarketDepthShortLevelList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionMarketDepthShortMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Market Depth Short Level entries as {@link #numberOfLevels()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MARKET_DEPTH_SHORT_LEVEL_OFFSET + (long) numberOfLevels() * MarketDepthShortLevelEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * System-wide unique identifier for the instrument
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Up to 7 levels. This is a repeating Block of 40 bytes for each Level.
     *
     * @return the value
     */
    public short numberOfLevels() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEVELS_OFFSET) & 0xFF);
    }

    /**
     * Market Depth Short Level
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLevels()} counts
     */
    public MarketDepthShortLevelList marketDepthShortLevel() {
        return marketDepthShortLevelList.wrap(buffer, offset + MARKET_DEPTH_SHORT_LEVEL_OFFSET, (int) numberOfLevels());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productId=").append(productId());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", numberOfLevels=").append(numberOfLevels());
        builder.append(", marketDepthShortLevel=[");
        MarketDepthShortLevelList entries = marketDepthShortLevel();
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
