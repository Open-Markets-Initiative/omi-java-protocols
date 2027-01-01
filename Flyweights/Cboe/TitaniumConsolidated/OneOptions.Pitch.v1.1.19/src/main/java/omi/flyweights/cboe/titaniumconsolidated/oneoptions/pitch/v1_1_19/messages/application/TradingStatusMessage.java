package omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.enums.HaltStatus;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.TextView;

/**
 * Represents the TradingStatusMessage message from the OneOptions protocol.
 *
 * <p>
 * The Trading Status message is used to indicate the current trading status of an options contract on a Cboe exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 16;

    /**
     * Where {@link #haltStatus()} starts, from the message's start.
     */
    public static final int HALT_STATUS_OFFSET = 17;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Market Center identifier.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * Market Center identifier.
     *
     * @return the value as it was sent
     */
    public char marketCenterRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * Trading halt status indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #haltStatusRaw()}
     */
    public HaltStatus haltStatus() {
        return HaltStatus.get(haltStatusRaw());
    }

    /**
     * Trading halt status indicator.
     *
     * @return the value as it was sent
     */
    public char haltStatusRaw() {
        return (char) (buffer.getByte(offset + HALT_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", symbol=").append(symbol());
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append(", marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append(", marketCenter=").append(marketCenter.name());
        }
        HaltStatus haltStatus = haltStatus();
        if (haltStatus == null) {
            builder.append(", haltStatus=").append(haltStatusRaw());
        }
        else {
            builder.append(", haltStatus=").append(haltStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
