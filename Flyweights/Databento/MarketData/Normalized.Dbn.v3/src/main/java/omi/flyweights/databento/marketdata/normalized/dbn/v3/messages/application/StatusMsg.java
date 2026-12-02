package omi.flyweights.databento.marketdata.normalized.dbn.v3.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.IsQuoting;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.IsShortSellRestricted;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.IsTrading;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.StatusAction;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.StatusReason;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.TradingEvent;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Message;

/**
 * Represents the StatusMsg message from the Normalized protocol.
 *
 * <p>
 * A trading status update message; the record of the status schema
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatusMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Status Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #tsRecv()} starts, from the message's start.
     */
    public static final int TS_RECV_OFFSET = 0;

    /**
     * Where {@link #statusAction()} starts, from the message's start.
     */
    public static final int STATUS_ACTION_OFFSET = 8;

    /**
     * Where {@link #statusReason()} starts, from the message's start.
     */
    public static final int STATUS_REASON_OFFSET = 10;

    /**
     * Where {@link #tradingEvent()} starts, from the message's start.
     */
    public static final int TRADING_EVENT_OFFSET = 12;

    /**
     * Where {@link #isTrading()} starts, from the message's start.
     */
    public static final int IS_TRADING_OFFSET = 14;

    /**
     * Where {@link #isQuoting()} starts, from the message's start.
     */
    public static final int IS_QUOTING_OFFSET = 15;

    /**
     * Where {@link #isShortSellRestricted()} starts, from the message's start.
     */
    public static final int IS_SHORT_SELL_RESTRICTED_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatusMsg() {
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
     * The capture-server-received timestamp expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tsRecv() {
        return Codec.getLongLE(buffer, offset + TS_RECV_OFFSET);
    }

    /**
     * The type of status change
     *
     * @return the value, or null when the protocol declares none for {@link #statusActionRaw()}
     */
    public StatusAction statusAction() {
        return StatusAction.get(statusActionRaw());
    }

    /**
     * The type of status change
     *
     * @return the value as it was sent
     */
    public int statusActionRaw() {
        return Codec.getShortLE(buffer, offset + STATUS_ACTION_OFFSET) & 0xFFFF;
    }

    /**
     * Additional details about the cause of the status change
     *
     * @return the value, or null when the protocol declares none for {@link #statusReasonRaw()}
     */
    public StatusReason statusReason() {
        return StatusReason.get(statusReasonRaw());
    }

    /**
     * Additional details about the cause of the status change
     *
     * @return the value as it was sent
     */
    public int statusReasonRaw() {
        return Codec.getShortLE(buffer, offset + STATUS_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Further information about a status update
     *
     * @return the value, or null when the protocol declares none for {@link #tradingEventRaw()}
     */
    public TradingEvent tradingEvent() {
        return TradingEvent.get(tradingEventRaw());
    }

    /**
     * Further information about a status update
     *
     * @return the value as it was sent
     */
    public int tradingEventRaw() {
        return Codec.getShortLE(buffer, offset + TRADING_EVENT_OFFSET) & 0xFFFF;
    }

    /**
     * The state of trading in the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #isTradingRaw()}
     */
    public IsTrading isTrading() {
        return IsTrading.get(isTradingRaw());
    }

    /**
     * The state of trading in the instrument
     *
     * @return the value as it was sent
     */
    public char isTradingRaw() {
        return (char) (buffer.getByte(offset + IS_TRADING_OFFSET) & 0xFF);
    }

    /**
     * The state of quoting in the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #isQuotingRaw()}
     */
    public IsQuoting isQuoting() {
        return IsQuoting.get(isQuotingRaw());
    }

    /**
     * The state of quoting in the instrument
     *
     * @return the value as it was sent
     */
    public char isQuotingRaw() {
        return (char) (buffer.getByte(offset + IS_QUOTING_OFFSET) & 0xFF);
    }

    /**
     * The state of short sell restrictions for the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #isShortSellRestrictedRaw()}
     */
    public IsShortSellRestricted isShortSellRestricted() {
        return IsShortSellRestricted.get(isShortSellRestrictedRaw());
    }

    /**
     * The state of short sell restrictions for the instrument
     *
     * @return the value as it was sent
     */
    public char isShortSellRestrictedRaw() {
        return (char) (buffer.getByte(offset + IS_SHORT_SELL_RESTRICTED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tsRecv=").append(tsRecv());
        StatusAction statusAction = statusAction();
        if (statusAction == null) {
            builder.append(", statusAction=").append(statusActionRaw());
        }
        else {
            builder.append(", statusAction=").append(statusAction.name());
        }
        StatusReason statusReason = statusReason();
        if (statusReason == null) {
            builder.append(", statusReason=").append(statusReasonRaw());
        }
        else {
            builder.append(", statusReason=").append(statusReason.name());
        }
        TradingEvent tradingEvent = tradingEvent();
        if (tradingEvent == null) {
            builder.append(", tradingEvent=").append(tradingEventRaw());
        }
        else {
            builder.append(", tradingEvent=").append(tradingEvent.name());
        }
        IsTrading isTrading = isTrading();
        if (isTrading == null) {
            builder.append(", isTrading=").append(isTradingRaw());
        }
        else {
            builder.append(", isTrading=").append(isTrading.name());
        }
        IsQuoting isQuoting = isQuoting();
        if (isQuoting == null) {
            builder.append(", isQuoting=").append(isQuotingRaw());
        }
        else {
            builder.append(", isQuoting=").append(isQuoting.name());
        }
        IsShortSellRestricted isShortSellRestricted = isShortSellRestricted();
        if (isShortSellRestricted == null) {
            builder.append(", isShortSellRestricted=").append(isShortSellRestrictedRaw());
        }
        else {
            builder.append(", isShortSellRestricted=").append(isShortSellRestricted.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
