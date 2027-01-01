package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.ReentryScope;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the MarketReentryNotificationMessage message from the Quoting protocol.
 *
 * <p>
 * Informs that risk protection triggered by rapid fire/purge has been reset for the specified scope. Unsequenced.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketReentryNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Reentry Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #reentryScope()} starts, from the message's start.
     */
    public static final int REENTRY_SCOPE_OFFSET = 25;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 26;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketReentryNotificationMessage() {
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
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView badge() {
        return badgeView.wrap(buffer, offset + BADGE_OFFSET);
    }

    /**
     * Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long badgeRaw() {
        return (Codec.getIntBE(buffer, offset + BADGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * N=User requested (Simple Instruments), n=User requested (Complex Instruments), K=Post-Killswitch (All Instruments)
     *
     * @return the value, or null when the protocol declares none for {@link #reentryScopeRaw()}
     */
    public ReentryScope reentryScope() {
        return ReentryScope.get(reentryScopeRaw());
    }

    /**
     * N=User requested (Simple Instruments), n=User requested (Complex Instruments), K=Post-Killswitch (All Instruments)
     *
     * @return the value as it was sent
     */
    public char reentryScopeRaw() {
        return (char) (buffer.getByte(offset + REENTRY_SCOPE_OFFSET) & 0xFF);
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long messageId() {
        return Codec.getLongBE(buffer, offset + MESSAGE_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", badge=").append(badge());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        ReentryScope reentryScope = reentryScope();
        if (reentryScope == null) {
            builder.append(", reentryScope=").append(reentryScopeRaw());
        }
        else {
            builder.append(", reentryScope=").append(reentryScope.name());
        }
        builder.append(", messageId=").append(Long.toUnsignedString(messageId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
