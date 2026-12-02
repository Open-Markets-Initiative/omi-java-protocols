package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.IplHoldType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.IsUp;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Message;

/**
 * Represents the IntervalPriceLimitNotificationMessage message from the Mdf protocol.
 *
 * <p>
 * Interval Price Limit (IPL) might be enabled for certain markets. IPL check is to prevent sudden movements (in both directions) in the market during a short period of time.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IntervalPriceLimitNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Interval Price Limit Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #iplHoldType()} starts, from the message's start.
     */
    public static final int IPL_HOLD_TYPE_OFFSET = 4;

    /**
     * Where {@link #notificationDateTime()} starts, from the message's start.
     */
    public static final int NOTIFICATION_DATE_TIME_OFFSET = 5;

    /**
     * Where {@link #isUp()} starts, from the message's start.
     */
    public static final int IS_UP_OFFSET = 13;

    /**
     * Where {@link #iplHoldDuration()} starts, from the message's start.
     */
    public static final int IPL_HOLD_DURATION_OFFSET = 14;

    /**
     * Where {@link #iplUp()} starts, from the message's start.
     */
    public static final int IPL_UP_OFFSET = 18;

    /**
     * Where {@link #iplDown()} starts, from the message's start.
     */
    public static final int IPL_DOWN_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IntervalPriceLimitNotificationMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * IPL Hold Type: ‘S’ – IPL Hold Start, ‘E’ – IPL Hold End
     *
     * @return the value, or null when the protocol declares none for {@link #iplHoldTypeRaw()}
     */
    public IplHoldType iplHoldType() {
        return IplHoldType.get(iplHoldTypeRaw());
    }

    /**
     * IPL Hold Type: ‘S’ – IPL Hold Start, ‘E’ – IPL Hold End
     *
     * @return the value as it was sent
     */
    public char iplHoldTypeRaw() {
        return (char) (buffer.getByte(offset + IPL_HOLD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Date time of the IPL Hold notification
     *
     * @return the value
     */
    public long notificationDateTime() {
        return Codec.getLongBE(buffer, offset + NOTIFICATION_DATE_TIME_OFFSET);
    }

    /**
     * ‘Y’ – IPL Upper bound violation (Bidding too high), ‘N’ – IPL Lower bound violation (Asking too low), N/A when IPLHoldType = ‘E’
     *
     * @return the value, or null when the protocol declares none for {@link #isUpRaw()}
     */
    public IsUp isUp() {
        return IsUp.get(isUpRaw());
    }

    /**
     * ‘Y’ – IPL Upper bound violation (Bidding too high), ‘N’ – IPL Lower bound violation (Asking too low), N/A when IPLHoldType = ‘E’
     *
     * @return the value as it was sent
     */
    public char isUpRaw() {
        return (char) (buffer.getByte(offset + IS_UP_OFFSET) & 0xFF);
    }

    /**
     * Hold duration, in milliseconds. N/A when IPLHoldNotifyType = ‘E’
     *
     * @return the value
     */
    public int iplHoldDuration() {
        return Codec.getIntBE(buffer, offset + IPL_HOLD_DURATION_OFFSET);
    }

    /**
     * IPL upper bound. OrderPriceDenominator for the market should be applied to get the real price limit. N/A when IPLHoldNotifyType = ‘E’
     *
     * @return the value
     */
    public long iplUp() {
        return Codec.getLongBE(buffer, offset + IPL_UP_OFFSET);
    }

    /**
     * IPL lower bound. OrderPriceDenominator for the market should be applied to get the real price limit. &gt;N/A when IPLHoldNotifyType = ‘E’
     *
     * @return the value
     */
    public long iplDown() {
        return Codec.getLongBE(buffer, offset + IPL_DOWN_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        IplHoldType iplHoldType = iplHoldType();
        if (iplHoldType == null) {
            builder.append(", iplHoldType=").append(iplHoldTypeRaw());
        }
        else {
            builder.append(", iplHoldType=").append(iplHoldType.name());
        }
        builder.append(", notificationDateTime=").append(notificationDateTime());
        IsUp isUp = isUp();
        if (isUp == null) {
            builder.append(", isUp=").append(isUpRaw());
        }
        else {
            builder.append(", isUp=").append(isUp.name());
        }
        builder.append(", iplHoldDuration=").append(iplHoldDuration());
        builder.append(", iplUp=").append(iplUp());
        builder.append(", iplDown=").append(iplDown());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
