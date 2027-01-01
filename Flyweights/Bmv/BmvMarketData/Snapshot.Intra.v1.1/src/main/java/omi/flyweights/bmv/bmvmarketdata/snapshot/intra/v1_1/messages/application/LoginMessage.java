package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.MarketDataGroup;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the LoginMessage message from the Snapshot protocol.
 *
 * <p>
 * Logs the consumer in to the replay or snapshot channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #marketDataGroup()} starts, from the message's start.
     */
    public static final int MARKET_DATA_GROUP_OFFSET = 0;

    /**
     * Where {@link #user()} starts, from the message's start.
     */
    public static final int USER_OFFSET = 1;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 7;

    private final TextView userView = new TextView(6, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginMessage() {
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
     * See Market Data Groups Catalog
     *
     * @return the value, or null when the protocol declares none for {@link #marketDataGroupRaw()}
     */
    public MarketDataGroup marketDataGroup() {
        return MarketDataGroup.get(marketDataGroupRaw());
    }

    /**
     * See Market Data Groups Catalog
     *
     * @return the value as it was sent
     */
    public byte marketDataGroupRaw() {
        return buffer.getByte(offset + MARKET_DATA_GROUP_OFFSET);
    }

    /**
     * User assigned to receiver
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView user() {
        return userView.wrap(buffer, offset + USER_OFFSET);
    }

    /**
     * User assigned to receiver
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userRaw() {
        return Codec.getUnsigned6BE(buffer, offset + USER_OFFSET);
    }

    /**
     * Password assigned to receiver, filled with blank spaces to the right
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketDataGroup marketDataGroup = marketDataGroup();
        if (marketDataGroup == null) {
            builder.append("marketDataGroup=").append(marketDataGroupRaw());
        }
        else {
            builder.append("marketDataGroup=").append(marketDataGroup.name());
        }
        builder.append(", user=").append(user());
        builder.append(", password=").append(password());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
