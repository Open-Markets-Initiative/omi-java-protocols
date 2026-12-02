package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IplTplHoldType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IplTplType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsUp;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;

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
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #iplTplHoldType()} starts, from the message's start.
     */
    public static final int IPL_TPL_HOLD_TYPE_OFFSET = 4;

    /**
     * Where {@link #notificationDateTime()} starts, from the message's start.
     */
    public static final int NOTIFICATION_DATE_TIME_OFFSET = 5;

    /**
     * Where {@link #isUp()} starts, from the message's start.
     */
    public static final int IS_UP_OFFSET = 13;

    /**
     * Where {@link #iplTplHoldDuration()} starts, from the message's start.
     */
    public static final int IPL_TPL_HOLD_DURATION_OFFSET = 14;

    /**
     * Where {@link #iplTplUp()} starts, from the message's start.
     */
    public static final int IPL_TPL_UP_OFFSET = 18;

    /**
     * Where {@link #iplTplDown()} starts, from the message's start.
     */
    public static final int IPL_TPL_DOWN_OFFSET = 26;

    /**
     * Where {@link #iplTplType()} starts, from the message's start.
     */
    public static final int IPL_TPL_TYPE_OFFSET = 34;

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
     * IPL/TPLHoldType
     *
     * @return the value, or null when the protocol declares none for {@link #iplTplHoldTypeRaw()}
     */
    public IplTplHoldType iplTplHoldType() {
        return IplTplHoldType.get(iplTplHoldTypeRaw());
    }

    /**
     * IPL/TPLHoldType
     *
     * @return the value as it was sent
     */
    public char iplTplHoldTypeRaw() {
        return (char) (buffer.getByte(offset + IPL_TPL_HOLD_TYPE_OFFSET) & 0xFF);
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
     * Upper/Lower bound violation
     *
     * @return the value, or null when the protocol declares none for {@link #isUpRaw()}
     */
    public IsUp isUp() {
        return IsUp.get(isUpRaw());
    }

    /**
     * Upper/Lower bound violation
     *
     * @return the value as it was sent
     */
    public char isUpRaw() {
        return (char) (buffer.getByte(offset + IS_UP_OFFSET) & 0xFF);
    }

    /**
     * Hold duration, in milliseconds
     *
     * @return the value
     */
    public int iplTplHoldDuration() {
        return Codec.getIntBE(buffer, offset + IPL_TPL_HOLD_DURATION_OFFSET);
    }

    /**
     * IPL upper bound
     *
     * @return the value
     */
    public long iplTplUp() {
        return Codec.getLongBE(buffer, offset + IPL_TPL_UP_OFFSET);
    }

    /**
     * IPL lower bound
     *
     * @return the value
     */
    public long iplTplDown() {
        return Codec.getLongBE(buffer, offset + IPL_TPL_DOWN_OFFSET);
    }

    /**
     * IPL TPL Type
     *
     * @return the value, or null when the protocol declares none for {@link #iplTplTypeRaw()}
     */
    public IplTplType iplTplType() {
        return IplTplType.get(iplTplTypeRaw());
    }

    /**
     * IPL TPL Type
     *
     * @return the value as it was sent
     */
    public char iplTplTypeRaw() {
        return (char) (buffer.getByte(offset + IPL_TPL_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        IplTplHoldType iplTplHoldType = iplTplHoldType();
        if (iplTplHoldType == null) {
            builder.append(", iplTplHoldType=").append(iplTplHoldTypeRaw());
        }
        else {
            builder.append(", iplTplHoldType=").append(iplTplHoldType.name());
        }
        builder.append(", notificationDateTime=").append(notificationDateTime());
        IsUp isUp = isUp();
        if (isUp == null) {
            builder.append(", isUp=").append(isUpRaw());
        }
        else {
            builder.append(", isUp=").append(isUp.name());
        }
        builder.append(", iplTplHoldDuration=").append(iplTplHoldDuration());
        builder.append(", iplTplUp=").append(iplTplUp());
        builder.append(", iplTplDown=").append(iplTplDown());
        IplTplType iplTplType = iplTplType();
        if (iplTplType == null) {
            builder.append(", iplTplType=").append(iplTplTypeRaw());
        }
        else {
            builder.append(", iplTplType=").append(iplTplType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
