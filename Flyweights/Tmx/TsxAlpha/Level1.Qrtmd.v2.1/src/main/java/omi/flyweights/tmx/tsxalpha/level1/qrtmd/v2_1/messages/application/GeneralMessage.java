package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.messages.application;

import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums.BulletinIndicator;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Message;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.TextView;

/**
 * Represents the GeneralMessage message from the Level1 protocol.
 *
 * <p>
 * Bulletin in textual format.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GeneralMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "General Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 104;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #bulletinIndicator()} starts, from the message's start.
     */
    public static final int BULLETIN_INDICATOR_OFFSET = 23;

    /**
     * Where {@link #messageText()} starts, from the message's start.
     */
    public static final int MESSAGE_TEXT_OFFSET = 24;

    private final TextView messageTextView = new TextView(80, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GeneralMessage() {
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
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    /**
     * Indicates the message is a bulletin.
     *
     * @return the value, or null when the protocol declares none for {@link #bulletinIndicatorRaw()}
     */
    public BulletinIndicator bulletinIndicator() {
        return BulletinIndicator.get(bulletinIndicatorRaw());
    }

    /**
     * Indicates the message is a bulletin.
     *
     * @return the value as it was sent
     */
    public char bulletinIndicatorRaw() {
        return (char) (buffer.getByte(offset + BULLETIN_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Bulletin in textual format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messageText() {
        return messageTextView.wrap(buffer, offset + MESSAGE_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        BulletinIndicator bulletinIndicator = bulletinIndicator();
        if (bulletinIndicator == null) {
            builder.append(", bulletinIndicator=").append(bulletinIndicatorRaw());
        }
        else {
            builder.append(", bulletinIndicator=").append(bulletinIndicator.name());
        }
        builder.append(", messageText=").append(messageText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
